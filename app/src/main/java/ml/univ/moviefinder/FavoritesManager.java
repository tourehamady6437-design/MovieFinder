package ml.univ.moviefinder;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ml.univ.moviefinder.model.Movie;

public class FavoritesManager {

    private static final String PREF_NAME = "moviefinder_prefs";
    private static final String KEY_FAVORITES = "favorite_titles";

    private final SharedPreferences prefs;

    public FavoritesManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public Set<String> getFavoriteTitles() {
        Set<String> saved = prefs.getStringSet(KEY_FAVORITES, null);
        return saved != null ? new HashSet<>(saved) : new HashSet<>();
    }

    public boolean isFavorite(String title) {
        if (title == null) return false;
        return getFavoriteTitles().contains(title);
    }

    public void addFavorite(String title) {
        if (title == null || title.trim().isEmpty()) return;
        Set<String> current = getFavoriteTitles();
        current.add(title);
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply();
    }

    public void removeFavorite(String title) {
        if (title == null) return;
        Set<String> current = getFavoriteTitles();
        current.remove(title);
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply();
    }

    public void toggleFavorite(String title) {
        if (isFavorite(title)) {
            removeFavorite(title);
        } else {
            addFavorite(title);
        }
    }

    public List<Movie> getFavoriteMovies(List<Movie> allMovies) {
        Set<String> favorites = getFavoriteTitles();
        List<Movie> result = new ArrayList<>();
        if (allMovies == null) return result;
        for (Movie m : allMovies) {
            if (favorites.contains(m.getTitle())) {
                result.add(m);
            }
        }
        return result;
    }
}