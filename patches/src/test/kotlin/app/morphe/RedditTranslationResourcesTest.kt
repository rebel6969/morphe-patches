/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.morphe

import app.morphe.patcher.patch.PatchException
import app.rebel6969.reddit.patches.all.misc.resources.TranslationsJson
import org.junit.Assert.*
import org.junit.Test

class RedditTranslationResourcesTest {
    @Test fun `translation strings retain inline text and standard entities`() {
        val xml = """<resources><string name="first">Hello <b>world</b> &amp; all</string><string name="second">日本語</string></resources>"""
        assertEquals(listOf("first" to "Hello world & all", "second" to "日本語"),
            TranslationsJson.readStrings(xml.byteInputStream()))
    }
    @Test fun `only direct named string resources are translated`() {
        val xml = """<resources><string name="ok">value</string><string>unnamed</string><plurals name="other"><item quantity="one">one</item></plurals></resources>"""
        assertEquals(listOf("ok" to "value"), TranslationsJson.readStrings(xml.byteInputStream()))
    }
    @Test fun `translation streams cannot introduce document entities`() {
        val xml = """<!DOCTYPE resources [<!ENTITY e SYSTEM "file:///never-read">]><resources><string name="bad">&e;</string></resources>"""
        assertThrows(PatchException::class.java) { TranslationsJson.readStrings(xml.byteInputStream()) }
    }
}
