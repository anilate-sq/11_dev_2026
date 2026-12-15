import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введите имя покупателя: ");
            String name = scanner.nextLine();

            System.out.print("Введите возраст: ");
            int age = scanner.nextInt();

            System.out.print("Введите базовую цену билета: ");
            double basePrice = scanner.nextDouble();

            System.out.print("Введите количество билетов: ");
            int ticketsCount = scanner.nextInt();

            // TODO: проверьте данные и вызовите метод расчёта

            // TODO: выведите покупателя и итоговую стоимость
        } catch (InputMismatchException e) {
            System.out.println("Ошибка ввода: нужно вводить числа в правильном формате.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Работа программы завершена.");
        }
    }

    public static double calculateTotal(int age, double basePrice, int ticketsCount) {
        // TODO: выбросьте IllegalArgumentException при некорректных данных

        double discount = 1.0;
        if (age < 18) {
            discount = 0.5;
        }

        return basePrice * ticketsCount * discount;
    }
}
