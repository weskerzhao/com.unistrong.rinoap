package com.unistrong.network.entity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class ResponseWrapperTest {

    @Test
    fun holdsGenericPayloadAndMetadata() {
        val wrapper = ResponseWrapper(data = "payload", errorCode = 0, errorMsg = "")

        assertEquals("payload", wrapper.data)
        assertEquals(0, wrapper.errorCode)
        assertEquals("", wrapper.errorMsg)
    }

    @Test
    fun supportsNonStringGenericTypes() {
        val wrapper = ResponseWrapper(data = listOf(1, 2, 3), errorCode = 1, errorMsg = "oops")

        assertEquals(listOf(1, 2, 3), wrapper.data)
        assertEquals(1, wrapper.errorCode)
        assertEquals("oops", wrapper.errorMsg)
    }

    @Test
    fun equals_isValueBased() {
        val a = ResponseWrapper(data = 5, errorCode = 0, errorMsg = "ok")
        val b = ResponseWrapper(data = 5, errorCode = 0, errorMsg = "ok")
        val c = ResponseWrapper(data = 6, errorCode = 0, errorMsg = "ok")

        assertEquals(a, b)
        assertEquals(a.hashCode(), b.hashCode())
        assertNotEquals(a, c)
    }

    @Test
    fun copy_replacesErrorFields() {
        val original = ResponseWrapper(data = "d", errorCode = 0, errorMsg = "")
        val failed = original.copy(errorCode = -1, errorMsg = "failure")

        assertEquals("d", failed.data)
        assertEquals(-1, failed.errorCode)
        assertEquals("failure", failed.errorMsg)
    }
}
