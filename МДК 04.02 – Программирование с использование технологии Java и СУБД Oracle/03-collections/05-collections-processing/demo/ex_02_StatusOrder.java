import java.util.ArrayList;

public class ex_02_StatusOrder {
    public static void main(String[] args) {
        ArrayList<String> statuses = new ArrayList<>();
        statuses.add("Оплачен");
        statuses.add("Ожидает оплаты");
        statuses.add("Оплачен");

        int paidCount = 0;
        for (String status : statuses) {
            if (!status.equals("Оплачен")) {
                paidCount++;
            }
        }

        System.out.println("Неоплачено заказов: " + paidCount);
    }
}
