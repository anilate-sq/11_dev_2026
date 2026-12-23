public class ex_03_GenericsFunction {

    // Функция для вывода массива разных типов
    public static <T> void printArray(T[] items){
        for (T item : items){
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        String[] names = {"Анна", "Илья", "Мария"};
        Integer[] scopes = {90, 75, 88};
        
        printArray(names);
        System.out.println("---");
        printArray(scopes);
    }    
}
