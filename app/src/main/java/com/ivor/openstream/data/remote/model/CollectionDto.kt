package com.ivor.openstream.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A TMDB collection (for example "Twilight Collection", id 33514): the films that belong to it,
 * in release order as TMDB returns them. The parts are plain movie objects, so they reuse
 * [AnimeDto] with mediaType forced to "movie" by the caller.
 */
@Serializable
data class CollectionDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String? = null,
    @SerialName("overview") val overview: String? = null,
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("backdrop_path") val backdropPath: String? = null,
    @SerialName("parts") val parts: List<AnimeDto> = emptyList()
)
