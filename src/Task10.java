import java.util.*;

public class Task10 {
    static class Book {
        String title, author;
        int year;
        Book(String title, String author, int year) { this.title = title; this.author = author; this.year = year; }
        @Override public String toString() { return title + " " + author + " " + year; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Book> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {

            String[] p = sc.nextLine().trim().split("\\s+");
            int year = Integer.parseInt(p[p.length - 1]);
            String author = p[p.length - 2];
            String title = String.join(" ", Arrays.copyOf(p, p.length - 2));
            list.add(new Book(title, author, year));
        }
        for (Book b : list) if (b.year > 2000) System.out.println(b);
    }
}
