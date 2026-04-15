import java.util.Scanner;

/**
 * FIX_ME: пустой конструктор в утилитарном классе не нужен.
 * public Check() {}
 * Новый код: конструктор удалён.
 */
public class Check {
    public static int validateIntInput(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Некорректный ввод. Пожалуйста, попробуйте еще раз.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    /**
     * FIX_ME: бесконечный цикл while(true) допустим, но лучше использовать for(;;) или вынести return.
     * FIX_ME: input.trim().isEmpty() — корректно, но можно использовать isBlank() (Java 11+).
     * public static String validateStringInput(Scanner scanner) {
     *     while(true) {
     *         String input = scanner.nextLine();
     *         if (!input.trim().isEmpty()) {
     *             return input;
     *         }
     *         System.out.println("Некорректный ввод. Пожалуйста, введите непустую строку.");
     *     }
     * }
     */
    public static String validateStringInput(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return input;
            }
            System.out.println("Некорректный ввод. Пожалуйста, введите непустую строку.");
        }
    }
}
