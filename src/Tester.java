import model.Customer;

// Small driver program used during development to test the Customer email
// validation, as described in the "Test Your Code" step. The first
// customer uses a valid email and prints fine. The second uses an invalid
// email and is expected to throw an IllegalArgumentException.
public class Tester {

    public static void main(String[] args) {
        Customer customer = new Customer("first", "second", "j@domain.com");
        System.out.println(customer);

        // This line should throw an IllegalArgumentException because "email"
        // does not match the regular expression for an email address.
        Customer invalidCustomer = new Customer("first", "second", "email");
        System.out.println(invalidCustomer);
    }
}
