package Lab5;

// Імпортуємо клас з 4-ї лабораторної
import KI302.Chuchvara.Lab4.EquationSolver;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Клас-драйвер для тестування класу {@link ResultIO}.
 * <p>
 * Програма виконує такі кроки:
 * 1. Отримує 'x' від користувача.
 * 2. Обчислює 'y' за допомогою {@link EquationSolver} з Лабораторної роботи №4.
 * 3. Записує (x, y) у текстовий (result.txt) та двійковий (result.dat) файли.
 * 4. Зчитує (x, y) з обох файлів.
 * 5. Виводить зчитані дані в консоль для перевірки коректності.
 *
 * @author Chuchvara
 * @version 1.0
 */
public class Lab5Driver {

    public static void main(String[] args) {
        // Імена файлів, які будемо створювати
        final String TEXT_FILE = "result.txt";
        final String BINARY_FILE = "result.dat";

        // Використовуємо try-with-resources для Scanner
        try (Scanner scanner = new Scanner(System.in)) {

            // --- ЕТАП 1: Обчислення (з Lab 4) ---
            System.out.print("Введіть значення x для y=sin(x-9)/(x-cos(2x)): ");
            double x = scanner.nextDouble();

            EquationSolver solver = new EquationSolver();
            double y = solver.calculate(x); // Тут може виникнути ArithmeticException

            System.out.printf("Оригінальні дані: x = %.4f, y = %.4f%n", x, y);

            // --- ЕТАП 2: Створення об'єкту та Запис у файли ---
            ResultIO resultIO = new ResultIO();

            System.out.println("\nЗапис у файли...");
            resultIO.writeResultText(TEXT_FILE, x, y);
            System.out.println("  -> Дані успішно записано в " + TEXT_FILE);
            resultIO.writeResultBinary(BINARY_FILE, x, y);
            System.out.println("  -> Дані успішно записано в " + BINARY_FILE);


            // --- ЕТАП 3: Читання з файлів ---
            System.out.println("\nЧитання з файлів...");

            // Читання з текстового
            double[] textData = resultIO.readResultText(TEXT_FILE);
            System.out.printf("  -> Зчитано з %s: x = %.4f, y = %.4f%n",
                    TEXT_FILE, textData[0], textData[1]);

            // Читання з двійкового
            double[] binData = resultIO.readResultBinary(BINARY_FILE);
            System.out.printf("  -> Зчитано з %s: x = %.4f, y = %.4f%n",
                    BINARY_FILE, binData[0], binData[1]);

            // --- ЕТАП 4: Тестування коректності ---
            if (x == textData[0] && y == textData[1] && x == binData[0] && y == binData[1]) {
                System.out.println("\n[OK] Тест пройдено: Дані в обох файлах збігаються з оригіналом.");
            } else {
                System.out.println("\n[FAIL] Помилка тесту: Дані не збігаються.");
            }

        } catch (InputMismatchException e) {
            System.err.println("Помилка введення: Ви ввели не число.");
        } catch (ArithmeticException e) {
            System.err.println("Помилка обчислення (з Lab 4): " + e.getMessage());
        } catch (IOException e) {
            // Цей блок перехопить помилки від FileNotfoundException, EOFException та ін.
            System.err.println("Помилка роботи з файлом (I/O): " + e.getMessage());
        } catch (Exception e) {
            // Інші непередбачувані помилки
            System.err.println("Сталася непередбачувана помилка: " + e.getMessage());
        }
    }
}