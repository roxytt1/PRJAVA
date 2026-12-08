package festival;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class FestivalCatalog {
    private final List<Movie> movies;

    public FestivalCatalog(List<Movie> movies) {
        this.movies = (movies == null) ? new ArrayList<>() : new ArrayList<>(movies);
    }

    public List<Movie> getAll() {
        return new ArrayList<>(movies);
    }

    public Movie findById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    public List<Movie> searchByTitle(String query) {
        String needle = (query == null) ? "" : query.strip().toLowerCase(Locale.ROOT);
        List<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            String titleNorm = movie.getTitle().toLowerCase(Locale.ROOT);
            if (titleNorm.contains(needle)) {
                result.add(movie);
            }
        }
        return result;
    }

    public List<Movie> sortedByDuration() {
        List<Movie> copy = new ArrayList<>(movies);
        copy.sort(Comparator.comparingInt(Movie::getDuration)
                .thenComparingInt(Movie::getId));
        return copy;
    }

    public void addRating(int id, int rating) throws InvalidRatingException {
        Movie movie = findById(id);
        if (movie == null) {
            throw new IllegalArgumentException("Фильм с ID " + id + " не найден");
        }
        movie.addRating(rating);
    }
}
