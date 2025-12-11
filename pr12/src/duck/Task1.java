package duck;

public class Task1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Кажется, Вы перепутали и решили поделить на ноль");
        }
    }
}