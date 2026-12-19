package com.pisces312.streamclip.util

import android.content.Context
import com.pisces312.streamclip.model.CommandPreset
import org.json.JSONArray
import org.json.JSONObject

object CommandPresetStore {

    private const val PREFS_NAME = "command_presets"
    private const val KEY_LIST = "presets"

    fun getAll(context: Context): List<CommandPreset> {
        val raw = prefs(context).getString(KEY_LIST, null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val name = obj.optString("name")
                    val command = obj.optString("command")
                    if (name.isNotEmpty() && command.isNotEmpty()) {
                        add(CommandPreset(name, obj.optBoolean("ffprobe", false), command))
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun save(context: Context, preset: CommandPreset) {
        write(context, getAll(context).filterNot { it.name == preset.name } + preset)
    }

    fun delete(context: Context, name: String) {
        write(context, getAll(context).filterNot { it.name == name })
    }

    private fun write(context: Context, list: List<CommandPreset>) {
        val array = JSONArray()
        list.forEach { preset ->
            array.put(
                JSONObject()
                    .put("name", preset.name)
                    .put("ffprobe", preset.isFFprobe)
                    .put("command", preset.command)
            )
        }
        prefs(context).edit().putString(KEY_LIST, array.toString()).apply()
    }

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
}
