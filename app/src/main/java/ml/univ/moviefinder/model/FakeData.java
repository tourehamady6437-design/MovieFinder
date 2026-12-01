package ml.univ.moviefinder.model;

import java.util.ArrayList;
import java.util.List;

public final class FakeData {
    private FakeData() { }

    public static List<Movie> movies() {
        List<Movie> list = new ArrayList<>();
        list.add(new Movie("Inception", "2010", "movie"));
        list.add(new Movie("The Dark Knight", "2008", "movie"));
        list.add(new Movie("Interstellar", "2014", "movie"));
        list.add(new Movie("The Matrix", "1999", "movie"));
        list.add(new Movie("Pulp Fiction", "1994", "movie"));
        list.add(new Movie("Forrest Gump", "1994", "movie"));
        list.add(new Movie("Fight Club", "1999", "movie"));
        list.add(new Movie("The Godfather", "1972", "movie"));
        list.add(new Movie("Gladiator", "2000", "movie"));
        list.add(new Movie("Titanic", "1997", "movie"));
        return list;
    }
}