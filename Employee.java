import java.util.*;
import java.util.regex.*;

class EmployeeData {
    int id;
    String name;
    double salary;
    String department;

    EmployeeData(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary + " " + department;
    }
}

class Product {
    int id;
    String name;
    double price;
    int qty;

    Product(int id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + price + " " + qty;
    }
}

public class Employee {

    private static List<Product> products = new ArrayList<>();
    private static List<EmployeeData> employees = new ArrayList<>();

    private static boolean login(Scanner sc) {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (!Pattern.compile(emailRegex).matcher(email).matches()) {
            System.out.println("Invalid email format!");
            return false;
        }

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (password.length() < 6) {
            System.out.println("Password must contain at least 6 characters!");
            return false;
        }

        System.out.println("Login Successful!\n");
        return true;
    }

    private static void productMenu(Scanner sc) {

        while (true) {

            System.out.println("\n--- Product Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Main Menu");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter qty: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    products.add(new Product(id, name, price, qty));
                    System.out.println("Product added!");
                    break;

                case 2:
                    System.out.println("Product List:");
                    products.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter product id to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    for (Product p : products) {
                        if (p.id == uid) {

                            System.out.print("Enter new name: ");
                            p.name = sc.nextLine();

                            System.out.print("Enter new price: ");
                            p.price = sc.nextDouble();

                            System.out.print("Enter new qty: ");
                            p.qty = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Product updated!");
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter product id to delete: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    products.removeIf(p -> p.id == did);
                    System.out.println("Product deleted!");
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void employeeMenu() {

        System.out.println("\n--- Employee Operations ---");

        System.out.println("Employees with salary > 30000:");
        employees.stream()
                .filter(e -> e.salary > 30000)
                .forEach(System.out::println);

        System.out.println("\nEmployees grouped by department:");

        Map<String, List<EmployeeData>> grouped = new HashMap<>();

        for (EmployeeData e : employees) {
            grouped.computeIfAbsent(e.department, k -> new ArrayList<>()).add(e);
        }

        grouped.forEach((dept, list) -> {
            System.out.println(dept + ": " + list);
        });

        System.out.println("\nEmployees sorted by name:");

        employees.stream()
                .sorted(Comparator.comparing(e -> e.name))
                .forEach(System.out::println);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        employees.add(new EmployeeData(1, "Alice", 40000, "IT"));
        employees.add(new EmployeeData(2, "Bob", 25000, "HR"));
        employees.add(new EmployeeData(3, "Charlie", 35000, "Finance"));
        employees.add(new EmployeeData(4, "David", 28000, "IT"));
        employees.add(new EmployeeData(5, "Eve", 50000, "Finance"));
        employees.add(new EmployeeData(6, "Frank", 32000, "HR"));
        employees.add(new EmployeeData(7, "Grace", 45000, "IT"));
        employees.add(new EmployeeData(8, "Hank", 27000, "Finance"));
        employees.add(new EmployeeData(9, "Ivy", 31000, "HR"));
        employees.add(new EmployeeData(10, "Jack", 60000, "IT"));

        if (!login(sc))
            return;

        while (true) {

            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Product Module");
            System.out.println("2. Employee Module");
            System.out.println("3. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    productMenu(sc);
                    break;

                case 2:
                    employeeMenu();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}