import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("notes.txt");

        try {
            ArrayList<String> notes = new ArrayList<>();
            notes.add("Купить учебник по Java");
            notes.add("Повторить тему ArrayList");
            notes.add("Сделать практическую работу");

            Files.write(path, notes);
            System.out.println("Заметки сохранены в файл.");
            System.out.println();
            System.out.println("Заметки из файла:");

            List<String> lines = Files.readAllLines(path);
            // TODO: выведите заметки с нумерацией

            // TODO: дозапишите ещё одну заметку в конец файла через BufferedWriter и try-with-resources

            System.out.println();
            System.out.println("Заметка добавлена.");
            System.out.println();
            System.out.println("Итоговый список:");

            // TODO: прочитайте файл снова и выведите итоговый список

            // TODO: выведите количество заметок
            System.out.println("Всего заметок: " + lines.size());

        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }
}
