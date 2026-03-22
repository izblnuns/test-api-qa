package qatest.api.exemplo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import qatest.api.ApiTestBase;

class DogApiGetTest extends ApiTestBase {

    @Test
    @DisplayName("GET /breeds/list/all retorna 200 e status success")
    void listAllBreeds_returns200_andSucess() {
        given()
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"));
    }

    @Test
    @DisplayName("GET /breed/{breed}/images retorna 200 e status success")
    void imageByBreed_returns200_andSuccess() {

        String baseUrl = "/breed";
        String endpoint = "/images";
        String breed = "shiba";
        
        String url = baseUrl + "/" + breed + endpoint;

        given()
        .when()
            .get(url)
        .then()
            .statusCode(200)
            .body("status", equalTo("success"));
    }

    @Test
    @DisplayName("GET /breeds/image/random retorna 200 e status success")
    void randomBreedImage_returns200_andSuccess() {
        given()
                .when()
                .get("/breeds/image/random")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"));
    }
}
