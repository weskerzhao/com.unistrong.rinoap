package com.unistrong.network

import com.unistrong.network.entity.ResponseWrapper
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class RetrofitManagerTest {

    @Test
    fun getApiServeice_returnsInitializedService() {
        assertNotNull(RetrofitManager.getApiServeice())
    }

    @Test
    fun createService_buildsRequestedApi() {
        val service = RetrofitManager.createService(ApiService::class.java)
        assertNotNull(service)
    }

    @Test
    fun request_emitsData_whenErrorCodeIsZero() = runBlocking {
        val wrapper = ResponseWrapper(data = "success", errorCode = 0, errorMsg = "")

        val emitted = RetrofitManager.request(wrapper).toList()

        assertEquals(listOf("success"), emitted)
    }

    @Test
    fun request_emitsNothing_whenErrorCodeIsNonZero() = runBlocking {
        val wrapper = ResponseWrapper(data = "ignored", errorCode = 1, errorMsg = "boom")

        val emitted = RetrofitManager.request(wrapper).toList()

        assertEquals(emptyList<String>(), emitted)
    }
}
