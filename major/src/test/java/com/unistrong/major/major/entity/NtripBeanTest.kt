package com.unistrong.major.major.entity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NtripBeanTest {

    @Test
    fun defaultValues_areEmptyStrings() {
        val bean = NtripBean()

        assertEquals("", bean.host)
        assertEquals("", bean.port)
        assertEquals("", bean.username)
        assertEquals("", bean.password)
        assertEquals("", bean.mountPoint)
    }

    @Test
    fun constructor_assignsAllFields() {
        val bean = NtripBean(
            host = "h",
            port = "2101",
            username = "u",
            password = "p",
            mountPoint = "mp"
        )

        assertEquals("h", bean.host)
        assertEquals("2101", bean.port)
        assertEquals("u", bean.username)
        assertEquals("p", bean.password)
        assertEquals("mp", bean.mountPoint)
    }

    @Test
    fun properties_areMutableAndNullable() {
        val bean = NtripBean()
        bean.host = null
        bean.username = "changed"

        assertNull(bean.host)
        assertEquals("changed", bean.username)
    }

    @Test
    fun equals_and_copy_areValueBased() {
        val a = NtripBean(host = "h", username = "u")
        val b = a.copy()
        val c = a.copy(username = "other")

        assertEquals(a, b)
        assertEquals(a.hashCode(), b.hashCode())
        assertNotEquals(a, c)
    }
}
