package festival;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
public final class FestivalCatalog {
    private final List<Movie> movies;
    public FestivalCatalog(List<Movie> movies) {
        this.movies = new ArrayList<>(movies);
        if (this.movies.stream().map(Movie::getId).distinct().count() != movies.size())
            throw new IllegalArgumentException("Повторный ID");
    }
    public List<Movie> getMovies() { return List.copyOf(movies); }
    public Movie findById(int id) {
        for (Movie movie : movies) if (movie.getId() == id) return movie;
        throw new IllegalArgumentException("Нет фильма с ID " + id);
    }

    // Шаг 1: новый список, поле movies наружу не отдаём
    public List<Movie> searchByTitle(String query) {
        String needle = query.strip().toLowerCase(Locale.ROOT);
        List<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            String title = movie.getTitle().toLowerCase(Locale.ROOT);
            if (title.contains(needle)) {   // "" содержится в любой строке -> пустой запрос даёт все фильмы
                result.add(movie);
            }
        }
        return result;
    }

    // Шаг 2: сначала копия, потом сортировка копии
    public List<Movie> sortedByDuration() {
        List<Movie> result = new ArrayList<>(movies);
        Comparator<Movie> byDuration = Comparator.comparingInt(Movie::getDuration)
                .thenComparingInt(Movie::getId);
        result.sort(byDuration);
        return result;
    }

    public void addRating(int id, int rating) throws InvalidRatingException {
        findById(id).addRating(rating);
    }

    // Доп. задание: шорт-лист премии зрительских симпатий
    public List<Movie> buildShortlist(int maxDuration) throws InvalidDurationLimitException {
        if (maxDuration < 60 || maxDuration > 240) {
            throw new InvalidDurationLimitException(maxDuration);
        }
        List<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.hasRatings() && movie.getDuration() <= maxDuration) {
                result.add(movie);
            }
        }
        // балл по убыванию, потом число оценок по убыванию, потом ID по возрастанию
        result.sort(Comparator.comparingDouble(Movie::festivalScore).reversed()
                .thenComparing(Comparator.comparingInt((Movie m) -> m.getRatings().size()).reversed())
                .thenComparingInt(Movie::getId));
        return result;
    }
}
