import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RentalSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Integer> itemRent = new HashMap<>();
        itemRent.put("Sheet", 10);
        itemRent.put("Pipe", 20);
        itemRent.put("Column Box", 30);

        System.out.println("Available Items:");
        for (String item : itemRent.keySet()) {
            System.out.println("- " + item);
        }

        System.out.print("\nEnter Item Name: ");
        String selectedItem = sc.nextLine();

        if (itemRent.containsKey(selectedItem)) {

            int rentPerDay = itemRent.get(selectedItem);

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter Number of Days: ");
            int days = sc.nextInt();

            System.out.print("Enter Damaged Items: ");
            int damaged = sc.nextInt();

            System.out.print("Enter Damage Charge per Item: ");
            double damageCharge = sc.nextDouble();

            System.out.print("Enter Advance Amount: ");
            double advance = sc.nextDouble();

            double totalRent = quantity * rentPerDay * days;
            double damageCost = damaged * damageCharge;
            double finalAmount = totalRent + damageCost;
            double balance = finalAmount - advance;

            System.out.println("\n--- BILL DETAILS ---");
            System.out.println("Selected Item: " + selectedItem);
            System.out.println("Rent per Day: " + rentPerDay);
            System.out.println("Total Rent: " + totalRent);
            System.out.println("Damage Cost: " + damageCost);
            System.out.println("Final Amount: " + finalAmount);
            System.out.println("Balance: " + balance);

        } else {
            System.out.println("Invalid item selected.");
        }

        sc.close();
    }
}