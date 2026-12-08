package festival;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankingService {
    private final RankingStrategy strategy;

    public RankingService(RankingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегия не может быть null");
        }
        this.strategy = strategy;
    }

    public String ruleName() {
        return strategy.name();
    }

    public List<RankedMovie> rank(List<Movie> movies) {
        List<RankedMovie> result = new ArrayList<>();
        if (movies == null) {
            return result;
        }
        for (Movie movie : movies) {
            if (movie.hasRatings()) {
                double value = strategy.score(movie);
                result.add(new RankedMovie(movie, value));
            }
        }
        result.sort(Comparator.comparingDouble(RankedMovie::score)
                .reversed()
                .thenComparingInt(row -> row.movie().getId()));
        return result;
    }
}
