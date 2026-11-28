package ml.univ.moviefinder;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class MoviesViewModel extends ViewModel {
    private final MutableLiveData<List<Movie>> movies = new MutableLiveData<>();

    public MoviesViewModel() {
        movies.setValue(FakeData.movies());
    }

    public LiveData<List<Movie>> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> newMovies) {
        movies.setValue(newMovies);
    }
}