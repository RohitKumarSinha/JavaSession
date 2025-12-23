public class CardPayment implements Payment {

    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Card ending with "
                + cardNumber.substring(cardNumber.length() - 4));
    }
}
