package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.adapters.database.WarehouseRepository;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

@QuarkusTest
public class ArchiveWarehouseUseCaseTest {
    final String path = "warehouse";
    @Inject
    ArchiveWarehouseUseCase archiveWarehouseUseCase;
    @Inject
    CreateWarehouseUseCase createWarehouseUseCase;
    @Inject
    WarehouseRepository warehouseRepository;

    @Test
    public void testCreateWarehouse_ShouldCreate() {

        // given
        String buCode = "MWH.029";
        Warehouse data = new Warehouse(buCode, "AMSTERDAM-001",
                40, 30);

        // when
        createWarehouseUseCase.create(data);
        Warehouse warehouse = warehouseRepository.findByBusinessUnitCode(buCode);

        // then
        // List all, should contain newly added warehouse:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(containsString(buCode));

        //Archive and later it should not appear in the list
        Warehouse data1 = new Warehouse(warehouse.id, buCode, "AMSTERDAM-001",
                40, 30);
        // then
        archiveWarehouseUseCase.archive(data1);
        // List all, should contain newly added warehouse:
        given()
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .body(not(containsString(buCode)));
    }
}
