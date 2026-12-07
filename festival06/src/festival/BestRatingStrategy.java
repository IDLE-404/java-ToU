package festival;
public final class BestRatingStrategy implements RankingStrategy {
    // Шаг 1: максимум отдельных оценок. Список не сортируем,
    // getRatings() и так неизменяемая копия
    @Override public double score(Movie movie) {
        int best = 0; // сервис даёт только фильм с оценками 1..10, этот 0 не оценка
        for (int rating : movie.getRatings()) {
            if (rating > best) {
                best = rating;
            }
        }
        return best;
    }
    @Override public String name() { return "Лучшая оценка"; }
}
