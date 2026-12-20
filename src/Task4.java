import java.util.*;

public class Task4 {
    static class Temperature {
        String city;
        int value;
        Temperature(String city, int value) { this.city = city; this.value = value; }
        int getTemperature() { return value; }
        @Override public String toString() { return city + " " + value; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> list = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            Temperature t = new Temperature(sc.next(), sc.nextInt());
            list.add(t);
            max = Math.max(max, t.getTemperature());
        }
        for (Temperature t : list) if (t.getTemperature() == max) System.out.println(t);
    }
}
