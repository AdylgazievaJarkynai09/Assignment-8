import java.util.*;

public class Task8 {
    static class Fraction {
        int numerator, denominator;
        Fraction(int n, int d) { numerator = n; denominator = d; }

        static int gcd(int a, int b) { return b == 0 ? Math.abs(a) : gcd(b, a % b); }

        Fraction add(Fraction o) {
            int n = numerator * o.denominator + o.numerator * denominator;
            int d = denominator * o.denominator;
            int g = gcd(n, d);
            return new Fraction(n / g, d / g);
        }
        @Override public String toString() { return numerator + "/" + denominator; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction a = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction b = new Fraction(sc.nextInt(), sc.nextInt());
        System.out.println(a.add(b));
    }
}
