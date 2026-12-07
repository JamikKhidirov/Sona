package com.sona.core.common.domain.usecase.music

import com.sona.core.common.domain.repository.MusicRepository
import javax.inject.Inject

class SearchSuggestions @Inject constructor(
    private val repository: MusicRepository,
) {
    suspend operator fun invoke(query: String, limit: Int = 10): Result<List<String>> =
        repository.searchSuggestions(query = query, limit = limit)
}
