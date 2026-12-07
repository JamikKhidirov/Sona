package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Artwork
import com.sona.core.network.audius.dto.ArtworkDto

fun ArtworkDto?.toDomain(): Artwork? = this?.let {
    Artwork(small = small, medium = medium, large = large)
}
