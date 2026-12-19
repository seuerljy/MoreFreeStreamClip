package com.pisces312.streamclip.util

import org.junit.Assert.assertEquals
import org.junit.Test

class CommandPathEditorTest {

    @Test
    fun replaces_unquoted_input_path() {
        val command = "-y -i /sdcard/old.mp4 -c:v libx264 /sdcard/out.mp4"

        assertEquals(
            "-y -i /sdcard/new.mp4 -c:v libx264 /sdcard/out.mp4",
            CommandPathEditor.replaceInputPath(command, "/sdcard/new.mp4")
        )
    }

    @Test
    fun keeps_quotes_when_input_was_quoted() {
        val command = "-i \"/sdcard/old.mp4\" -c copy /sdcard/out.mp4"

        assertEquals(
            "-i \"/sdcard/new.mp4\" -c copy /sdcard/out.mp4",
            CommandPathEditor.replaceInputPath(command, "/sdcard/new.mp4")
        )
    }

    @Test
    fun adds_input_when_command_has_none() {
        assertEquals(
            "-i /sdcard/new.mp4 -c copy /sdcard/out.mp4",
            CommandPathEditor.replaceInputPath("-c copy /sdcard/out.mp4", "/sdcard/new.mp4")
        )
    }

    @Test
    fun quotes_new_input_path_with_spaces() {
        assertEquals(
            "-i \"/sdcard/my video.mp4\" -c copy /sdcard/out.mp4",
            CommandPathEditor.replaceInputPath("-i /sdcard/old.mp4 -c copy /sdcard/out.mp4", "/sdcard/my video.mp4")
        )
    }

    @Test
    fun replaces_quoted_output_path() {
        val command = "-i /sdcard/in.mp4 -c copy \"/sdcard/old out.mp4\""

        assertEquals(
            "-i /sdcard/in.mp4 -c copy \"/sdcard/new out.mp4\"",
            CommandPathEditor.replaceOutputPath(command, "/sdcard/new out.mp4")
        )
    }

    @Test
    fun replaces_unquoted_output_path() {
        val command = "-i /sdcard/in.mp4 -c copy /sdcard/out.mp4"

        assertEquals(
            "-i /sdcard/in.mp4 -c copy /sdcard/other.mp4",
            CommandPathEditor.replaceOutputPath(command, "/sdcard/other.mp4")
        )
    }

    @Test
    fun appends_output_when_command_ends_with_a_flag() {
        assertEquals(
            "-i /sdcard/in.mp4 -c copy /sdcard/out.mp4",
            CommandPathEditor.replaceOutputPath("-i /sdcard/in.mp4 -c copy", "/sdcard/out.mp4")
        )
    }

    @Test
    fun appends_output_when_trailing_quoted_segment_is_a_filter() {
        assertEquals(
            "-i /sdcard/in.mp4 -vf \"scale=iw:-2\" /sdcard/out.mp4",
            CommandPathEditor.replaceOutputPath("-i /sdcard/in.mp4 -vf \"scale=iw:-2\"", "/sdcard/out.mp4")
        )
    }

    @Test
    fun replaces_relative_output_file_name() {
        assertEquals(
            "-i /sdcard/in.mp4 -c copy out2.mp4",
            CommandPathEditor.replaceOutputPath("-i /sdcard/in.mp4 -c copy out.mp4", "out2.mp4")
        )
    }
}
