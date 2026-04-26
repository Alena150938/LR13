package Primer;

public class Pr6 {

    public static void main(String[] args) {
        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (ArithmeticException e) {
            System.out.println("1");
        } catch (RuntimeException e) {        // ← сначала дочерний класс
            System.out.println("3");
        } catch (Exception e) {               // ← потом родительский
            System.out.println("2");
        }
        System.out.println("4");
    }
}
