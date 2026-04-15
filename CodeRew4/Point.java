/**
 * FIX_ME: класс должен быть final, если не предполагается наследование.
 * public class Point {
 */
public final class Point {
    private double x;
    private double y;

    /**
     * FIX_ME: конструктор должен использовать прямое присваивание без this, если нет конфликта имён, но присваивание самому себе - ошибка, поэтому оставим как есть
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * FIX_ME: геттер не должен использовать this.x, если нет конфликта имён. Исправим положение строк
     * public double getX() { return this.x; }
     */
    public double getX() {
        return x;
    }

    /**
     * FIX_ME: аналогично getX().
     * public double getY() { return this.y; }
     */
    public double getY() {
        return y;
    }

    /**
     * FIX_ME: сеттеры нарушают принцип immutability, но оставляем, так как это часть задания. Исправим положение скоб
     * public void setX(double x) { this.x = x; }
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * FIX_ME: аналогично setX().
     * public void setY(double y) { this.y = y; }
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
    FIX_ME: отсутствует аннотация @Override.
    FIX_ME: формат строки "{ x;y }" не соответствует Java‑стилю.
    
    public String toString() {
        return "{ " + this.x + ";" + this.y + "}";
    }
    */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
