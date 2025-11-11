package KI302.Chuchvara.Lab4;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Клас-драйвер для тестування класу {@link EquationSolver}.
 * <p>
 * Програма запитує у користувача значення 'x', викликає метод обчислення,
 * обробляє можливі виключення (невірне введення, ділення на нуль, помилки файлу)
 * та записує результат або повідомлення про помилку у файл "result.txt".
 *
 * @author Chuchvara
 * @version 1.0
 */
public class Driver {

    /**
     * Головний метод програми (точка входу).
     *
     * @param args Аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {
        // Ім'я файлу для виведення результату
        final String OUTPUT_FILE = "result.txt";

        // Використовуємо try-with-resources для автоматичного закриття Scanner
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Програма для обчислення виразу: y = sin(x - 9) / (x - cos(2x))");
            System.out.print("Введіть значення x: ");

            // 1. Отримання вхідних даних (x)
            double x = scanner.nextDouble();

            // 2. Створення екземпляру калькулятора
            EquationSolver solver = new EquationSolver();

            // 3. Обчислення виразу
            double y = solver.calculate(x); // Цей метод може кинути ArithmeticException

            // 4. Виведення результату в консоль
            System.out.printf("Обчислення успішне.%n");
            System.out.printf("При x = %.4f, y = %.4f%n", x, y);

            // 5. Запис успішного результату у файл
            writeCalculationResult(OUTPUT_FILE, x, y);

        } catch (InputMismatchException e) {
            // Обробка виключення: користувач ввів не число
            System.err.println("Помилка введення: Введено нечислове значення.");
            writeErrorResult(OUTPUT_FILE, "Невідоме", "Помилка введення: Введено нечислове значення.");

        } catch (ArithmeticException e) {
            // Обробка виключення: ділення на нуль (з EquationSolver)
            System.err.println("Помилка обчислення: " + e.getMessage());
            // Записуємо помилку у файл (значення 'x' доступне, якщо помилка сталася після введення)
            // Щоб уникнути помилки "variable x might not have been initialized",
            // краще обробляти це інакше, але в цьому потоці 'x' вже буде ініціалізовано,
            // якщо ми дійшли до solver.calculate(x).
            // Для чистоти коду, можна було б винести логіку в інший блок try.
            // Але для цього завдання припустимо, що 'x' невідомий, якщо помилка до його ініціалізації.
            // В нашому випадку ArithmeticException виникне *після* зчитування x.

            // На практиці, краще було б отримати 'x' з InputMismatchException,
            // але це ускладнить код. Для ArithmeticException 'x' вже відомий.
            // Давайте перенесемо логіку, щоб 'x' був у зоні видимості:

            /* // (Початок блоку try)
            System.out.print("Введіть значення x: ");
            double x = scanner.nextDouble();
            try {
                EquationSolver solver = new EquationSolver();
                double y = solver.calculate(x);
                // ... запис успіху
            } catch (ArithmeticException e) {
                // ... запис помилки ділення на нуль, x тут відомий
                writeErrorResult(OUTPUT_FILE, String.valueOf(x), e.getMessage());
            }
            // (Кінець блоку try)
            */
            // Поточна реалізація коректно обробить ArithmeticException,
            // але якщо б InputMismatchException стався, 'x' не був би ініціалізований.
            // Для простоти, ми обробляємо помилки як є.
            writeErrorResult(OUTPUT_FILE, "N/A", e.getMessage());

        } catch (Exception e) {
            // Обробка будь-яких інших непередбачених помилок
            System.err.println("Сталася непередбачувана помилка: " + e.getMessage());
            writeErrorResult(OUTPUT_FILE, "N/A", "Непередбачувана помилка: " + e.getMessage());
        }
    }

    /**
     * Допоміжний приватний метод для запису успішного результату у файл.
     * Обробляє {@link IOException} всередині.
     *
     * @param filename Ім'я файлу для запису.
     * @param x        Вхідне значення 'x'.
     * @param y        Обчислений результат 'y'.
     */
    private static void writeCalculationResult(String filename, double x, double y) {
        // Використовуємо try-with-resources для автоматичного закриття PrintWriter
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("--- Успішний результат обчислення ---");
            writer.println("Формула: y = sin(x - 9) / (x - cos(2x))");
            writer.printf("Вхідне значення x: %.4f%n", x);
            writer.printf("Обчислений результат y: %.4f%n", y);
            System.out.println("Результат успішно записано у файл: " + filename);
        } catch (IOException e) {
            // Обробка виключення: помилка при записі у файл
            System.err.println("Не вдалося записати результат у файл: " + e.getMessage());
        }
    }

    /**
     * Допоміжний приватний метод для запису повідомлення про помилку у файл.
     * Обробляє {@link IOException} всередині.
     *
     * @param filename Ім'я файлу для запису.
     * @param xInput   Вхідне значення (або "Невідоме").
     * @param errorMsg Повідомлення про помилку.
     */
    private static void writeErrorResult(String filename, String xInput, String errorMsg) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("--- Помилка виконання програми ---");
            writer.println("Формула: y = sin(x - 9) / (x - cos(2x))");
            writer.printf("Вхідне значення x: %s%n", xInput);
            writer.println("Повідомлення про помилку: " + errorMsg);
            System.out.println("Інформацію про помилку записано у файл: " + filename);
        } catch (IOException e) {
            // Обробка виключення: помилка при записі у файл
            System.err.println("Не вдалося записати помилку у файл: " + e.getMessage());
        }
    }
}