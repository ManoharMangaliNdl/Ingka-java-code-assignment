package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.location.LocationGateway;
import com.fulfilment.application.monolith.warehouses.adapters.database.DbWarehouse;
import com.fulfilment.application.monolith.warehouses.adapters.database.WarehouseRepository;
import com.fulfilment.application.monolith.warehouses.domain.models.Location;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response.Status;

import java.util.List;

@ApplicationScoped
public class Utility {
    @Inject
    WarehouseStore warehouseStore;
    @Inject
    LocationGateway locationGateway;
    @Inject
    WarehouseRepository warehouseRepository;

    public boolean isBusinessUnitCodeAlreadyExists(String businessUnitCode) {
        if (businessUnitCode != null) {
            Warehouse entity = warehouseStore.findByBusinessUnitCode(businessUnitCode);
            if (entity != null) {
                throw new WarehouseException("Warehouse with business unit code of " +
                        businessUnitCode + " already exist.", Status.CONFLICT);
            }
        }
        return false;
    }

    public List<DbWarehouse> warehousesByLocation(String location) {
        List<DbWarehouse> list = warehouseRepository.findByLocation(location);
        if (list != null && !list.isEmpty()) {
            return list.stream().filter(w -> w.archivedAt == null).toList();
        }
        return null;
    }

    public boolean isCapableForCreate(Warehouse warehouse) {
        List<DbWarehouse> list = warehousesByLocation(warehouse.location);
        if (list != null && !list.isEmpty()) {
            return isCapable(warehouse, list);
        }
        return isCapableWithoutStores(warehouse);
    }

    public boolean isCapableForReplace(Warehouse warehouse) {
        List<DbWarehouse> list = warehousesByLocation(warehouse.location);
        if (list != null && !list.isEmpty()) {
            list = list.stream().filter(w -> !w.id.equals(warehouse.id)).toList();
        }
        if (list != null && !list.isEmpty()) {
            return isCapable(warehouse, list);
        }
        return isCapableWithoutStores(warehouse);
    }

    public boolean isCapable(Warehouse warehouse, List<DbWarehouse> list) {
        if (list != null && !list.isEmpty()) {
            Location location = getLocation(warehouse.location);
            if (list.size() < location.maxNumberOfWarehouses) {
                long capacity = list.stream().mapToLong(w -> w.capacity).sum();
                if ((capacity + warehouse.capacity) < location.maxCapacity) {
                    return true;
                } else {
                    throw new WarehouseException("location " + location.identification +
                            " max capacity is " + location.maxCapacity +
                            ". Adding this warehouse will exceed the capacity of location", Status.CONFLICT);
                }
            } else {
                throw new WarehouseException("location " + location.identification +
                        " max warehouse allowed is " + location.maxNumberOfWarehouses +
                        ". Adding this warehouse will exceed maximum warehouse for this location", Status.CONFLICT);
            }
        }
        return false;
    }

    public boolean isCapableWithoutStores(Warehouse warehouse) {
        Location location = getLocation(warehouse.location);
        if (warehouse.capacity < location.maxCapacity) {
            return true;
        } else {
            throw new WarehouseException("location " + location.identification +
                    " max capacity is " + location.maxCapacity +
                    ". Adding this warehouse will exceed the capacity of location", Status.CONFLICT);
        }
    }

    public boolean isValidBusinessUnit(Warehouse warehouse) {
        return (warehouse != null && !isBusinessUnitCodeAlreadyExists(warehouse.businessUnitCode));
    }

    public Location getLocation(String location) {
        return locationGateway.resolveByIdentifier(location);
    }

    public List<DbWarehouse> warehousesListForCreate(Warehouse warehouse) {
        return warehouseRepository.findByLocation(warehouse.location);
    }

    public boolean stockMatch(Integer existingStock, Integer newStock) {
        return existingStock.equals(newStock);
    }
}
