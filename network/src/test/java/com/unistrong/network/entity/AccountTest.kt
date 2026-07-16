package com.unistrong.network.entity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AccountTest {

    private fun sampleAccount() = Account(
        admin = true,
        chapterTops = emptyList(),
        coinCount = 42,
        collectIds = listOf(1, 2, 3),
        email = "user@example.com",
        icon = "icon.png",
        id = 7,
        nickname = "nick",
        password = "secret",
        publicName = "public",
        token = "token-123",
        type = 1,
        username = "user"
    )

    @Test
    fun properties_areStoredAsProvided() {
        val account = sampleAccount()

        assertTrue(account.admin)
        assertEquals(42, account.coinCount)
        assertEquals(listOf(1, 2, 3), account.collectIds)
        assertEquals("user@example.com", account.email)
        assertEquals("icon.png", account.icon)
        assertEquals(7, account.id)
        assertEquals("nick", account.nickname)
        assertEquals("secret", account.password)
        assertEquals("public", account.publicName)
        assertEquals("token-123", account.token)
        assertEquals(1, account.type)
        assertEquals("user", account.username)
    }

    @Test
    fun equals_and_hashCode_areValueBased() {
        val a = sampleAccount()
        val b = sampleAccount()

        assertEquals(a, b)
        assertEquals(a.hashCode(), b.hashCode())
    }

    @Test
    fun copy_overridesOnlySelectedFields() {
        val original = sampleAccount()
        val updated = original.copy(username = "renamed", coinCount = 100)

        assertEquals("renamed", updated.username)
        assertEquals(100, updated.coinCount)
        // untouched fields remain the same
        assertEquals(original.token, updated.token)
        assertEquals(original.id, updated.id)
        assertNotEquals(original, updated)
    }

    @Test
    fun toString_containsFieldValues() {
        val text = sampleAccount().toString()

        assertTrue(text.contains("username=user"))
        assertTrue(text.contains("token=token-123"))
    }
}
