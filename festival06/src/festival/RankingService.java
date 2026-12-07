package festival;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public final class RankingService {
    private final RankingStrategy strategy;
    public RankingService(RankingStrategy strategy) {
        this.strategy = java.util.Objects.requireNonNull(strategy);
    }
    public String ruleName() { return strategy.name(); }

    // Шаг 2: фильмы без оценок пропускаем до вычисления, балл считает стратегия
    public List<RankedMovie> rank(List<Movie> movies) {
        List<RankedMovie> rows = new ArrayList<>();
        for (Movie movie : movies) {
            if (!movie.hasRatings()) {
                continue;
            }
            double score = strategy.score(movie);
            rows.add(new RankedMovie(movie, score));
        }
        // reversed() только у балла, иначе ID при равенстве тоже пойдут вниз
        rows.sort(Comparator.comparingDouble(RankedMovie::score).reversed()
                .thenComparingInt(row -> row.movie().getId()));
        return rows;
    }
}
