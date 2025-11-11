package Lab5;

import java.io.*;

/**
 * Клас ResultIO надає методи для запису та читання результатів
 * обчислень (пари double x, double y) у текстовому та двійковому форматах.
 * <p>
 * Цей клас використовується для збереження та завантаження даних,
 * обчислених у Лабораторній роботі №4.
 *
 * @author Chuchvara
 * @version 1.0
 */
public class ResultIO {

    /**
     * Записує пару значень (x, y) у текстовий файл.
     * <p>
     * Кожне значення (x та y) записується в окремому рядку.
     *
     * @param filename Ім'я файлу (наприклад, "result.txt").
     * @param x        Вхідне значення 'x' (тип double).
     * @param y        Обчислений результат 'y' (тип double).
     * @throws IOException Виникає при помилці запису у файл.
     */
    public void writeResultText(String filename, double x, double y) throws IOException {
        // Використовуємо try-with-resources для автоматичного закриття потоку
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(x);
            writer.println(y);
        }
    }

    /**
     * Зчитує пару значень (x, y) з текстового файлу.
     * <p>
     * Очікує, що 'x' знаходиться у першому рядку, а 'y' - у другому.
     *
     * @param filename Ім'я файлу для читання (наприклад, "result.txt").
     * @return Масив double[2], де [0] - це 'x', а [1] - це 'y'.
     * @throws IOException           Виникає при помилці читання файлу.
     * @throws NumberFormatException Виникає, якщо дані у файлі не є числом.
     */
    public double[] readResultText(String filename) throws IOException, NumberFormatException {
        double[] result = new double[2];
        // Використовуємо try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            result[0] = Double.parseDouble(reader.readLine());
            result[1] = Double.parseDouble(reader.readLine());
        }
        return result;
    }

    /**
     * Записує пару значень (x, y) у двійковий файл (бінарний формат).
     *
     * @param filename Ім'я файлу (наприклад, "result.dat").
     * @param x        Вхідне значення 'x' (тип double).
     * @param y        Обчислений результат 'y' (тип double).
     * @throws IOException Виникає при помилці запису у файл.
     */
    public void writeResultBinary(String filename, double x, double y) throws IOException {
        // Використовуємо try-with-resources
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filename))) {
            dos.writeDouble(x);
            dos.writeDouble(y);
        }
    }

    /**
     * Зчитує пару значень (x, y) з двійкового файлу.
     *
     * @param filename Ім'я файлу для читання (наприклад, "result.dat").
     * @return Масив double[2], де [0] - це 'x', а [1] - це 'y'.
     * @throws IOException Виникає при помилці читання файлу (вкл. EOFException).
     */
    public double[] readResultBinary(String filename) throws IOException {
        double[] result = new double[2];
        // Використовуємо try-with-resources
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filename))) {
            result[0] = dis.readDouble();
            result[1] = dis.readDouble();
        }
        return result;
    }
}