import java.util.ArrayList;

public class ex_03_AccessesProducts {
   public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        products.add("Клавиатура — в наличии");
        products.add("Мышь —  отсутствует");
        products.add("Монитор — в наличии");

        ArrayList<String> available = new ArrayList<>();
        for (String product : products) {
            if (product.endsWith("в наличии")) {
                available.add(product);
            }
        }

        System.out.println("Доступные товары:");
        for (String product : available) {
            System.out.println(product);
        }
   } 
}
