package festival;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private final int id;
    private final String title;
    private final int durationMinutes;
    private final List<Integer> ratings;

    public Movie(int id, String title, int durationMinutes, List<Integer> initialRatings) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID должен быть положительным: " + id);
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Длительность должна быть положительной: " + durationMinutes);
        }
        this.id = id;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.ratings = new ArrayList<>();
        if (initialRatings != null) {
            for (int r : initialRatings) {
                if (r < 1 || r > 10) {
                    throw new IllegalArgumentException("Некорректная начальная оценка: " + r);
                }
                this.ratings.add(r);
            }
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return durationMinutes;
    }

    public boolean hasRatings() {
        return !ratings.isEmpty();
    }

    public List<Integer> getRatings() {
        return List.copyOf(ratings);
    }

    public void addRating(int rating) throws InvalidRatingException {
        if (rating < 1 || rating > 10) {
            throw new InvalidRatingException(rating);
        }
        ratings.add(rating);
    }

    public double averageRating() {
        if (ratings.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int rating : ratings) {
            sum += rating;
        }
        return (double) sum / ratings.size();
    }
}
