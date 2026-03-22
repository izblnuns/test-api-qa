package qatest.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public abstract class ApiTestBase {

    private static final String DEFAULT_BASE = "https://dog.ceo/api";

    @BeforeAll
    protected static void configureBaseUri() {
        String fromEnv = System.getenv("BASE_URL");
        String fromProp = System.getProperty("baseUrl");
        String base = null;
        if (fromEnv != null && !fromEnv.isBlank()) {
            base = fromEnv.trim();
        } else if (fromProp != null && !fromProp.isBlank()) {
            base = fromProp.trim();
        }
        RestAssured.baseURI = base != null ? base : DEFAULT_BASE;
        RestAssured.replaceFiltersWith(new AllureRestAssured());
    }
}
