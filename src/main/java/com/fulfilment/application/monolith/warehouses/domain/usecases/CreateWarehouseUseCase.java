package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.CreateWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CreateWarehouseUseCase implements CreateWarehouseOperation {

    @Inject
    WarehouseStore warehouseStore;
    @Inject
    Utility utility;

    @Override
    public void create(Warehouse warehouse) {
        if (utility.isValidBusinessUnit(warehouse) &&
                (utility.getLocation(warehouse.location) != null) &&
                utility.isCapableForCreate(warehouse)) {
            warehouseStore.create(warehouse);
        }
    }

}
