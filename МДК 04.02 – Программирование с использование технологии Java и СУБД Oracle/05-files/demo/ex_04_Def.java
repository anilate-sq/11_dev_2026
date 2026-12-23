import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ex_04_Def {
    public static void main(String[] args) {
        Path path = Path.of("report.txt");

        if (!Files.exists(path)) {
            System.out.println("Файл отчёта ещё не создан: " + path);
            return;
        }

        try {
            String report = Files.readString(path);
            System.out.println("Содержимое отчёта:");
            System.out.println(report);
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
