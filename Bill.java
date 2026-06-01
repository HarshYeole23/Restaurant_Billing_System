import java.time.LocalDateTime;

class Bill {

    public static void generateBill(int qty1, int qty2, int qty3, int qty4) {

        Pizza p1 = new Pizza("Margherita Pizza", 100);
        Pizza p2 = new Pizza("Veg Loaded Pizza", 120);
        Pizza p3 = new Pizza("Sweet Corn Pizza", 130);
        Pizza p4 = new Pizza("Capsicum Pizza", 110);

        double subtotal =
                qty1 * p1.price +
                qty2 * p2.price +
                qty3 * p3.price +
                qty4 * p4.price;

        double gst = subtotal * 0.18;
        double total = subtotal + gst;

        System.out.println("\n================================");
        System.out.println("       PIZZA MANIA");
        System.out.println("================================");
        System.out.println("Bill Date : " + LocalDateTime.now());

        if (qty1 > 0)
            System.out.println(p1.name + " x " + qty1 + " = ₹" + qty1 * p1.price);

        if (qty2 > 0)
            System.out.println(p2.name + " x " + qty2 + " = ₹" + qty2 * p2.price);

        if (qty3 > 0)
            System.out.println(p3.name + " x " + qty3 + " = ₹" + qty3 * p3.price);

        if (qty4 > 0)
            System.out.println(p4.name + " x " + qty4 + " = ₹" + qty4 * p4.price);

        System.out.println("--------------------------------");
        System.out.println("Subtotal : ₹" + subtotal);
        System.out.println("GST (18%): ₹" + gst);
        System.out.println("Total    : ₹" + total);
        System.out.println("================================");
        System.out.println("Thank You! Visit Again");
    }
}
