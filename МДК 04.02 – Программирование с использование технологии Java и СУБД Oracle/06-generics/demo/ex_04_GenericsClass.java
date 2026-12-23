// Создание отдельного типа
class Box<T>{
    private T value;
    public Box(T value){
        this.value = value;
    }

    public T getValue(){
        return value;
    }

    public void setValue(T value){
        this.value = value;
    }
}

public class ex_04_GenericsClass {
   public static void main(String[] args) {
        Box<String> message = new Box<>("Заказ готов");
        Box<Integer> count = new Box<>(3);
        System.out.println(message.getValue());
        System.out.println("Количество: " + count.getValue());
        count.setValue(count.getValue()+1);
        System.out.println("Количество: " + count.getValue());
   } 
}
