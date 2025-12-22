public class Main {

    public static void main(String[] args) {

        // Create Admin
        Admin admin = new Admin(1L, "Rohit Admin", "admin@oms.com");

        // Create Customer
        Customer customer = new Customer(2L, "Rohit Customer", "customer@oms.com");

        // Create Products
        Product laptop = new Product(
                101L,
                "Laptop",
                75000.00,
                ProductCategory.ELECTRONICS
        );

        Product book = new Product(
                102L,
                "Java Programming Book",
                499.99,
                ProductCategory.BOOKS
        );

        // Print details
        System.out.println("---- USERS ----");
        System.out.println(admin);
        System.out.println(customer);

        System.out.println("\n---- PRODUCTS ----");
        System.out.println(laptop);
        System.out.println(book);

        // Update product price (encapsulation example)
        book.setPrice(450.00);

        System.out.println("\n---- UPDATED PRODUCT ----");
        System.out.println(book);
    }
}
