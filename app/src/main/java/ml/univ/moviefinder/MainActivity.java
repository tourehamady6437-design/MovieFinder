package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.List;

import ml.univ.moviefinder.databinding.ActivityMainBinding;
import ml.univ.moviefinder.model.MovieItem;
import ml.univ.moviefinder.viewmodel.MoviesViewModel;
import ml.univ.moviefinder.viewmodel.MoviesViewModel;
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MoviesViewModel moviesViewModel;
    private MovieAdapter movieAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        moviesViewModel = new ViewModelProvider(this).get(MoviesViewModel.class);

        movieAdapter = new MovieAdapter(movie -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
            intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());
            intent.putExtra(DetailActivity.EXTRA_IMDB_ID,movie.getImdbId());
            startActivity(intent);
        });

        int spanCount = getResources().getInteger(R.integer.span_count);
        binding.rvMovies.setLayoutManager(new GridLayoutManager(this, spanCount));
        binding.rvMovies.setAdapter(movieAdapter);
        binding.btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });
        moviesViewModel.getMovies().observe(this, searchResponse -> {
            if (searchResponse != null && searchResponse.getSearch() != null) {
                @SuppressWarnings("unchecked")
                List<MovieItem> movies = (List<MovieItem>) (List<?>) searchResponse.getSearch();
                movieAdapter.setMovies(movies);
                binding.tvMessage.setText("");
            } else {
                binding.tvMessage.setText("Aucun film trouvé.");
                Toast.makeText(this, "Aucun film trouvé", Toast.LENGTH_SHORT).show();
            }
        });

        moviesViewModel.getError().observe(this, errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                binding.tvMessage.setText(errorMessage);
                Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnSearch.setOnClickListener(v -> {
            String query = binding.etquery.getText() != null
                    ? binding.etquery.getText().toString().trim()
                    : "";
            if (!query.isEmpty()) {
                binding.tvMessage.setText("Recherche en cours...");
                moviesViewModel.searchMovies(query);
            } else {
                Toast.makeText(this, "Entrez un titre de film", Toast.LENGTH_SHORT).show();
            }
        });

        moviesViewModel.searchMovies("Inception");
    }
}