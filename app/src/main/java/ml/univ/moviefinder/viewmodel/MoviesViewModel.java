package ml.univ.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import ml.univ.moviefinder.MovieSearchResponse;
import ml.univ.moviefinder.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MoviesViewModel extends ViewModel {

    private final MutableLiveData<MovieSearchResponse> moviesLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public LiveData<MovieSearchResponse> getMovies() {
        return moviesLiveData;
    }

    public LiveData<String> getError() {
        return errorLiveData;
    }

    public void searchMovies(String query) {
        RetrofitClient.INSTANCE.getApiService()
                .searchMovies("43259d38", query)
                .enqueue(new Callback<MovieSearchResponse>() {
                    @Override
                    public void onResponse(Call<MovieSearchResponse> call, Response<MovieSearchResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            moviesLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Erreur serveur : " + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<MovieSearchResponse> call, Throwable t) {
                        errorLiveData.setValue("Erreur réseau : " + t.getMessage());
                    }
                });
    }
}