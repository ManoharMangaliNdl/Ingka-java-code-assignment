package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

@QuarkusTest
public class ReplaceWarehouseUseCaseTest {
    final String path = "warehouse";
    @Inject
    ReplaceWarehouseUseCase replaceWarehouseUseCase;

    @Test
    public void testCreateWarehouse_ShouldCreate() {

        // given
        Warehouse data = new Warehouse(3L, "MWH.030", "ZWOLLE-002",
                21, 27);

        // then
        replaceWarehouseUseCase.replace(data);
        // List all, should contain newly added warehouse:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(containsString("21"));
    }
}
