public class Admin extends User {

    public Admin(Long id, String name, String email) {
        super(id, name, email, UserRole.ADMIN);
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}
