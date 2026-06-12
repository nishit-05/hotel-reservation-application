package service;

import model.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

// Keeps track of every customer account. There is only ever one
// CustomerService in the whole application (singleton) so all parts of
// the program share the same list of customers.
public class CustomerService {

    private static CustomerService instance = null;

    // Email is the key so we never end up with two accounts on the same email.
    private final Map<String, Customer> customers = new HashMap<>();

    private CustomerService() {
    }

    public static CustomerService getInstance() {
        if (instance == null) {
            instance = new CustomerService();
        }
        return instance;
    }

    public void addCustomer(String email, String firstName, String lastName) {
        if (customers.containsKey(email)) {
            throw new IllegalArgumentException("A customer with this email already exists.");
        }
        // The Customer constructor validates the email format for us.
        customers.put(email, new Customer(firstName, lastName, email));
    }

    public Customer getCustomer(String customerEmail) {
        return customers.get(customerEmail);
    }

    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }
}
