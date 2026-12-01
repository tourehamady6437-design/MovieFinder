package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import ml.univ.moviefinder.data.AppDatabase;
import ml.univ.moviefinder.data.FavoriteDao;
import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.model.Movie;

public class DetailActivity extends AppCompatActivity {
    public static final String EXTRA_YEAR = "movieYear";
    public static final String EXTRA_IMDB_ID = "imdbId";
    public static final String EXTRA_TITLE = "movieTitle";

    private ImageView ivDetailPoster;
    private TextView tvDetailTitle;
    private TextView tvDetailYear;
    private TextView tvGenre;
    private TextView tvDirector;
    private TextView tvRuntime;
    private TextView tvRating;
    private TextView tvPlot;
    private Button btnFavorite;

    private FavoriteDao favoriteDao;
    private MovieRepository movieRepository;
    private Movie currentMovie;
    private boolean isCurrentFavorite = false;
    private String imdbId;
    private String movieTitle;
    private String movieYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ivDetailPoster = findViewById(R.id.ivDetailPoster);
        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailYear = findViewById(R.id.tvDetailYear);
        tvGenre = findViewById(R.id.tvGenre);
        tvDirector = findViewById(R.id.tvDirector);
        tvRuntime = findViewById(R.id.tvRuntime);
        tvRating = findViewById(R.id.tvRating);
        tvPlot = findViewById(R.id.tvPlot);
        btnFavorite = findViewById(R.id.btnFavorite);

        favoriteDao = AppDatabase.get(this).favoriteDao();
        movieRepository = new MovieRepository();

        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        movieTitle = getIntent().getStringExtra(EXTRA_TITLE);
        movieYear = getIntent().getStringExtra(EXTRA_YEAR);

        if (movieTitle != null && !movieTitle.trim().isEmpty() && tvDetailTitle != null) {
            tvDetailTitle.setText(movieTitle.trim());
        }

        if (imdbId != null && !imdbId.trim().isEmpty()) {
            currentMovie = new Movie(
                    imdbId.trim(),
                    movieTitle != null ? movieTitle.trim() : "",
                    movieYear != null ? movieYear.trim() : "",
                    ""
            );
        }

        View btnShare = findViewById(R.id.btnShare);
        if (btnShare != null) {
            btnShare.setOnClickListener(v -> {
                String title = (currentMovie != null && currentMovie.getTitle() != null && !currentMovie.getTitle().trim().isEmpty())
                        ? currentMovie.getTitle().trim()
                        : ((movieTitle != null && !movieTitle.trim().isEmpty()) ? movieTitle.trim() : "Ce film");
                String shareText = "Découvre « " + title + " » sur MovieFinder !";

                if (imdbId != null && !imdbId.trim().isEmpty()) {
                    shareText += "\nhttps://www.imdb.com/title/" + imdbId.trim() + "/";
                }

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, title);
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

                startActivity(Intent.createChooser(shareIntent, "Partager via"));
            });
        }

        if (btnFavorite != null && imdbId != null && !imdbId.trim().isEmpty()) {
            String cleanId = imdbId.trim();
            updateFavoriteButton(btnFavorite, false);

            favoriteDao.countById(cleanId).observe(this, count -> {
                isCurrentFavorite = count != null && count > 0;
                updateFavoriteButton(btnFavorite, isCurrentFavorite);
            });

            btnFavorite.setOnClickListener(v -> {
                String idToUse = (currentMovie != null && currentMovie.imdbId != null && !currentMovie.imdbId.trim().isEmpty())
                        ? currentMovie.imdbId.trim()
                        : cleanId;
                String titleToUse = (currentMovie != null && currentMovie.getTitle() != null && !currentMovie.getTitle().trim().isEmpty())
                        ? currentMovie.getTitle().trim()
                        : (movieTitle != null ? movieTitle.trim() : "");
                String yearToUse = (currentMovie != null && currentMovie.getYear() != null && !currentMovie.getYear().trim().isEmpty())
                        ? currentMovie.getYear().trim()
                        : (movieYear != null ? movieYear.trim() : "");
                String posterToUse = (currentMovie != null && currentMovie.getPoster() != null)
                        ? currentMovie.getPoster().trim()
                        : "";

                Movie target = new Movie(idToUse, titleToUse, yearToUse, posterToUse);
                boolean currentlyFav = isCurrentFavorite;
                AppDatabase.IO.execute(() -> {
                    if (currentlyFav) {
                        favoriteDao.delete(target);
                    } else {
                        favoriteDao.insert(target);
                    }
                });
            });
        }

        if (imdbId != null && !imdbId.trim().isEmpty()) {
            loadMovieDetails(imdbId.trim());
        } else {
            Toast.makeText(this, "Identifiant du film introuvable", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadMovieDetails(String id) {
        movieRepository.detail(id, new MovieRepository.ResultCallback<Movie>() {
            @Override
            public void onSuccess(Movie movie) {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                if (movie != null) {
                    String resolvedId = (movie.imdbId != null && !movie.imdbId.trim().isEmpty())
                            ? movie.imdbId.trim()
                            : id;
                    String resolvedTitle = (movie.getTitle() != null && !movie.getTitle().trim().isEmpty())
                            ? movie.getTitle().trim()
                            : (movieTitle != null ? movieTitle.trim() : "");
                    String resolvedYear = (movie.getYear() != null && !movie.getYear().trim().isEmpty())
                            ? movie.getYear().trim()
                            : (movieYear != null ? movieYear.trim() : "");
                    String resolvedPoster = (movie.getPoster() != null && !movie.getPoster().trim().isEmpty())
                            ? movie.getPoster().trim()
                            : ((currentMovie != null && currentMovie.getPoster() != null) ? currentMovie.getPoster().trim() : "");

                    movie.imdbId = resolvedId;
                    currentMovie = new Movie(resolvedId, resolvedTitle, resolvedYear, resolvedPoster);
                }
                bindMovieDetail(movie);
            }

            @Override
            public void onError(String message) {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void bindMovieDetail(Movie movie) {
        if (movie == null || isFinishing() || isDestroyed()) {
            return;
        }

        if (tvDetailTitle != null) {
            tvDetailTitle.setText(formatValue(movie.getTitle()));
        }
        if (tvDetailYear != null) {
            tvDetailYear.setText("Année : " + formatValue(movie.getYear()));
        }
        if (tvGenre != null) {
            tvGenre.setText("Genre : " + formatValue(movie.getGenre()));
        }
        if (tvDirector != null) {
            tvDirector.setText("Réalisateur : " + formatValue(movie.getDirector()));
        }
        if (tvRuntime != null) {
            tvRuntime.setText("Durée : " + formatValue(movie.getRuntime()));
        }
        if (tvRating != null) {
            tvRating.setText("Note IMDb : " + formatValue(movie.getImdbRating()));
        }
        if (tvPlot != null) {
            tvPlot.setText("Synopsis : " + formatValue(movie.getPlot()));
        }

        if (ivDetailPoster != null) {
            String posterUrl = movie.getPoster();
            if (posterUrl != null && !posterUrl.trim().isEmpty() && !"N/A".equalsIgnoreCase(posterUrl.trim())) {
                Glide.with(this)
                        .load(posterUrl.trim())
                        .placeholder(android.R.drawable.ic_menu_gallery)
                        .error(android.R.drawable.ic_menu_gallery)
                        .into(ivDetailPoster);
            } else {
                ivDetailPoster.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }
    }

    private String formatValue(String value) {
        if (value == null || value.trim().isEmpty() || "N/A".equalsIgnoreCase(value.trim())) {
            return "Non renseigné";
        }
        return value.trim();
    }

    private void updateFavoriteButton(Button button, boolean isFavorite) {
        button.setText(isFavorite ? "Retirer des favoris" : "Ajouter aux favoris");
    }
}