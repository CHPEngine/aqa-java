package com.qa.api.tests;

import com.qa.api.config.ApiTestBase;
import com.qa.api.endpoints.PetEndpoints;
import com.qa.api.model.PetStatus;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Feature("PetStore API")
public class PetApiTest extends ApiTestBase {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("POST — создание питомца")
    @Description("Создаём питомца и проверяем корректность ответа")
    void createPetAndVerifyResponse() {
        String uniqueName = "TestPet_" + System.currentTimeMillis();
        var petBody = buildPetPayload(uniqueName, PetStatus.AVAILABLE);

        given()
                .spec(requestSpec)
                .body(petBody)
            .when()
                .post(PetEndpoints.createPet())
            .then()
                .statusCode(200)
                .contentType(equalTo("application/json"))
                .body("id", notNullValue())
                .body("name", equalTo(uniqueName))
                .body("status", equalTo("available"))
                .time(lessThan(5000L));

        System.out.println("[API] POST /pet создан: name=" + uniqueName);
    }

    private Long tempPetId;

    @BeforeEach
    void setUpTempPetForGetTest() {
        var petBody = buildPetPayload("TempPet_GET_" + System.currentTimeMillis(), PetStatus.AVAILABLE);

        tempPetId = given()
                .spec(requestSpec)
                .body(petBody)
            .when()
                .post(PetEndpoints.createPet())
            .then()
                .statusCode(200)
                .extract().jsonPath().getLong("id");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("GET — получение информации о питомце")
    @Description("Получаем питомца и проверяем валидность ответа")
    void getPetById_shouldReturnValidResponse() {
        Assertions.assertNotNull(tempPetId, "Temp pet must exist before GET test");

        given()
                .spec(requestSpec)
            .when()
                .get(PetEndpoints.getPetById(tempPetId))
            .then()
                .statusCode(200)
                .contentType(equalTo("application/json"))
                .body("id", notNullValue())
                .body("name", notNullValue())
                .body("status", notNullValue())
                .body("photoUrls", instanceOf(java.util.List.class))
                .time(lessThan(5000L));

        System.out.println("[API] GET /pet/" + tempPetId + " вернул валидный ответ");
    }

    private java.util.Map<String, Object> buildPetPayload(String name, PetStatus status) {
        return java.util.Map.of(
                "name", name,
                "status", status.value(),
                "photoUrls", java.util.List.of("https://example.com/photo.jpg"),
                "category", java.util.Map.of("id", 1, "name", "Dogs")
        );
    }
}
