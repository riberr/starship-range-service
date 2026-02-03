package com.defa;

import com.defa.client.SwapiClient;
import com.defa.model.SwapiStarship;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

@QuarkusTest
class StarshipResourceTest {

    @InjectMock
    @RestClient
    SwapiClient swapiClient;

    @Test
    void shouldReturnMediumRangeForValidShip() {
        SwapiStarship falcon = new SwapiStarship("Millennium Falcon", "34.37", "0.5", "75");

        when(swapiClient.getStarship(10)).thenReturn(falcon);

        given()
                .when().get("/starships/range/10")
                .then()
                .statusCode(200)
                .body("ship", is("Millennium Falcon"))
                .body("range", is("327"));
    }

    @Test
    void shouldReturnUnknownWhenDataIsUnknown() {
        SwapiStarship deathStar = new SwapiStarship("Death Star", "unknown", "0.5", "10");

        when(swapiClient.getStarship(9)).thenReturn(deathStar);

        given()
                .when().get("/starships/range/9")
                .then()
                .statusCode(200)
                .body("ship", is("Death Star"))
                .body("range", is("unknown"));
    }
}