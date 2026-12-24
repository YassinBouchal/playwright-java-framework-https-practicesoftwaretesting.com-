package api.models;

import java.util.HashMap;
import java.util.Map;

public record CustomerAddress(String street,
                              String houseNumber,
                              String city,
                              String state,
                              String country,
                              String postalCode) {

    public Map<String, String> toApiPayload() {
        return new HashMap<>(Map.of(
                "street", street,
                "house_number", houseNumber,
                "city", city,
                "state", state,
                "country", country,
                "postal_code", postalCode
        ));
    }

    public CustomerAddress withEmptyField(String field) {
        return switch (field) {
            case "street" -> new CustomerAddress("", houseNumber, city, state, country, postalCode);
            case "house_number" -> new CustomerAddress(street, "", city, state, country, postalCode);
            case "city" -> new CustomerAddress(street, houseNumber, "", state, country, postalCode);
            case "state" -> new CustomerAddress(street, houseNumber, city, "", country, postalCode);
            case "country" -> new CustomerAddress(street, houseNumber, city, state, null, postalCode);
            case "postal_code" -> new CustomerAddress(street, houseNumber, city, state, country, "");
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        };
    }
}




