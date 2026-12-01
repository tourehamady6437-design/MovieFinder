package ml.univ.moviefinder

import com.google.gson.annotations.SerializedName
import ml.univ.moviefinder.model.MovieItem

data class MovieSearchResponse(
    @SerializedName("Search")
    val search: List<MovieItem>? = null,

    @SerializedName("totalResults")
    val totalResults: String? = null,

    @SerializedName("Response")
    val response: String? = null,

    @SerializedName("Error")
    val error: String? = null
)


