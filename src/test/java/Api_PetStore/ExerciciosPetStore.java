package Api_PetStore;

import io.restassured.RestAssured;
import org.junit.Test;

public class ExerciciosPetStore {

    @Test
    public void exercicio01AdicionarNovoUsuario() {

        String bodyUser = "[{\n" +
                "    \"id\": 123,\n" +
                "    \"username\": \"QA Academy\",\n" +
                "    \"firstName\": \"QA\",\n" +
                "    \"lastName\": \"Academy\",\n" +
                "    \"email\": \"contato@qaacademy.com.br\",\n" +
                "    \"password\": \"12345\",\n" +
                "    \"phone\": \"92992800321\",\n" +
                "    \"userStatus\": 1\n" +
                "  }]";


        String url = "https://petstore.swagger.io/v2/user/createWithList";

        RestAssured.given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(bodyUser)
                .when()
                .post(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200);

    }

    @Test
    public void exercicio02AtualizarUsuario() {

        String bodyUser = "{\n" +
                "  \"id\": 10,\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"Cachorros\"\n" +
                "  },\n" +
                "  \"name\": \"Rex\",\n" +
                "  \"photoUrls\": [\n" +
                "    \"https://sl.bing.net/\"\n" +
                "  ],\n" +
                "  \"tags\": [\n" +
                "    {\n" +
                "      \"id\": 1,\n" +
                "      \"name\": \"vacinado\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";


        String url = "https://petstore.swagger.io/v2/pet";

        RestAssured.given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(bodyUser)
                .when()
                .put(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200);

    }

}
