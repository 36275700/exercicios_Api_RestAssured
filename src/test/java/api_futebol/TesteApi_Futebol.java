package api_futebol;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TesteApi_Futebol {

    @Test
    public void exercicioApi_Futebol() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos/";

        RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer test_02a1d2881fce1ec7ced8e7ae13a1ad" )
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Campeonato Brasileiro 2025"));
    }
}
