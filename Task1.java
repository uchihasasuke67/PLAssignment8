
import java.util.Scanner;

class Student {
    String name;
    String surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }

    void printInfo() {
        System.out.println(name + " " + surname + " " + grade);
    }
}

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            String surname = scanner.next();
            int grade = scanner.nextInt();
            students[i] = new Student(name, surname, grade);
        }

        for (Student student : students) {
            if (student.grade > 75) {
                student.printInfo();
            }
        }

        scanner.close();
    }
}