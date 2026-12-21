package api.clients;

import api.models.CustomerAddress;
import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import context.UserContext;
import net.datafaker.Faker;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Contient les méthodes métiers (ex: createUser(CreateUserRequest payload), getUserById(int id)).
 */

public class UserApiClient {
    private final Faker faker = new Faker();
    private final String STREET = "Remylaan";
    private final String CITY = "Herve";
    private final String STATE = "Luxemburg";
    private final String COUNTRY_CODE = "BE";
    private final String POSTAL_CODE = "1000";

    public UserApiClient() {

    }

    public HashMap<Object, Object> payload(CustomerAddress customerAddress) {

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String emailAddress = faker.internet().emailAddress();
        String password = faker.credentials()
                .password(12, 16, true, true, true) + "a";

        HashMap<String, String> addressDetails = new HashMap<>(Map.of(
                "street", customerAddress.street(),
                "house_number", customerAddress.houseNumber(),
                "city", customerAddress.city(),
                "state", customerAddress.state(),
                "country", customerAddress.country(),
                "postal_code", customerAddress.postalCode()
        ));

        HashMap<Object, Object> payload = new HashMap<>();
        payload.put("first_name", firstName);
        payload.put("last_name", lastName);
        payload.put("email", emailAddress);
        payload.put("password", password);
        payload.put("address", addressDetails);

        System.out.println("Email: " + payload.get("email"));
        System.out.println("Password: " + payload.get("password"));
        System.out.println("Address: " + payload.get("address"));

        return payload;
    }

    public void registerClient(UserContext userContext) {
        CustomerAddress customerAddress = new CustomerAddress(
                STREET,
                faker.address().buildingNumber(),
                CITY,
                STATE,
                COUNTRY_CODE,
                POSTAL_CODE
        );

        try (Playwright playwright = Playwright.create()) {
            HashMap<Object, Object> registerPayload = payload(customerAddress);
            APIRequestContext apiRequestContext = playwright.request().newContext();
            APIResponse registerResponse = apiRequestContext.post(
                    "https://api.practicesoftwaretesting.com/users/register",
                    RequestOptions.create().setData(registerPayload)
            );

            Assert.assertTrue(registerResponse.ok(),
                    "Response code " + registerResponse.status() + " is not a success code. Content: " + registerResponse.text());
            String id = JsonPath.read(registerResponse.text(), "$.id");

            // Store email, password and id to UserContext
            userContext.set("email", registerPayload.get("email"));
            userContext.set("password", registerPayload.get("password"));
            userContext.set("id", id);
            // Store address to UserContext
            userContext.set("address", customerAddress);
        }
    }
}
