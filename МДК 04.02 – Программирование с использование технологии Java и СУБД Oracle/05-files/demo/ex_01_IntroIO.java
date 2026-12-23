import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ex_01_IntroIO {
    public static void main(String[] args) {
       Path path = Path.of("notes.txt");
       try{
            Files.writeString(path, "Первая заметка\n");
            String content = Files.readString(path);
            System.out.println(content);
            Files.write(path, List.of("Вторая заметка", "Третья заметка"));
            List<String> lines = Files.readAllLines(path);
            System.out.println("Строк в файле: " + lines);
            System.out.println("Строк в файле: " + lines.size());
        } catch (IOException e){
        }
    }
}
