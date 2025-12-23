import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Repository<User, Integer> userRepo =
                new InMemoryRepository<>(User::getId);

        Repository<Product, Integer> productRepo =
                new InMemoryRepository<>(Product::getId);

        System.out.print("Enter number of users: ");
        int userCount = scanner.nextInt();

        for (int i = 0; i < userCount; i++) {
            System.out.print("Enter User ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter User Name: ");
            String name = scanner.nextLine();

            userRepo.save(new User(id, name));
        }

        System.out.print("\nEnter number of products: ");
        int productCount = scanner.nextInt();

        for (int i = 0; i < productCount; i++) {
            System.out.print("Enter Product ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Product Price: ");
            double price = scanner.nextDouble();

            productRepo.save(new Product(id, name, price));
        }

        System.out.println("\nAll Users:");
        userRepo.findAll().forEach(System.out::println);

        List<Product> products = productRepo.findAll();

        System.out.println("\nProducts Sorted by Name:");
        Collections.sort(products);
        products.forEach(System.out::println);

        System.out.println("\nProducts Sorted by Price:");
        products.sort(new ProductPriceComparator());
        products.forEach(System.out::println);

        scanner.close();
    }
}
