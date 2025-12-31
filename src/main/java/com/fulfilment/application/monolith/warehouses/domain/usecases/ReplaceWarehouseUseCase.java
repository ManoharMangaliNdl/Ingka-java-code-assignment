package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.warehouses.adapters.database.DbWarehouse;
import com.fulfilment.application.monolith.warehouses.adapters.database.WarehouseRepository;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.ReplaceWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class ReplaceWarehouseUseCase implements ReplaceWarehouseOperation {

    @Inject
    WarehouseStore warehouseStore;
    @Inject
    WarehouseRepository warehouseRepository;
    @Inject
    Utility utility;

    @Override
    public void replace(Warehouse newWarehouse) {
        if (newWarehouse != null && newWarehouse.id != null) {
            DbWarehouse existing = warehouseRepository.findById(newWarehouse.id);
            if (existing != null) {
                if (utility.stockMatch(existing.stock, newWarehouse.stock) &&
                        (utility.getLocation(newWarehouse.location) != null) &&
                        utility.isCapableForReplace(newWarehouse)) {
                    warehouseStore.update(newWarehouse);
                }
            } else {
                throw new WarehouseException("Warehouse with id " + newWarehouse.id + " not exists", Response.Status.NOT_FOUND);
            }
        } else {
            throw new WarehouseException("Invalid Warehouse id", Response.Status.NOT_FOUND);
        }
    }
}
