package model;

import java.util.Objects;
import java.util.regex.Pattern;

// Represents a person who can book rooms. The email is checked with a
// regular expression in the constructor so we never store a customer
// with a clearly invalid email address.
public class Customer {

    private final String firstName;
    private final String lastName;
    private final String email;

    // Accepts addresses like name@domain.com, user@example.net and so on.
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public Customer(String firstName, String lastName, String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException(
                    "The email is not valid. Please use the format name@domain.com");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "First Name: " + firstName
                + " | Last Name: " + lastName
                + " | Email: " + email;
    }

    // Customers are unique by their email address.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Customer other = (Customer) obj;
        return Objects.equals(email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}
