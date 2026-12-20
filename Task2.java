import java.util.Locale;
import java.util.Scanner;

class Point {
    double x;
    double y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        double dx = this.x - p.x;
        double dy = this.y - p.y;
        return Math.hypot(dx, dy);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextDouble()) {
            scanner.close();
            return;
        }

        Point p1 = new Point(scanner.nextDouble(), scanner.nextDouble());
        Point p2 = new Point(scanner.nextDouble(), scanner.nextDouble());

        double dist = p1.distance(p2);
        System.out.printf("%.2f%n", dist);

        scanner.close();
    }
}