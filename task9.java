import java.util.Scanner;

class Employee {
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }
}

public class task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            scanner.close();
            return;
        }

        Employee[] employees = new Employee[n];
        double totalSalary = 0.0;

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            double salary = scanner.nextDouble();
            employees[i] = new Employee(name, salary);
            totalSalary += salary;
        }

        double averageSalary = totalSalary / n;

        for (Employee employee : employees) {
            if (employee.getSalary() > averageSalary) {
                System.out.println(employee.getName());
            }
        }

        scanner.close();
    }
}
