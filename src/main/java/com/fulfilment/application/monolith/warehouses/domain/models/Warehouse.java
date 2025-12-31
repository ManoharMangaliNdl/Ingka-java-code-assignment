package com.fulfilment.application.monolith.warehouses.domain.models;

import java.time.ZonedDateTime;

public class Warehouse {

    // unique identifier
    public Long id;
    public String businessUnitCode;

    public String location;

    public Integer capacity;

    public Integer stock;

    public ZonedDateTime creationAt;

    public ZonedDateTime archivedAt;

    public Warehouse() {

    }

    public Warehouse(String businessUnitCode, String location, Integer capacity, Integer stock) {
        this.businessUnitCode = businessUnitCode;
        this.location = location;
        this.capacity = capacity;
        this.stock = stock;
    }

    public Warehouse(Long id, String businessUnitCode, String location, Integer capacity, Integer stock) {
        this.id = id;
        this.businessUnitCode = businessUnitCode;
        this.location = location;
        this.capacity = capacity;
        this.stock = stock;
    }

    public Warehouse(String businessUnitCode) {
        this.businessUnitCode = businessUnitCode;
    }
}
