import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TestePrimeiraApi {

    @Test
    public void exercicio01_testeComSucessoPrimeiraApi(){

        String url = "http://localhost:8080/api/primeiraApi";
        RestAssured.given()
                .log()
                .all()
                .when()
                .get(url)
                .then()
                .log()
                .all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.contains("Retorno da api com sucesso!!!"));
    }
    @Test
    public void exercicio02_TesteQueryParamPrimeiraApi() {

        String url = "http://localhost:8080/api/primeiraApiV1";
        String textoQueryParam = "QA Academy";
        RestAssured.given()
                .queryParam("palavra", textoQueryParam)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textoQueryParam));
    }
    @Test
    public void exercicio03_TestePathParamPrimeiraApi() {

        String textPathParam = "QA Academy";
        String url = "http://localhost:8080/api/primeiraApiV2/"+ textPathParam;
        RestAssured.given()
                .queryParam("palavra", textPathParam)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textPathParam));
    }
}