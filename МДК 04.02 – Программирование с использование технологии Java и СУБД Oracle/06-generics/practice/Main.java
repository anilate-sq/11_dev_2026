import java.util.ArrayList;

public class Main {
    public static <T> void printList(ArrayList<T> list, String title) {
        System.out.println("=== " + title + " ===");
        // TODO: выведите элементы списка в формате "- значение"
    }

    public static <T> T getFirst(ArrayList<T> list) {
        // TODO: верните первый элемент или null, если список пуст
        return null;
    }

    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>();
        courses.add("Java");
        courses.add("SQL");
        courses.add("Git");

        ArrayList<Integer> grades = new ArrayList<>();
        grades.add(5);
        grades.add(4);
        grades.add(5);
        grades.add(3);

        printList(courses, "Курсы");
        System.out.println();
        printList(grades, "Оценки");
        System.out.println();

        // TODO: выведите первый курс, первую оценку и размеры списков
    }
}
