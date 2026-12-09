package com.sona.core.network.supabase.auth

/** Translates GoTrue error codes into short Russian messages. */
internal fun supabaseErrorMessage(code: String?, description: String?): String {
    val fallback = description?.takeIf { it.isNotBlank() }
        ?: code?.takeIf { it.isNotBlank() }?.replace('_', ' ')
        ?: "Не удалось выполнить запрос к Supabase"

    return when (code) {
        "invalid_grant",
        "invalid_credentials" -> "Неверный email или пароль"
        "user_already_exists",
        "email_exists" -> "Аккаунт с таким email уже существует"
        "weak_password" -> "Пароль слишком простой"
        "email_not_confirmed" -> "Подтвердите email перед входом"
        "phone_not_confirmed" -> "Подтвердите номер телефона перед входом"
        "email_provider_disabled",
        "signup_disabled" -> "Регистрация по email отключена"
        "over_email_send_rate_limit",
        "over_request_rate_limit" -> "Слишком много запросов, повторите позже"
        "captcha_failed" -> "Не удалось пройти проверку капчи"
        "session_not_found" -> "Сессия не найдена, войдите снова"
        else -> fallback
    }
}
