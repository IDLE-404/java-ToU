package festival;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
public final class Main {
    private Main() {}
    public static void main(String[] args) {
        FestivalCatalog catalog = SampleData.create();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("1 Каталог | 2 Поиск | 3 Длительность | 4 Оценка | 5 Средний рейтинг | 6 Лучший рейтинг | 7 Шорт-лист фестиваля | 0 Выход");
                if (!input.hasNextLine()) return;
                String action = input.nextLine().strip();
                try {
                    switch (action) {
                        case "0" -> { return; }
                        case "1" -> show(catalog.getMovies());
                        case "2" -> {
                            System.out.println("Часть названия:");
                            if (!input.hasNextLine()) return;
                            show(catalog.searchByTitle(input.nextLine()));
                        }
                        case "3" -> show(catalog.sortedByDuration());
                        case "4" -> {
                            int id = readInt(input, "ID фильма:");
                            int rating = readInt(input, "Оценка 1..10:");
                            handleRating(catalog, id, rating);
                        }
                        case "5", "6" -> new FestivalConsole().run(catalog, action.equals("6"));
                        case "7" -> {
                            int maxDuration = readInt(input, "Максимальная длительность, мин:");
                            handleShortlist(catalog, maxDuration);
                        }
                        default -> System.out.println("Неизвестная команда");
                    }
                } catch (UnsupportedOperationException e) {
                    System.out.println(e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка ввода: " + e.getMessage());
                }
            }
        }
    }
    private static int readInt(Scanner input, String prompt) {
        System.out.println(prompt);
        if (!input.hasNextLine()) throw new IllegalArgumentException("Ввод завершён");
        try { return Integer.parseInt(input.nextLine().strip()); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("Нужно целое число");
        }
    }
    public static void handleRating(FestivalCatalog catalog, int id, int rating) {
        try {
            catalog.addRating(id, rating);
            System.out.println("Оценка добавлена");
        } catch (InvalidRatingException e) {
            // Шаг 4: ошибку проверил Movie, а текст для пользователя выбирает консоль
            System.out.println("Оценка отклонена: " + e.getMessage());
        }
    }
    public static void handleShortlist(FestivalCatalog catalog, int maxDuration) {
        try {
            show(catalog.buildShortlist(maxDuration));
        } catch (InvalidDurationLimitException e) {
            System.out.println("Шорт-лист отклонён: " + e.getMessage());
        }
    }
    public static void show(List<Movie> movies) {
        if (movies.isEmpty()) System.out.println("Фильмы не найдены");
        for (Movie movie : movies)
            System.out.printf(Locale.ROOT, "%d | %s | %d мин | %s%n",
                movie.getId(), movie.getTitle(), movie.getDuration(),
                movie.hasRatings() ? String.format(Locale.ROOT, "%.2f", movie.averageRating()) : "нет оценок");
    }
}
