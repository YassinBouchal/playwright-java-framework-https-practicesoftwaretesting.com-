package api.models;

import java.util.HashMap;
import java.util.Map;

public record Customer(String firstName,
                       String lastName,
                       String dateOfBirth,
                       CustomerAddress address,
                       String phone,
                       String email,
                       String password) {

    // Empty field = empty string, never null
    public HashMap<Object, Object> toApiPayload() {
        return new HashMap<>(Map.of(
                "first_name", firstName,
                "last_name", lastName,
                "dob", dateOfBirth,
                "address", address.toApiPayload(),
                "phone", phone,
                "email", email,
                "password", password
        ));
    }

    // Copy of customer with specific password
    public Customer withPassword(String newPassword) {
        return new Customer(
                firstName,
                lastName,
                dateOfBirth,
                address,
                phone,
                email,
                newPassword);
    }

    public Customer withEmptyField(String field) {
        return switch (field) {
            case "first-name" -> new Customer("", lastName, dateOfBirth, address, phone, email, password);
            case "last-name" -> new Customer(firstName, "", dateOfBirth, address, phone, email, password);
            case "dob" -> new Customer(firstName, lastName, "", address, phone, email, password);
            case "phone" -> new Customer(firstName, lastName, dateOfBirth, address, "", email, password);
            case "email" -> new Customer(firstName, lastName, dateOfBirth, address, phone, "", password);
            case "password" -> new Customer(firstName, lastName, dateOfBirth, address, phone, email, "");
            default -> new Customer(firstName, lastName, dateOfBirth, address.withEmptyField(field), phone, email, password);
        };
    }
}


