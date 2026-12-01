// Импорт нужных технологий
import java.util.HashMap;
import java.util.Map;

public class ex_01_IntroMap {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        // добавляем новые пары ключ-значение
        stock.put("Кофе", 12);
        stock.put("Чай", 8);
        int coffeeCount = stock.getOrDefault("Кофе", 0);
        System.out.println(stock.get("Кофе")); // Получаем значение
        System.out.println("\nКоличество кофе: " + coffeeCount);

        System.out.println("\n=======================");
        System.out.println("Сводка по товарам");
        System.out.println("=======================");
        // вывод содержания stock
        for (Map.Entry<String, Integer> item : stock.entrySet()){
            System.out.println(item.getKey() + ": " + item.getValue());
        }
    }
}
