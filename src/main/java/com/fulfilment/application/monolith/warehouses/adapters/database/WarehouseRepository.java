package com.fulfilment.application.monolith.warehouses.adapters.database;

import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.fulfilment.application.monolith.warehouses.adapters.restapi.WarehouseMapper.toDTO;
import static com.fulfilment.application.monolith.warehouses.adapters.restapi.WarehouseMapper.toEntity;

@ApplicationScoped
public class WarehouseRepository implements WarehouseStore, PanacheRepository<DbWarehouse> {

    @Override
    @Transactional
    public void create(Warehouse warehouse) {
        DbWarehouse entity = toEntity(warehouse);
        if (entity != null) {
            persist(entity);
        }
    }

    @Transactional
    @Override
    public void update(Warehouse warehouse) {
        DbWarehouse entity = findById(warehouse.id);
        if (entity != null) {
            entity.businessUnitCode = warehouse.businessUnitCode;
            entity.location = warehouse.location;
            entity.capacity = warehouse.capacity;
            entity.stock = warehouse.stock;
            entity.createdAt = warehouse.creationAt != null ? warehouse.creationAt.toLocalDateTime() : LocalDateTime.now();
            entity.archivedAt = warehouse.archivedAt != null ? warehouse.archivedAt.toLocalDateTime() : null;
        }
    }

    @Transactional
    @Override
    public void remove(Warehouse warehouse) {
        Optional<DbWarehouse> entity = find("businessUnitCode", warehouse.businessUnitCode).stream().findFirst();
        if (entity.isPresent()) {
            deleteById(entity.get().id);
        } else {
            throw new WarehouseException("Warehouse with business unit id : " + warehouse.businessUnitCode +
                    " does not exists in system", Response.Status.NOT_FOUND);
        }
    }

    @Override
    public Warehouse findByBusinessUnitCode(String buCode) {
        Optional<DbWarehouse> entity = find("businessUnitCode", buCode).stream().findFirst();
        if (entity.isPresent()) {
            return toDTO(entity.get());
        }
        return null;
    }

    public List<DbWarehouse> findByLocation(String location) {
        return find("location", location).stream().toList();
    }
}
