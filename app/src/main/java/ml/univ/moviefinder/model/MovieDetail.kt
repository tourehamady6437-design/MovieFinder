package ml.univ.moviefinder.model

import com.google.gson.annotations.SerializedName

data class MovieDetail(
    @SerializedName("Title")
    val title: String? = null,

    @SerializedName("Year")
    val year: String? = null,

    @SerializedName("Rated")
    val rated: String? = null,

    @SerializedName("Released")
    val released: String? = null,

    @SerializedName("Runtime")
    val runtime: String? = null,

    @SerializedName("Genre")
    val genre: String? = null,

    @SerializedName("Director")
    val director: String? = null,

    @SerializedName("Writer")
    val writer: String? = null,

    @SerializedName("Actors")
    val actors: String? = null,

    @SerializedName("Plot")
    val plot: String? = null,

    @SerializedName("Language")
    val language: String? = null,

    @SerializedName("Country")
    val country: String? = null,

    @SerializedName("Awards")
    val awards: String? = null,

    @SerializedName("Poster")
    val poster: String? = null,

    @SerializedName("imdbRating")
    val imdbRating: String? = null,

    @SerializedName("imdbVotes")
    val imdbVotes: String? = null,

    @SerializedName("imdbID")
    val imdbId: String = "",

    @SerializedName("Type")
    val type: String? = null,

    @SerializedName("Response")
    val response: String? = null,

    @SerializedName("Error")
    val error: String? = null
)