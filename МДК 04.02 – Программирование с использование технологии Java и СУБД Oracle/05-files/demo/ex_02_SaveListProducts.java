import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ex_02_SaveListProducts {
    public static void main(String[] args) {
        Path path = Path.of("shopping.txt");
        try {
            List<String> items = List.of("Хлеб", "Молоко", "Сыр", "Глазированный сырок", "Пицца Пеперонни");
            Files.write(path, items);
            List<String> loadedItems = Files.readAllLines(path);
            System.out.println("Список покупок: ");
            for (String item : loadedItems){
                System.out.println("- " + item);
            }
        } catch(IOException e) {
            
        }
    }
}
