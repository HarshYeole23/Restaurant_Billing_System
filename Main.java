import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;
        int choice;

        do {

            System.out.println("\n===== PIZZA MANIA =====");
            System.out.println("1. Margherita Pizza ₹100");
            System.out.println("2. Veg Loaded Pizza ₹120");
            System.out.println("3. Sweet Corn Pizza ₹130");
            System.out.println("4. Capsicum Pizza ₹110");
            System.out.println("5. Generate Bill");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Quantity: ");
                    qty1 += sc.nextInt();
                    break;

                case 2:
                    System.out.print("Quantity: ");
                    qty2 += sc.nextInt();
                    break;

                case 3:
                    System.out.print("Quantity: ");
                    qty3 += sc.nextInt();
                    break;

                case 4:
                    System.out.print("Quantity: ");
                    qty4 += sc.nextInt();
                    break;

                case 5:
                    Bill.generateBill(qty1, qty2, qty3, qty4);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
