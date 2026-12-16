public class ex_02_checkBussinessRule {
    public static void main(String[] args) {
        try{
            registerUser("Anna", -5);
        } catch(IllegalArgumentException e){
            System.out.println("[ошибка]: " + e.getMessage());
        }
    }

    public static void registerUser(String name, int age){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("имя не может быть пустым");    
        }
        if (age < 0 || age > 120){
            throw new IllegalArgumentException("возраст должен быть в диапозоне от 0 до 120");
        }
        System.out.println("пользователь зарегестрирован: " + name + " " + age);
    }
}
