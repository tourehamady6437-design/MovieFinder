package ml.univ.moviefinder;

public class Movie {
    private final String title;
    private final String year;
    private final String type;

    public Movie(String title, String year, String type) {
        this.title = title;
        this.year = year;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getYear() {
        return year;
    }

    public String getType() {
        return type;
    }
}