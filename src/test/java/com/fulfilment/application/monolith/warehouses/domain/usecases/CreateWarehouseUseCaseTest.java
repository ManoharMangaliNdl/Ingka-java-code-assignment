package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.exception.LocationException;
import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@QuarkusTest
class CreateWarehouseUseCaseTest {
    final String path = "warehouse";
    @Inject
    CreateWarehouseUseCase createWarehouseUseCase;

    @Test
    void testCreateWarehouse_ShouldCreate() {

        // given
        Warehouse data = new Warehouse("MWH.026", "AMSTERDAM-001",
                40, 30);

        // when
        createWarehouseUseCase.create(data);

        // then
        // List all, should contain newly added warehouse:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(containsString("MWH.026"));
        // given
        Warehouse data1 = new Warehouse("MWH.027", "AMSTERDAM-001",
                30, 10);
        // when
        String errorExceedingCapacity = "Adding this warehouse will exceed the capacity of location";
        Exception ex = assertThrows(WarehouseException.class, () -> createWarehouseUseCase.create(data1));
        assertTrue(ex.getMessage().contains(errorExceedingCapacity));

        // when
        Warehouse data2 = new Warehouse("MWH.028", "TILBURG-001",
                30, 10);
        String errorMaximumWarehouse = "Adding this warehouse will exceed maximum warehouse for this location";
        Exception ex1 = assertThrows(WarehouseException.class, () -> createWarehouseUseCase.create(data2));
        assertTrue(ex1.getMessage().contains(errorMaximumWarehouse));


        // when
        Warehouse data3 = new Warehouse("MWH.028", "TILBURG-005",
                30, 10);
        String locationNotExists = "does not exist";
        Exception ex2 = assertThrows(LocationException.class, () -> createWarehouseUseCase.create(data3));
        assertTrue(ex2.getMessage().contains(locationNotExists));

        Warehouse data4 = new Warehouse("MWH.026", "AMSTERDAM-001",
                30, 10);
        String sameBusinessCode = "Warehouse with business unit code";
        Exception ex3 = assertThrows(WarehouseException.class, () -> createWarehouseUseCase.create(data4));
        assertTrue(ex3.getMessage().contains(sameBusinessCode));
    }
}
