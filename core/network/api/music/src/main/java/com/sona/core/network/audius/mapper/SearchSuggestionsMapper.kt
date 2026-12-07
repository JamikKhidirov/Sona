package com.sona.core.network.audius.mapper

import com.google.gson.JsonElement

private val suggestionKeys = setOf("name", "title", "query", "text", "handle")

fun JsonElement?.toSearchSuggestions(limit: Int = 10): List<String> {
    val root = this ?: return emptyList()
    val values = LinkedHashSet<String>()

    fun visit(node: JsonElement) {
        when {
            node.isJsonPrimitive -> {
                val text = runCatching { node.asString }.getOrNull()
                if (!text.isNullOrBlank()) values += text
            }
            node.isJsonArray -> node.asJsonArray.forEach(::visit)
            node.isJsonObject -> {
                val obj = node.asJsonObject
                suggestionKeys.forEach { key ->
                    val value = obj.get(key)
                    if (value != null && value.isJsonPrimitive) {
                        val text = runCatching { value.asString }.getOrNull()
                        if (!text.isNullOrBlank()) values += text
                    }
                }
                obj.entrySet().forEach { (key, value) ->
                    if (key !in suggestionKeys) visit(value)
                }
            }
        }
    }

    visit(root)
    return values.take(limit)
}
