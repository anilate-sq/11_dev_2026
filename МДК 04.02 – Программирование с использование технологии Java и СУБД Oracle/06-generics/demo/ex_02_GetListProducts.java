import java.util.ArrayList;

public class ex_02_GetListProducts {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        products.add("Хлеб");
        products.add("Молоко");
        // products.add(100); // Ошибка компиляции: ожидается String

        for (String product : products) {
            System.out.println("Товар: " + product);
        }
    }
}
