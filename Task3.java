import java.util.Scanner;

class Rectangle {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        Rectangle[] rectangles = new Rectangle[n];

        for (int i = 0; i < n; i++) {
            double width = scanner.nextDouble();
            double height = scanner.nextDouble();
            rectangles[i] = new Rectangle(width, height);
        }

        for (Rectangle rect : rectangles) {
            double area = rect.area();
            if (area == (long) area) {
                System.out.println((long) area);
            } else {
                System.out.println(area);
            }
        }

        scanner.close();
    }
}