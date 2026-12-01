package ml.univ.moviefinder

import ml.univ.moviefinder.model.Movie
import ml.univ.moviefinder.model.MovieDetail
import ml.univ.moviefinder.model.SearchResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApiService {

    @GET("/")
    fun search(
        @Query("apikey") apikey: String,
        @Query("s") title: String,
        @Query("page") page: Int
    ): Call<SearchResponse>

    @GET("/")
    fun detail(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String
    ): Call<Movie>

    @GET("/")
    fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") query: String
    ): Call<MovieSearchResponse>

    @GET("/")
    suspend fun getMovieDetail(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full"
    ): MovieDetail
}