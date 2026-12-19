package api_futebol;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.junit.Assert;
import org.junit.Test;

public class TesteApi_Futebol {

    @Test
    public void exercicioApi_Futebol() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos/";

        RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer test_02a1d2881fce1ec7ced8e7ae13a1ad")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Campeonato Brasileiro 2025"));
    }

    @Test
    public void exemploExtraçãodeInformaçãoJasonPath() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";

        String primeiroColocado = RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer test_968dafadad4bd3b991ab1d58ae35c2")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .path("[0].time.nome_popular");

        System.out.println("O primeiro colocado é:" + primeiroColocado);
    }

    @Test
    public void exemploExtraçãodeInformaçãoUtilizandoResponseJasonPath() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";

        Response response = RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer test_968dafadad4bd3b991ab1d58ae35c2")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .response();

        String primeiroColocado, segundoColocado, terceiroColocado, quartoColocado;

        primeiroColocado = response.path("[0].time.nome_popular");
        segundoColocado = response.path("[1].time.nome_popular");
        terceiroColocado = response.path("[2].time.nome_popular");
        quartoColocado = response.path("[3].time.nome_popular");


        System.out.println("O primeiro colocado é:" + primeiroColocado);
        System.out.println("O segundo colocado é:" + segundoColocado);
        System.out.println("O terceiro colocado é:" + terceiroColocado);
        System.out.println("O quarto pa colocado é:" + quartoColocado);
    }

    @Test
    public void exercicioTabelaCampeonato01e02() {

        Response response;
        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";

        response = RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer test_968dafadad4bd3b991ab1d58ae35c2")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .response();

        for (int i = 0; i < 20; i++) {
            System.out.println((i + 1) + "° - " + response.path("[" + i + "].time.nome_popular"));
        }
        int primeiroColocado = response.path("[0].pontos");
        int ultimoColocado = response.path("[19].pontos");

 //       Assert.assertTrue("Primeiro colocado tem mais pontos que o ultimo", primeiroColocado > ultimoColocado);

    }

}
