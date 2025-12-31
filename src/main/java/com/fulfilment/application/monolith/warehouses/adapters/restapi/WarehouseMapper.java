package com.fulfilment.application.monolith.warehouses.adapters.restapi;

import com.fulfilment.application.monolith.warehouses.adapters.database.DbWarehouse;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;

import java.time.LocalDateTime;
import java.time.ZoneId;

public final class WarehouseMapper {
    
    public static Warehouse toDTO(DbWarehouse entity) {
        Warehouse dto = null;
        if (entity != null) {
            dto = new Warehouse();
            dto.id = entity.id;
            dto.businessUnitCode = entity.businessUnitCode;
            dto.location = entity.location;
            dto.capacity = entity.capacity;
            dto.stock = entity.stock;
            dto.creationAt = entity.createdAt != null ? entity.createdAt.atZone(ZoneId.systemDefault()) : null;
            dto.archivedAt = entity.archivedAt != null ? entity.archivedAt.atZone(ZoneId.systemDefault()) : null;
        }
        return dto;
    }

    public static DbWarehouse toEntity(Warehouse dto) {
        DbWarehouse entity = null;
        if (dto != null) {
            entity = new DbWarehouse();
            entity.id = dto.id;
            entity.businessUnitCode = dto.businessUnitCode;
            entity.location = dto.location;
            entity.capacity = dto.capacity;
            entity.stock = dto.stock;
            entity.createdAt = dto.creationAt != null ? dto.creationAt.toLocalDateTime() : LocalDateTime.now();
            entity.archivedAt = dto.archivedAt != null ? dto.archivedAt.toLocalDateTime() : null;
        }
        return entity;
    }
}
