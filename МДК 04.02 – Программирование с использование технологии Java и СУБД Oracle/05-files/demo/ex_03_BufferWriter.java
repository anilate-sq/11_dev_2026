import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ex_03_BufferWriter {
    public static void main(String[] args) {
        Path path = Path.of("log.txt");

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("Программа запущена");
            writer.newLine();
            writer.write("Пользователь открыл каталог товаров");
            writer.newLine();
            writer.write("Программа завершена");
        } catch (IOException e) {
        }
    }
}
