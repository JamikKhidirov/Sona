package com.sona.core.network.firebase.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FirebaseAuthMappingTest {

    @Test
    fun auth_response_maps_to_session() {
        val session = FirebaseAuthResponse(
            localId = "uid",
            email = "user@example.com",
            displayName = "Sona",
            idToken = "id-token",
            refreshToken = "refresh-token",
            expiresIn = "1800",
        ).toSession()

        assertEquals("uid", session.localId)
        assertEquals("user@example.com", session.email)
        assertEquals("id-token", session.idToken)
        assertEquals("refresh-token", session.refreshToken)
        assertEquals(1800L, session.expiresInSeconds)
        assertEquals("Sona", session.displayName)
        assertTrue(session.isSignedIn)
    }

    @Test(expected = IllegalStateException::class)
    fun auth_response_without_token_fails() {
        FirebaseAuthResponse(localId = "uid").toSession()
    }

    @Test
    fun missing_expires_in_uses_default_hour() {
        val session = FirebaseAuthResponse(idToken = "token").toSession()

        assertEquals(3_600L, session.expiresInSeconds)
    }

    @Test
    fun error_codes_are_translated_to_messages() {
        assertEquals("Неверный пароль", firebaseErrorMessage("INVALID_PASSWORD"))
        assertEquals("Некорректный email", firebaseErrorMessage("INVALID_EMAIL"))
        assertEquals(
            "Не удалось выполнить запрос к Firebase",
            firebaseErrorMessage(null),
        )
    }

    @Test
    fun unknown_error_code_is_humanized() {
        assertEquals("Some new error", firebaseErrorMessage("SOME_NEW_ERROR"))
    }
}
