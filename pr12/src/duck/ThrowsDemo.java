package duck;

import java.util.Scanner;

public class ThrowsDemo {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.getKey();
    }

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        boolean success = false;
        while (!success) {
            try {
                System.out.print("Введите ключ: ");
                String key = myScanner.next();
                printDetails(key);
                success = true;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Попробуйте еще раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key.equals("error")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}