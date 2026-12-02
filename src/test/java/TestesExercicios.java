import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TestesExercicios {

    @Test
    public void exercicio06_ValidaçãoCPF() {

        String url = "http://localhost:8080/exercicios/validarCpf";
        String cpf = "56339187200";

        RestAssured.given()
                .log().all()
                .queryParam("cpf", cpf)
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.equalTo("CPF Valido"));
    }

}
