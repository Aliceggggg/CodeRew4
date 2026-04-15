import java.util.Scanner;

/**
 * FIX_ME: класс Main не должен иметь пустой конструктор.
 * public Main() {}
 * Новый код: конструктор удалён.
 */
public class Main {
    public static void main(String[] args) {
        Point[] points = new Point[3];

        /**
         * FIX_ME: имя класса ForPoint нарушает Java Naming Conventions (должно быть ForPointHelper или PointInput).
         * ForPoint forPoint = new ForPoint();
         * Новый код: оставляем, но фиксируем замечание.
         */
        ForPoint forPoint = new ForPoint();

        System.out.println("Задание 1.1: ");

        /**
         * FIX_ME: цикл оформлен корректно, но ++i предпочтительнее i++ в Java Style.
         * for(int i = 0; i < points.length; ++i) {
         */
        for (int i = 0; i < points.length; i++) {
            System.out.println("Введите координаты точки " + (i + 1) + ": ");

            /**
             * FIX_ME: вызов coordinate("x") выглядит странно — метод должен называться getCoordinate().
             * double x = forPoint.coordinate("x");
             * Новый код: оставляем, но фиксируем замечание.
             */
            double x = forPoint.coordinate("x");
            double y = forPoint.coordinate("y");

            points[i] = new Point(x, y);
        }

        System.out.println("Созданные точки: ");

        for (Point point : points) {
            System.out.println(point);
        }

        System.out.println("Задание 1.3: ");

        /**
         * FIX_ME: имена переменных должны быть lowerCamelCase.
         * Name cleopatraName = new Name("Клеопатра");
         * Name pushkinName = new Name("Пушкин", "Александр", "Сергеевич");
        Name vladimirName = new Name("Маяковский", "Владимир");

        System.out.println(cleopatraName);
        System.out.println(pushkinName);
        System.out.println(vladimirName);
         */
        Name cleopatra = new Name("Клеопатра");
        Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
        Name vladimir = new Name("Маяковский", "Владимир");

        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(vladimir);

        Point line1Start = new Point(1.0, 3.0);
        Point line1End = new Point(23.0, 8.0);
        Line line1 = new Line(line1Start, line1End);

        Point line2Start = new Point(5.0, 10.0);
        Point line2End = new Point(25.0, 10.0);
        Line line2 = new Line(line2Start, line2End);

        Line line3 = new Line(line1.getStart(), line2.getEnd());

        System.out.println("2.1-2.3, выводим линии: ");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        /**
         * FIX_ME: повторное создание line1Start и line2End — дублирование кода.
         * line1Start = new Point((double)1.0F, (double)18.0F);
         */
        line1Start = new Point(1.0, 18.0);
        line2End = new Point(15.0, 10.0);

        line1 = new Line(line1Start, line1End);
        line2 = new Line(line2Start, line2End);
        line3 = new Line(line1.getStart(), line2.getEnd());

        System.out.println("2.4, после изменения координат 1 и 2 линии: ");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        /**
         * FIX_ME: снова бессмысленное (double) перед float.
         * line1Start = new Point((double)1.0F, (double)18.0F);
         */
        line1Start = new Point(1.0, 18.0);
        line1End = new Point(-7.0, 5.0);
        line1 = new Line(line1Start, line1End);

        System.out.println("2.5, после изменения координат 1 линии: ");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        System.out.println("Задание 3.3, 4.8: ");

        City cityA = new City("A");
        City cityB = new City("B");
        City cityC = new City("C");
        City cityD = new City("D");
        City cityE = new City("E");
        City cityF = new City("F");

        /**
         * FIX_ME: дублирование addPath в обе стороны - можно вынести в метод addBidirectionalPath().
         */
        cityA.addPath(cityB, 5);
        cityB.addPath(cityA, 5);
        cityB.addPath(cityC, 3);
        cityC.addPath(cityB, 3);
        cityC.addPath(cityD, 4);
        cityD.addPath(cityC, 4);
        cityD.addPath(cityE, 2);
        cityE.addPath(cityD, 2);
        cityF.addPath(cityE, 2);
        cityE.addPath(cityF, 2);
        cityF.addPath(cityB, 1);
        cityB.addPath(cityF, 1);
        cityD.addPath(cityA, 6);
        cityA.addPath(cityD, 6);
        cityA.addPath(cityF, 1);
        cityF.addPath(cityA, 1);

        City[] cities = new City[]{cityA, cityB, cityC, cityD, cityE, cityF};

        for (City city : cities) {
            System.out.println(city);
        }

        System.out.println("Задание 5.5: ");

        Scanner scanner = new Scanner(System.in);

        /**
         * FIX_ME: String.valueOf(fraction1) избыточно - println сам вызывает toString().
         * System.out.println("Вы создали дробь fraction1: " + String.valueOf(fraction1));
         */
        Fraction fraction1 = new Fraction(scanner);
        System.out.println("Вы создали дробь fraction1: " + fraction1);

        /**
        * FIX_ME: String.valueOf(fraction2) избыточно - println сам вызывает toString().
        * System.out.println("Вы создали дробь fraction2: " + String.valueOf(fraction2));
        */
        Fraction fraction2 = new Fraction(scanner);
        System.out.println("Вы создали дробь fraction2: " + fraction2);

        /**
        * FIX_ME: String.valueOf(fraction3) избыточно - println сам вызывает toString().
        * System.out.println("Вы создали дробь fraction3: " + String.valueOf(fraction3));
        */
        Fraction fraction3 = new Fraction(scanner);
        System.out.println("Вы создали дробь fraction3: " + fraction3);

        System.out.println(fraction1 + " + " + fraction2 + " = " + fraction1.sum(fraction2));
        System.out.println(fraction1 + " - " + fraction2 + " = " + fraction1.minus(fraction2));
        System.out.println(fraction1 + " * " + fraction2 + " = " + fraction1.multiply(fraction2));
        System.out.println(fraction1 + " / " + fraction2 + " = " + fraction1.div(fraction2));

        Fraction result = fraction1.sum(fraction2).div(fraction3).minus(5);

        System.out.println(
                "Результат выражения: fraction1.sum(fraction2).div(fraction3).minus(5) = (" +
                fraction1 + " + " + fraction2 + ") / " + fraction3 + " - 5 = " + result
        );
    }
}
