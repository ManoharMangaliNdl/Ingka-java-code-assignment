package com.fulfilment.application.monolith.warehouses.adapters.restapi;

import com.fulfilment.application.monolith.exception.WarehouseException;
import com.fulfilment.application.monolith.warehouses.adapters.database.DbWarehouse;
import com.fulfilment.application.monolith.warehouses.adapters.database.WarehouseRepository;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseResource;
import com.fulfilment.application.monolith.warehouses.domain.usecases.ArchiveWarehouseUseCase;
import com.fulfilment.application.monolith.warehouses.domain.usecases.CreateWarehouseUseCase;
import com.fulfilment.application.monolith.warehouses.domain.usecases.ReplaceWarehouseUseCase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.List;

import static com.fulfilment.application.monolith.warehouses.adapters.restapi.WarehouseMapper.toDTO;

@Path("warehouse")
@ApplicationScoped
@Produces("application/json")
@Consumes("application/json")
public class WarehouseResourceImpl implements WarehouseResource {

    @Inject
    WarehouseRepository repository;
    @Inject
    CreateWarehouseUseCase createWarehouseUseCase;

    @Inject
    ReplaceWarehouseUseCase replaceWarehouseUseCase;
    @Inject
    ArchiveWarehouseUseCase archiveWarehouseUseCase;

    @GET
    @Override
    public List<Warehouse> listAllWarehousesUnits() {
        List<DbWarehouse> entities = repository.listAll(Sort.by("id"));
        return entities.stream().filter(w -> w.archivedAt == null)
                .map(WarehouseMapper::toDTO).toList();
    }

    @POST
    @Transactional
    @Override
    public Response createANewWarehouseUnit(@NotNull Warehouse data) {
        createWarehouseUseCase.create(data);
        return Response.ok(data).status(201).build();
    }

    @POST
    @Transactional
    @Override
    @Path("/update")
    public Response updateWarehouseUnit(@NotNull Warehouse data) {
        replaceWarehouseUseCase.replace(data);
        return Response.ok(data).status(200).build();
    }

    @GET
    @Path("{id}")
    @Transactional
    @Override
    public Warehouse getAWarehouseUnitByID(Long id) {
        DbWarehouse entity = repository.findById(id);
        if (entity != null) {
            return toDTO(entity);
        } else {
            throw new WarehouseException("Warehouse with id of " + id + " does not exist.", Response.Status.NOT_FOUND);
        }
    }

    @DELETE
    @Path("{id}")
    @Transactional
    @Override
    public void archiveAWarehouseUnitByID(Long id) {
        DbWarehouse entity = repository.findById(id);
        if (entity != null) {
            archiveWarehouseUseCase.archive(toDTO(entity));
        } else {
            throw new WarehouseException("Warehouse with id of " + id + " does not exist.", Response.Status.NOT_FOUND);
        }
    }
}
