// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class ForPoint {
       /**
     * FIX_ME: поле scanner должно быть final, так как оно не меняется после инициализации.
     * private Scanner scanner;
     */
   private final Scanner scanner;

   /*FIX_ME: this.scanner = new Scanner(System.in) — допустимо, но лучше передавать Scanner извне.
     * Это улучшает тестируемость и архитектуру.
     */
   public ForPoint() {
      this.scanner = new Scanner(System.in);
   }

   public double coordinate(String coordinate) {
      // FIX_ME: while(true) — допустимо, но лучше избегать бесконечных циклов.
      while(true) {
         System.out.print("Введите координату " + coordinate + ": ");
         if (this.scanner.hasNextDouble()) {
                  /**
                 * FIX_ME: переменная c названа слишком коротко — нарушает Java Style.
                 * double c = this.scanner.nextDouble();
                 */
            double value = this.scanner.nextDouble();
            return value;
         }

         System.out.println("Ошибка! Пожалуйста введите число: ");
         this.scanner.nextLine();
      }
   }
}
