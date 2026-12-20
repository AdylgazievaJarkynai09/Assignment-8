import java.util.*;

public class Task3 {
    static class Rectangle {
        int width, height;
        Rectangle(int width, int height) { this.width = width; this.height = height; }
        int area() { return width * height; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            Rectangle r = new Rectangle(sc.nextInt(), sc.nextInt());
            System.out.println(r.area());
        }
    }
}
