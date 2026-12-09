import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TestesExercicios {

    @Test
    public void exercicio01_TesteParOuImpar() {

        String url = "http://localhost:8080/exercicios/parOuImpar";
        String msgResponseBody = "O numero 2 é par";

        RestAssured.given()
                .queryParam("numero", 2 )
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(msgResponseBody));

    }
    @Test
    public void exercicio02_CalculaSalario() {

        String pathParamSalario = "5000";
        String url = "http://localhost:8080/exercicios/calculaSalario/" + pathParamSalario;

        RestAssured.given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Salario liquido = 3794.3599999999997"));
    }

    @Test
    public void exercicio03_TesteCPF() {

        String cpf = "70478753284";
        String url = "http://localhost:8080/exercicios/validarCpf";

        RestAssured.given()
                .queryParam("cpf", cpf)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.equalTo("CPF Valido"));
    }
}
