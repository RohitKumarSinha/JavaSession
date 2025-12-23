public class Order {

    private final String orderId;
    private final String customerName;
    private final double amount;
    private final Payment paymentMethod;

    public Order(String orderId, String customerName, double amount, Payment paymentMethod) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public Payment getPaymentMethod() {
        return paymentMethod;
    }
}
