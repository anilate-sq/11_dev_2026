import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class ex_03_compileOrder {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("введите имя клиента: ");
            String name = scanner.nextLine();

            System.out.println("введите возраст: ");
            int age = scanner.nextInt();

            System.out.println("введите сумму заказа: ");
            double total = scanner.nextDouble();

            System.out.println("на сколько человек делим счет: ");
            int peopleCount = scanner.nextInt();

            checkAge(age);
            double perPerson = splitBill(total, peopleCount);
            
            System.out.println("\nклиент: " + name);
            System.out.printf("сумма заказа %.2f руб.%n", total);
            System.out.println("количество человек: " + peopleCount);
            System.out.printf("каждый платит: %.2f руб.%n", perPerson);
        } catch(InputMismatchException e){
            System.out.println("ошибка ввода: нужно вводить числа в правильном порядке");
            System.out.println("пример: возраст 20, сумма 1500.50, количество человек 3.");
        } catch(IllegalArgumentException e){
            System.out.println("ошибка данных: " +  e.getMessage());
        } catch(ArithmeticException e){
            System.out.println("ошибка расчета: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("программа завершила обработку заказа.");
        }
    }

    public static void checkAge(int age){
        if(age < 18){
            throw new IllegalArgumentException("регистрация доступна только с 18 лет");
        }
        if(age > 120){
            throw new IllegalArgumentException("возраст должен быть меньше 120");
        }
    }

    public static double splitBill(double total, int peopleCount){
        if (total <= 0){
            throw new IllegalArgumentException("сумма заказа должна быть больше 0");
        }
        if (peopleCount <= 0){
            throw new ArithmeticException("нельзя разделить счет на 0 человек");
        }
        return total / peopleCount;
    }

}


