package ml.univ.moviefinder.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

@Entity(tableName = "favorites")
public class Movie {

    @SerializedName("imdbID")
    @PrimaryKey
    @NonNull
    public String imdbId = "";

    @SerializedName("Title")
    public String title;

    @SerializedName("Year")
    public String year;

    @SerializedName("Poster")
    public String poster;

    @SerializedName("Plot")
    public String plot;

    @SerializedName("Genre")
    public String genre;

    @SerializedName("Director")
    public String director;

    @SerializedName("Runtime")
    public String runtime;

    @SerializedName("imdbRating")
    public String imdbRating;

    public Movie() {
    }

    @Ignore
    public Movie(@NonNull String imdbId, String title, String year, String poster) {
        this.imdbId = imdbId;
        this.title = title;
        this.year = year;
        this.poster = poster;
    }
    @Ignore
    public Movie(String title, String year, String type) {
        this.title = title;
        this.year = year;
    }

    @NonNull
    public String getImdbId() {
        return imdbId;
    }

    public String getTitle() {
        return title;
    }

    public String getYear() {
        return year;
    }

    public String getPoster() {
        return poster;
    }
    public String getPlot() {
        return plot;
    }

    public String getGenre() {
        return genre;
    }

    public String getDirector() {
        return director;
    }

    public String getRuntime() {
        return runtime;
    }

    public String getImdbRating() {
        return imdbRating;
    }
}