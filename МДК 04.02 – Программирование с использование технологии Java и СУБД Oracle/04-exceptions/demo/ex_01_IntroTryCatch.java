class ex_01_IntroTryCatch{
    public static int parseAge(String text){
        int age = Integer.parseInt(text); // может выйти NumberFormatException
        if(age < 0 || age > 120){
            throw new IllegalArgumentException("возраст должен быть от 0 до 1");
        }
        return age;
    }

    public static void main(String[] args) {
        try{
            // код, который может вызывать исключение

            int a = 25 / 2;
            System.out.println(a);
        } catch(ArithmeticException e){
            // реакция на определенную ошибку или на все ошибки
            System.out.println("нельзя делить на 0");
        }
        finally{
            // выполняется всегда
            System.out.println("блок finally выполнен");
        }

        try{
            parseAge("25");
            // parseAge("225");
            parseAge("абвгд");
        }
        catch(Exception e){
            System.out.println("[ошибка]: " + e.getMessage());
        }
        finally{
            System.out.println("проверка завершена");
        }
        
    }
}