public class Customer {
    private final String customerId, name, phoneNumber, email;
    public Customer(String customerId, String name, String phoneNumber, String email) {
        this.customerId = text(customerId, "Customer ID"); this.name = text(name, "Name");
        this.phoneNumber = text(phoneNumber, "Phone number"); this.email = text(email, "Email");
        if (!phoneNumber.matches("\\+?[0-9]{7,15}")) throw new IllegalArgumentException("Phone number must contain 7 to 15 digits.");
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new IllegalArgumentException("Please enter a valid email address.");
    }
    private static String text(String value, String field) { if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(field + " cannot be empty."); return value.trim(); }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}