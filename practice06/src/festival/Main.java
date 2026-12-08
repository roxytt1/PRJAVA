package festival;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FestivalCatalog catalog = new FestivalCatalog(SampleData.createMovies());
        FestivalConsole console = new FestivalConsole();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("Выберите пункт: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Нужно целое число");
                continue;
            }

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                showMovies(catalog.getAll());
            } else if (choice == 2) {
                System.out.print("Введите часть названия: ");
                String query = scanner.hasNextLine() ? scanner.nextLine() : "";
                List<Movie> found = catalog.searchByTitle(query);
                if (found.isEmpty()) {
                    System.out.println("Фильмы не найдены");
                } else {
                    showMovies(found);
                }
            } else if (choice == 3) {
                showMovies(catalog.sortedByDuration());
            } else if (choice == 4) {
                handleRating(scanner, catalog);
            } else if (choice == 5) {
                console.run(catalog, false);
            } else if (choice == 6) {
                console.run(catalog, true);
            } else {
                System.out.println("Неизвестный пункт меню");
            }
        }
    }

    private static void printMenu() {
        System.out.println("1 - Показать каталог");
        System.out.println("2 - Поиск по названию");
        System.out.println("3 - Просмотр по длительности");
        System.out.println("4 - Добавить оценку");
        System.out.println("5 - Рейтинг по средней оценке");
        System.out.println("6 - Рейтинг по лучшей оценке");
        System.out.println("0 - Выход");
    }

    private static void showMovies(List<Movie> movies) {
        for (Movie m : movies) {
            String avgText = m.hasRatings()
                    ? String.format(Locale.US, "%.2f", m.averageRating())
                    : "нет оценок";
            System.out.println(m.getId() + " | " + m.getTitle() + " | " + m.getDuration() + " мин | " + avgText);
        }
    }

    private static void handleRating(Scanner scanner, FestivalCatalog catalog) {
        try {
            System.out.print("ID фильма: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Оценка (1-10): ");
            int rating = Integer.parseInt(scanner.nextLine().trim());

            catalog.addRating(id, rating);
            System.out.println("Оценка добавлена");
        } catch (NumberFormatException e) {
            System.out.println("Нужно целое число");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InvalidRatingException e) {
            System.out.println("Оценка отклонена: " + e.getMessage());
        }
    }
}
