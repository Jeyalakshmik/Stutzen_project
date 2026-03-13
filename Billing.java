import java.util.Scanner;

class Item {
    int id;
    String name;
    double unitPrice;

    Item(int id, String name, double unitPrice) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
    }
}

class Bill {
    int[] itemIds;
    int[] quantities;
    Item[] storeItems;

    Bill(int[] itemIds, int[] quantities, Item[] storeItems) {
        this.itemIds = itemIds;
        this.quantities = quantities;
        this.storeItems = storeItems;
    }

    double calculateTotal() {
        double total = 0;

        System.out.println("\n----- BILL DETAILS -----");

        for (int i = 0; i < itemIds.length; i++) {
            int id = itemIds[i];
            int qty = quantities[i];

            for (Item item : storeItems) {
                if (item.id == id) {

                    double subtotal = item.unitPrice * qty;

                    System.out.println(
                        "Item: " + item.name +
                        " | Qty: " + qty +
                        " | Unit Price: " + item.unitPrice +
                        " | Subtotal: " + subtotal
                    );

                    total += subtotal;
                }
            }
        }

        return total;
    }
}

public class Billing {

    public static void main(String[] args) {

        Item[] storeItems = {
            new Item(1, "Pen", 10),
            new Item(2, "Book", 50),
            new Item(3, "Bag", 500)
        };

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items purchased: ");
        int n = sc.nextInt();

        int[] itemIds = new int[n];
        int[] quantities = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter Item ID: ");
            itemIds[i] = sc.nextInt();

            System.out.print("Enter Quantity: ");
            quantities[i] = sc.nextInt();
        }

        Bill bill = new Bill(itemIds, quantities, storeItems);

        double total = bill.calculateTotal();

        System.out.println("\nTotal Bill Amount: " + total);

        sc.close(); // closes scanner and removes warning
    }
}