package com.fulfilment.application.monolith.warehouses.domain.ports;

import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.core.Response;

import java.util.List;

public interface WarehouseResource {
    public List<Warehouse> listAllWarehousesUnits();

    public Response createANewWarehouseUnit(@NotNull Warehouse data);

    public Response updateWarehouseUnit(@NotNull Warehouse data);

    public Warehouse getAWarehouseUnitByID(Long id);

    public void archiveAWarehouseUnitByID(Long id);
}
