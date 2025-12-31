package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.warehouses.adapters.database.DbWarehouse;
import com.fulfilment.application.monolith.warehouses.adapters.database.WarehouseRepository;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.ArchiveWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

import java.time.ZonedDateTime;

@ApplicationScoped
public class ArchiveWarehouseUseCase implements ArchiveWarehouseOperation {

    private final WarehouseStore warehouseStore;
    @Inject
    WarehouseRepository warehouseRepository;

    public ArchiveWarehouseUseCase(WarehouseStore warehouseStore) {
        this.warehouseStore = warehouseStore;
    }

    @Override
    public void archive(Warehouse warehouse) {
        if (warehouse != null && warehouse.id != null) {
            DbWarehouse existing = warehouseRepository.findById(warehouse.id);
            if (existing != null) {
                warehouse.archivedAt = ZonedDateTime.now();
                warehouseStore.update(warehouse);
            } else {
                throw new WarehouseException("Warehouse with id " + warehouse.id + " not exists", Response.Status.NOT_FOUND);
            }
        } else {
            throw new WarehouseException("Invalid Warehouse id", Response.Status.BAD_GATEWAY);
        }
    }
}
