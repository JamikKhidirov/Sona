package com.sona.core.network.firebase.auth

/** Maps Identity Toolkit error codes to short messages suitable for a snackbar. */
internal fun firebaseErrorMessage(code: String?): String = when (code) {
    "EMAIL_NOT_FOUND" -> "Аккаунт с таким email не найден"
    "INVALID_PASSWORD" -> "Неверный пароль"
    "INVALID_LOGIN_CREDENTIALS" -> "Неверный email или пароль"
    "EMAIL_EXISTS" -> "Аккаунт с таким email уже существует"
    "WEAK_PASSWORD" -> "Пароль слишком простой"
    "INVALID_EMAIL" -> "Некорректный email"
    "MISSING_PASSWORD" -> "Введите пароль"
    "USER_DISABLED" -> "Аккаунт заблокирован"
    "TOO_MANY_ATTEMPTS_TRY_LATER" -> "Слишком много попыток, повторите позже"
    "OPERATION_NOT_ALLOWED" -> "Вход по email отключён в настройках Firebase"
    "INVALID_ID_TOKEN" -> "Сессия истекла, войдите снова"
    else -> code?.takeIf { it.isNotBlank() }?.replace('_', ' ')?.lowercase()
        ?.replaceFirstChar { it.uppercase() }
        ?: "Не удалось выполнить запрос к Firebase"
}
