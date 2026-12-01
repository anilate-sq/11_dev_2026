import java.util.Map;
import java.util.HashMap;

public class ex_03_CountInquiries {
    public static void main(String[] args) {
        String[] pages = {"/home", "/catalog", "/home", "/about"};
        Map<String, Integer> visits = new HashMap<>();

        for (String page : pages){
            int currentCount = visits.getOrDefault(page, 0);
            visits.put(page, currentCount + 1);
        }

        for (Map.Entry<String, Integer> entry : visits.entrySet()){
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
        
    }
    
}
