package Primer;

public class Pr2 {

    public static void main(String[] args) {
        try {
            System.out.println("0");
            if (true) {
                throw new RuntimeException("Непроверяемая ошибка");
            }
            System.out.println("1"); // теперь достижим, но не выполнится
        } catch (Exception e) {
            System.out.println("2 " + e);
        }
        System.out.println("3");
    }
}

