
import java.util.Scanner;

interface Bill {
    double calculateBill(int units);
}

class Domestic implements Bill {
    public double calculateBill(int units) {
        return units * 5.0;
    }
}

class Commercial implements Bill {
    public double calculateBill(int units) {
        return units * 10.0;
    }
}

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Domestic");
            System.out.println("2. Commercial");
            System.out.print("Enter customer type: ");
            int choice = sc.nextInt();

            System.out.print("Enter units: ");
            int units = sc.nextInt();

            if (units < 0)
                throw new IllegalArgumentException("Invalid units!");

            Bill b;

            if (choice == 1)
                b = new Domestic();
            else if (choice == 2)
                b = new Commercial();
            else
                throw new IllegalArgumentException("Invalid customer type!");

            System.out.println("Electricity Bill: Rs. " + b.calculateBill(units));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
