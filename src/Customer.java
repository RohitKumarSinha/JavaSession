public class Customer extends User {

    public Customer(Long id, String name, String email) {
        super(id, name, email, UserRole.CUSTOMER);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}
