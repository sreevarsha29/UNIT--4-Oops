import java.util.*;

public class InventorySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> stock = new HashMap<>();

        int choice;

        while (true) {

            System.out.println("\n1 Add Item");
            System.out.println("2 Sell Item");
            System.out.println("3 Show Inventory");
            System.out.println("4 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter item name: ");
                String name = sc.nextLine();

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                stock.put(name, qty);

                System.out.println("Item Added");
            }

            else if (choice == 2) {

                System.out.print("Enter item name: ");
                String name = sc.nextLine();

                if (stock.containsKey(name)) {

                    System.out.print("Enter quantity to sell: ");
                    int q = sc.nextInt();

                    int current = stock.get(name);

                    if (q <= current) {

                        stock.put(name, current - q);
                        System.out.println("Item Sold");

                    } else {

                        System.out.println("Not enough stock");
                    }

                } else {

                    System.out.println("Item not found");
                }
            }

            else if (choice == 3) {

                System.out.println("\nInventory:");

                for (String item : stock.keySet()) {

                    System.out.println(item + " : " + stock.get(item));
                }
            }

            else if (choice == 4) {

                System.out.println("Exit");
                break;
            }

            else {

                System.out.println("Invalid choice");
            }
        }
    }
}