
/**
 * FIX_ME: класс должен быть final, если не предполагается наследование.
 * public class Line {
 */
public final class Line {
    /**
    * FIX_ME: поля класса были изменяемыми (без final), что нарушает принцип immutability.
    * Для объектов типа Line логично, чтобы start и end не менялись после создания.
    * private Point start;
    * private Point end;
    */
    private final Point start;
    private final Point end;

    /**
     * FIX_ME: конструктор корректный, но this можно не использовать, если нет конфликта имён. Присвоение самому себе использовать нельзя, поэтому оставим как есть
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * FIX_ME: геттеры не должны использовать this, если нет конфликта имён. Исправим скобки
     * public Point getStart() { return this.start; }
     */
    public Point getStart() {
        return start;
    }

    /**
     * FIX_ME: аналогично getStart().
     * public Point getEnd() { return this.end; }
     */
    public Point getEnd() {
        return end;
    }

    /**
     * FIX_ME: отсутствует @Override.
     * FIX_ME: переменная var10000 - артефакт декомпиляции, её нельзя использовать.
     * FIX_ME: String.valueOf(this.start) избыточно, т.к. start.toString() вызывается автоматически.
     * public String toString() {
     *     String var10000 = String.valueOf(this.start);
     *     return "Линия от " + var10000 + " до " + String.valueOf(this.end);
     * }
     */
    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
