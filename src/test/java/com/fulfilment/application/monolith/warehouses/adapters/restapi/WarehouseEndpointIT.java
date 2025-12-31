package com.fulfilment.application.monolith.warehouses.adapters.restapi;

import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

@QuarkusTest
public class WarehouseEndpointIT {
    final String path = "warehouse";

    @Test
    public void testSimpleListWarehouses() {

        // List all, should have all 3 products the database has initially:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(
                        containsString("MWH.001"),
                        containsString("MWH.012"),
                        containsString("MWH.023"),
                        containsString("ZWOLLE-001"),
                        containsString("AMSTERDAM-001"),
                        containsString("TILBURG-001"));

        // Archive the ZWOLLE-001:
        given().when().delete(path + "/MWH.001").then().statusCode(204);

        // List all, ZWOLLE-001 should be missing now:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(
                        not(containsString("ZWOLLE-001")),
                        containsString("AMSTERDAM-001"),
                        containsString("TILBURG-001"));
    }

    @Test
    public void testCreateWarehouses_shouldWork() {
        Warehouse data = new Warehouse("MWH.025", "TILBURG-002", 45, 30);
        //Create new warehouse
        given().contentType("application/json").body(data).when().post(path).then().statusCode(201);

        // List all, should have all 3 products the database has initially:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(containsString("TILBURG-002"));
    }
}
