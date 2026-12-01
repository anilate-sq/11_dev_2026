import java.util.Map;
import java.util.HashMap;

class ex_02_RemnantsProduct{
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Блокнот", 24);
        stock.put("Ручка", 50);
        stock.put("Папка", 12);

        String product = "Ручка";
        System.out.println(product + ": " + stock.getOrDefault(product, 0) + " шт.");

    }
}