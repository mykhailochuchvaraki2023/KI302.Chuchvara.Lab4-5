package KI302.Chuchvara.Lab4;

public class EquationSolver {

    /**
     * Обчислює значення виразу y = sin(x - 9) / (x - cos(2x)).
     * <p>
     * Метод перевіряє знаменник на рівність нулю. Оскільки порівняння
     * чисел з плаваючою комою (double) з точним нулем може бути небезпечним,
     * використовується перевірка на близькість до нуля (epsilon).
     *
     * @param x Вхідний параметр 'x' (тип double).
     * @return Обчислене значення 'y' (тип double).
     * @throws ArithmeticException якщо знаменник (x - cos(2x)) дорівнює
     * або є дуже близьким до нуля, що призводить
     * до помилки ділення на нуль.
     */
    public double calculate(double x) throws ArithmeticException {
        // Обчислюємо чисельник
        double numerator = Math.sin(x - 9);

        // Обчислюємо знаменник
        double denominator = x - Math.cos(2 * x);

        // Визначаємо малу величину (epsilon) для порівняння з нулем
        final double EPSILON = 1e-9;

        // Перевірка на ділення на нуль
        if (Math.abs(denominator) < EPSILON) {
            // Якщо знаменник занадто близький до нуля, кидаємо виключення
            throw new ArithmeticException("Помилка: Ділення на нуль! Знаменник (x - cos(2x)) дорівнює нулю при x = " + x);
        }

        // Повертаємо результат ділення
        return numerator / denominator;
    }
}