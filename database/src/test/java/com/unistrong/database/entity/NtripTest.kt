package com.unistrong.database.entity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class NtripTest {

    @Test
    fun defaultValues_areEmptyAndZero() {
        val ntrip = Ntrip()

        assertEquals(0, ntrip.pid)
        assertEquals("", ntrip.host)
        assertEquals("", ntrip.port)
        assertEquals("", ntrip.username)
        assertEquals("", ntrip.password)
        assertEquals("", ntrip.mountPoint)
    }

    @Test
    fun constructor_assignsAllFields() {
        val ntrip = Ntrip(
            pid = 3,
            host = "192.168.0.1",
            port = "2101",
            username = "rover",
            password = "pw",
            mountPoint = "RTCM32"
        )

        assertEquals(3, ntrip.pid)
        assertEquals("192.168.0.1", ntrip.host)
        assertEquals("2101", ntrip.port)
        assertEquals("rover", ntrip.username)
        assertEquals("pw", ntrip.password)
        assertEquals("RTCM32", ntrip.mountPoint)
    }

    @Test
    fun properties_areMutable() {
        val ntrip = Ntrip()
        ntrip.pid = 9
        ntrip.host = "host"
        ntrip.port = "port"
        ntrip.username = "u"
        ntrip.password = "p"
        ntrip.mountPoint = "m"

        assertEquals(9, ntrip.pid)
        assertEquals("host", ntrip.host)
        assertEquals("port", ntrip.port)
        assertEquals("u", ntrip.username)
        assertEquals("p", ntrip.password)
        assertEquals("m", ntrip.mountPoint)
    }

    @Test
    fun equals_and_copy_areValueBased() {
        val a = Ntrip(pid = 1, host = "h", port = "1", username = "u", password = "p", mountPoint = "m")
        val b = a.copy()
        val c = a.copy(host = "other")

        assertEquals(a, b)
        assertEquals(a.hashCode(), b.hashCode())
        assertNotEquals(a, c)
    }
}
