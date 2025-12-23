import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order("O1", "Rohit", 1200.0, new CardPayment("1234567812345678")),
                new Order("O2", "Rohit", 3500.0, new UPIPayment("rohit@upi")),
                new Order("O3", "Amit", 800.0, new CashPayment())
        );

        OrderService orderService = new OrderService();

        // 1. Filter orders by customer
        List<Order> rohitOrders = orderService.getOrdersByCustomer(orders, "Rohit");
        System.out.println("Orders for Rohit: " + rohitOrders.size());

        // 2. Find highest-value order
        Optional<Order> highestOrder = orderService.getHighestValueOrder(orders);

        // 3. Process payment using Optional + Polymorphism
        orderService.processOrderPayment(highestOrder);
    }
}
