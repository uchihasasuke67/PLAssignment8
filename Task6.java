import java.util.Locale;
import java.util.Scanner;

class Circle {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}

public class Task6 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        Circle[] circles = new Circle[n];

        for (int i = 0; i < n; i++) {
            double radius = scanner.nextDouble();
            circles[i] = new Circle(radius);
        }

        for (Circle circle : circles) {
            System.out.printf("%.2f %.2f%n", circle.area(), circle.circumference());
        }

        scanner.close();
    }
}
