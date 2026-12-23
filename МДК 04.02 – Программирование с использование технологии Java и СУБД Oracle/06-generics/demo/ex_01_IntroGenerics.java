import java.util.ArrayList;

public class ex_01_IntroGenerics {
   public static void main(String[] args) {
        ArrayList<String> names = new ArrayList();
        names.add("Анна");
        names.add("Илья");

        String first = names.get(0);
        System.out.println(first);
   } 
}
