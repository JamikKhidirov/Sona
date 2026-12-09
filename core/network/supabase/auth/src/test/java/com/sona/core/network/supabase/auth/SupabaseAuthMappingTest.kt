package com.sona.core.network.supabase.auth

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SupabaseAuthMappingTest {

    private val gson = Gson()

    @Test
    fun session_json_is_parsed_with_snake_case_fields() {
        val json = """
            {
              "access_token": "access",
              "refresh_token": "refresh",
              "token_type": "bearer",
              "expires_in": 3600,
              "expires_at": 1700000000,
              "user": {"id": "u1", "email": "user@example.com", "role": "authenticated"}
            }
        """.trimIndent()

        val session = gson.fromJson(json, SupabaseSession::class.java)

        assertEquals("access", session.accessToken)
        assertEquals("refresh", session.refreshToken)
        assertEquals(3600L, session.expiresIn)
        assertEquals("u1", session.user?.id)
        assertEquals("user@example.com", session.user?.email)
        assertEquals("bearer access", session.bearerToken)
        assertTrue(session.isSignedIn)
    }

    @Test
    fun sign_up_user_shape_is_normalized_into_session() {
        val response = SupabaseSignUpResponse(
            id = "u2",
            email = "new@example.com",
            phone = null,
            role = "authenticated",
        ).toSession()

        assertFalse(response.isSignedIn)
        assertNull(response.accessToken)
        assertEquals("u2", response.user?.id)
        assertEquals("new@example.com", response.user?.email)
        assertEquals("Bearer ", response.bearerToken)
    }

    @Test
    fun error_codes_map_to_readable_messages() {
        assertEquals(
            "Неверный email или пароль",
            supabaseErrorMessage("invalid_grant", "Invalid login credentials"),
        )
        assertEquals(
            "Аккаунт с таким email уже существует",
            supabaseErrorMessage("user_already_exists", null),
        )
        assertEquals(
            "Some backend detail",
            supabaseErrorMessage(null, "Some backend detail"),
        )
    }
}
