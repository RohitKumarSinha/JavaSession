import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderService {

    // Filter orders by customer (using Streams)
    public List<Order> getOrdersByCustomer(List<Order> orders, String customerName) {
        return orders.stream()
                .filter(order -> order.getCustomerName().equalsIgnoreCase(customerName))
                .collect(Collectors.toList());
    }

    // Find highest-value order (using Streams + Optional)
    public Optional<Order> getHighestValueOrder(List<Order> orders) {
        return orders.stream()
                .max(Comparator.comparingDouble(Order::getAmount));
    }

    // Process payment polymorphically
    public void processOrderPayment(Optional<Order> orderOptional) {
        orderOptional.ifPresent(order ->
                order.getPaymentMethod().pay(order.getAmount())
        );
    }
}
