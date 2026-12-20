import java.util.*;

public class Task6 {
    static class Circle {
        double radius;
        Circle(double radius) { this.radius = radius; }
        double area() { return Math.PI * radius * radius; }
        double circumference() { return 2 * Math.PI * radius; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            Circle c = new Circle(sc.nextDouble());
            System.out.println(String.format(Locale.US, "%.2f %.2f", c.area(), c.circumference()));
        }
    }
}
