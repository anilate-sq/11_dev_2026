import java.util.ArrayList;
import java.util.Collections;


class ex_01_CollectionsIntro{
    public static void main(String[] args) { 
        ArrayList<Integer> prices = new ArrayList<>();
        prices.add(250);
        prices.add(120);
        prices.add(400);
        
        int total = 0;
        // for range based
        for (int price : prices) {
            if (price >= 200) {
                total += price;
            }
        }
        System.out.println(total);
        Collections.sort(prices); // Сортируем по возрастанию
        System.out.println(prices);     
    }
}