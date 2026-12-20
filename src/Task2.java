import java.util.*;

public class Task2 {
    static class Point {
        double x, y;
        Point(double x, double y) { this.x = x; this.y = y; }
        double distance(Point p) {
            double dx = x - p.x, dy = y - p.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Point a = new Point(sc.nextDouble(), sc.nextDouble());
        Point b = new Point(sc.nextDouble(), sc.nextDouble());
        System.out.println(String.format(Locale.US, "%.2f", a.distance(b)));
    }
}
