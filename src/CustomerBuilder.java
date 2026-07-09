public class CustomerBuilder {

    private String name;
    private String phoneNumber;

    public CustomerBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CustomerBuilder setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public Customer build() {
        return new Customer(name, phoneNumber);
    }
}