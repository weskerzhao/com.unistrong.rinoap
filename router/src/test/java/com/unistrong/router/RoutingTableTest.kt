package com.unistrong.router

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoutingTableTest {

    @Test
    fun appMainActivity_hasExpectedPath() {
        assertEquals("/app/MainActivity", RoutingTable.APP_MAIN_ACTIVITY)
    }

    @Test
    fun majorMainActivity_hasExpectedPath() {
        assertEquals("/major/MajorActivity", RoutingTable.MAJOR_MAIN_ACTIVITY)
    }

    @Test
    fun routes_areDistinct() {
        assertNotEquals(RoutingTable.APP_MAIN_ACTIVITY, RoutingTable.MAJOR_MAIN_ACTIVITY)
    }

    @Test
    fun routes_followArouterGroupConvention() {
        // ARouter requires paths of the form "/group/path"
        listOf(RoutingTable.APP_MAIN_ACTIVITY, RoutingTable.MAJOR_MAIN_ACTIVITY).forEach { path ->
            assertTrue("path should start with '/': $path", path.startsWith("/"))
            assertEquals("path should have exactly one group segment: $path", 2, path.count { it == '/' })
        }
    }
}
