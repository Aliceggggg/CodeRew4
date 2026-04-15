// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class Fraction {
   private int numerator;
   private int denominator;

   public Fraction(int numerator, int denominator) {
      if (denominator == 0) {
         throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
      } else {
         this.numerator = numerator;
         this.denominator = denominator;
         this.simplify();
      }
   }

   public Fraction(Scanner scanner) {
      this.inputFraction(scanner);
      this.simplify();
   }

   private void inputFraction(Scanner scanner) {
      while(true) {
         System.out.print("Введите числитель: ");
         this.numerator = Check.validateIntInput(scanner);
         System.out.print("Введите знаменатель: ");
         this.denominator = Check.validateIntInput(scanner);
         if (this.denominator != 0) {
            return;
         }

         System.out.println("Знаменатель не может быть равен нулю. Пожалуйста, введите снова.");
      }
   }

   private void simplify() {
      int gcd = this.gcd(this.numerator, this.denominator);
      this.numerator /= gcd;
      this.denominator /= gcd;
      if (this.denominator < 0) {
         this.numerator = -this.numerator;
         this.denominator = -this.denominator;
      }

   }

   private int gcd(int a, int b) {
      return b == 0 ? Math.abs(a) : this.gcd(b, a % b);
   }

   public String toString() {
      return this.numerator + "/" + this.denominator;
   }

   public Fraction sum(Fraction other) {
      int newNumerator = this.numerator * other.denominator + other.numerator * this.denominator;
      int newDenominator = this.denominator * other.denominator;
      return new Fraction(newNumerator, newDenominator);
   }

   public Fraction minus(Fraction other) {
      int newNumerator = this.numerator * other.denominator - other.numerator * this.denominator;
      int newDenominator = this.denominator * other.denominator;
      return new Fraction(newNumerator, newDenominator);
   }

   public Fraction multiply(Fraction other) {
      int newNumerator = this.numerator * other.numerator;
      int newDenominator = this.denominator * other.denominator;
      return new Fraction(newNumerator, newDenominator);
   }

   public Fraction div(Fraction other) {
      if (other.numerator == 0) {
         throw new ArithmeticException("Деление на ноль невозможно");
      } else {
         int newNumerator = this.numerator * other.denominator;
         int newDenominator = this.denominator * other.numerator;
         return new Fraction(newNumerator, newDenominator);
      }
   }

   public Fraction sum(int other) {
      return this.sum(new Fraction(other, 1));
   }

   public Fraction minus(int other) {
      return this.minus(new Fraction(other, 1));
   }

   public Fraction multiply(int other) {
      return new Fraction(this.numerator * other, this.denominator);
   }

   public Fraction div(int other) {
      if (other == 0) {
         throw new ArithmeticException("Деление на ноль невозможно");
      } else {
         return new Fraction(this.numerator, this.denominator * other);
      }
   }
}
