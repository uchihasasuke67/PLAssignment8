import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

class Student {
    private final String name;
    private final int mathScore;
    private final int physicsScore;
    private final int chemistryScore;

    Student(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }

    String getName() {
        return name;
    }
}

public class Task7 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            int math = scanner.nextInt();
            int physics = scanner.nextInt();
            int chemistry = scanner.nextInt();
            students.add(new Student(name, math, physics, chemistry));
        }

        for (Student student : students) {
            if (student.hasPassed()) {
                System.out.println(student.getName() + " " + student.average());
            }
        }

        scanner.close();
    }
}
