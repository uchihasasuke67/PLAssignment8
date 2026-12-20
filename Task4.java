import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Temperature {
    private final String city;
    private final double value;

    Temperature(String city, double value) {
        this.city = city;
        this.value = value;
    }

    public double getTemperature() {
        return value;
    }

    @Override
    public String toString() {
        if (value == (long) value) {
            return city + " " + (long) value;
        }
        return city + " " + value;
    }
}

public class Task4 {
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

        List<Temperature> records = new ArrayList<>();
        double maxTemp = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < n; i++) {
            String city = scanner.next();
            double value = scanner.nextDouble();
            Temperature record = new Temperature(city, value);
            records.add(record);

            if (record.getTemperature() > maxTemp) {
                maxTemp = record.getTemperature();
            }
        }

        for (Temperature record : records) {
            if (Double.compare(record.getTemperature(), maxTemp) == 0) {
                System.out.println(record);
            }
        }

        scanner.close();
    }
}