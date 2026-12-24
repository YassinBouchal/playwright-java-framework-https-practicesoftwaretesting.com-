package api.clients;

import api.models.Customer;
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

    public Customer generateCustomer() {
        CustomerAddress customerAddress = new CustomerAddress(
                STREET,
                faker.address().buildingNumber(),
                CITY,
                STATE,
                COUNTRY_CODE,
                POSTAL_CODE
        );

        // Use 'uuuu' instead of 'yyyy' for strict date parsing with java.time.
        String dateOfBirth = faker.timeAndDate().birthday(18, 65, "uuuu-MM-dd");
        String password = faker.credentials()
                .password(12, 16, true, true, true) + "a"; // + 'a' added for lowercase

        // Belgian phone (ex: 0475123456)
        String phone = faker.numerify("04########");
        return new Customer(
                faker.name().firstName(),
                faker.name().lastName(),
                dateOfBirth,
                customerAddress,
                phone,
                faker.internet().emailAddress(),
                password
        );
    }

    public void registerClient(UserContext userContext) {
        Customer newCustomer = generateCustomer();

        try (Playwright playwright = Playwright.create()) {
            HashMap<Object, Object> registerPayload = newCustomer.toApiPayload();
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
            userContext.set("address", newCustomer.address());
            userContext.set("customer", newCustomer);
        }
    }
}
