import java.util.*;

// Coral class to store details about each coral
class Coral {
    private String name;
    private double price;
    private String type;

    public Coral(String name, double price, String type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public void displayInfo() {
        System.out.println(name + " | Type: " + type + " | Price: ₹" + price);
    }
}

// Order class to manage customer orders
class Order {
    private List<Coral> orderedCorals = new ArrayList<>();

    public void addCoral(Coral coral) {
        orderedCorals.add(coral);
        System.out.println(coral.getName() + " added to your cart.");
    }

    public void displayOrderSummary() {
        if (orderedCorals.isEmpty()) {
            System.out.println("No corals ordered yet!");
            return;
        }

        double total = 0;
        System.out.println("\n🛒 Your Order Summary:");
        for (Coral coral : orderedCorals) {
            System.out.println("- " + coral.getName() + " (₹" + coral.getPrice() + ")");
            total += coral.getPrice();
        }
        System.out.println("Total Amount: ₹" + total);
    }
}

// Main class for Online Coral Service System
public class OnlineCoralService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample coral list
        Coral[] corals = {
            new Coral("Red Sea Coral", 1200, "Soft Coral"),
            new Coral("Blue Ridge Coral", 2500, "Hard Coral"),
            new Coral("Green Star Coral", 900, "Soft Coral"),
            new Coral("Brain Coral", 3000, "Hard Coral")
        };

        Order order = new Order();
        int choice;

        do {
            System.out.println("\n====== 🪸 Online Coral Service ======");
            System.out.println("1. View Available Corals");
            System.out.println("2. Order Coral");
            System.out.println("3. View My Order");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Corals:");
                    for (int i = 0; i < corals.length; i++) {
                        System.out.print((i + 1) + ". ");
                        corals[i].displayInfo();
                    }
                    break;

                case 2:
                    System.out.print("\nEnter coral number to order: ");
                    int cnum = sc.nextInt();
                    if (cnum >= 1 && cnum <= corals.length) {
                        order.addCoral(corals[cnum - 1]);
                    } else {
                        System.out.println("Invalid selection!");
                    }
                    break;

                case 3:
                    order.displayOrderSummary();
                    break;

                case 4:
                    System.out.println("Thank you for visiting the Coral Service! 🌊");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
