package com.pisces312.streamclip.util

/**
 * Rewrites the input and output paths inside a raw FFmpeg argument string.
 *
 * Input follows the same `-i <path>` rule CustomCommandFragment uses to probe
 * duration. Output is only treated as replaceable when the trailing segment
 * actually looks like a path, so a trailing flag value such as `-c copy` is
 * never overwritten; anything else gets the new path appended.
 */
object CommandPathEditor {

    private val INPUT_REGEX = Regex("-i\\s+\"?([^\"\\s]+)\"?")
    private val PATH_LIKE = Regex("\\.[A-Za-z0-9]{1,5}$")

    fun replaceInputPath(command: String, newPath: String): String {
        if (!INPUT_REGEX.containsMatchIn(command)) {
            return "-i ${quote(newPath)} $command".trim()
        }
        return INPUT_REGEX.replace(command) { match ->
            val wasQuoted = match.value.contains('"')
            "-i " + if (wasQuoted) "\"$newPath\"" else quote(newPath)
        }
    }

    fun replaceOutputPath(command: String, newPath: String): String {
        val trimmed = command.trimEnd()
        val lastQuote = trimmed.lastIndexOf('"')
        if (lastQuote > 0 && trimmed.count { it == '"' } % 2 == 0) {
            val start = trimmed.lastIndexOf('"', lastQuote - 1)
            if (looksLikePath(trimmed.substring(start + 1, lastQuote))) {
                return trimmed.substring(0, start + 1) + newPath + trimmed.substring(lastQuote)
            }
        }
        val lastSpace = trimmed.lastIndexOf(' ')
        val tail = if (lastSpace >= 0) trimmed.substring(lastSpace + 1) else trimmed
        return if (looksLikePath(tail)) {
            trimmed.substring(0, lastSpace + 1) + quote(newPath)
        } else {
            "$trimmed ${quote(newPath)}".trim()
        }
    }

    private fun looksLikePath(token: String): Boolean =
        !token.startsWith("-") && (token.contains('/') || PATH_LIKE.containsMatchIn(token))

    private fun quote(path: String): String =
        if (path.any { it.isWhitespace() }) "\"$path\"" else path
}
