import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class BookCatalog {
    private static final String OUTPUT_FILE_NAME = "books_report.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueProgram = true;

        while (continueProgram) {
            int count = readPositiveInt(scanner, "Введите количество книг: ");
            Book[] books = new Book[count];

            for (int i = 0; i < books.length; i++) {
                System.out.println("\n--- Книга №" + (i + 1) + " ---");
                String title = readNonEmptyLine(scanner, "Введите наименование книги: ");
                int year = readPositiveInt(scanner, "Введите год издания: ");

                books[i] = new Book(title, year);
            }

            printToConsole(books);
            saveToFile(books, OUTPUT_FILE_NAME);

            System.out.print("\nПродолжить работу и ввести новые данные? (да/нет): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.equals("да") && !answer.equals("y") && !answer.equals("yes")) {
                continueProgram = false;
                System.out.println("Работа программы завершена.");
            }
        }

        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Число должно быть больше нуля. Повторите ввод.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное целое число.");
            }
        }
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Строка не должна быть пустой. Повторите ввод.");
        }
    }

    private static void printToConsole(Book[] books) {
        System.out.println("\n=== Сохранённые данные о книгах ===");
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].formatInfo());
        }
    }

    private static void saveToFile(Book[] books, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, StandardCharsets.UTF_8))) {
            writer.println("=== Сохранённые данные о книгах ===");
            for (int i = 0; i < books.length; i++) {
                writer.println((i + 1) + ". " + books[i].formatInfo());
            }
            System.out.println("Данные успешно записаны в файл: " + fileName);
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл " + fileName + ": " + e.getMessage());
        }
    }
}