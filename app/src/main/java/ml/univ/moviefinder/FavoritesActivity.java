package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.data.AppDatabase;
import ml.univ.moviefinder.databinding.ActivityFavoritesBinding;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.model.MovieItem;

public class FavoritesActivity extends AppCompatActivity {

    private ActivityFavoritesBinding binding;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFavoritesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new MovieAdapter(movie -> {
            if (movie == null) {
                return;
            }
            Intent intent = new Intent(FavoritesActivity.this, DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
            intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
            intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());
            startActivity(intent);
        });

        int spanCount = getResources().getInteger(R.integer.span_count);
        binding.rvFavorites.setLayoutManager(new GridLayoutManager(this, spanCount));
        binding.rvFavorites.setAdapter(adapter);

        AppDatabase.get(this).favoriteDao().getAll().observe(this, movies -> {
            List<MovieItem> items = new ArrayList<>();
            if (movies != null) {
                for (Movie m : movies) {
                    if (m == null) {
                        continue;
                    }
                    items.add(new MovieItem(
                            m.getTitle() != null ? m.getTitle() : "",
                            m.getYear() != null ? m.getYear() : "",
                            m.getImdbId() != null ? m.getImdbId() : "",
                            "movie",
                            m.getPoster() != null ? m.getPoster() : ""
                    ));
                }
            }
            adapter.setMovies(items);
            updateEmptyState(items);
        });
    }

    private void updateEmptyState(List<MovieItem> favoriteItems) {
        if (favoriteItems == null || favoriteItems.isEmpty()) {
            binding.tvEmptyFavorites.setVisibility(View.VISIBLE);
            binding.rvFavorites.setVisibility(View.GONE);
        } else {
            binding.tvEmptyFavorites.setVisibility(View.GONE);
            binding.rvFavorites.setVisibility(View.VISIBLE);
        }
    }
}