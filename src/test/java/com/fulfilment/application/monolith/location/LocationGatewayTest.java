package com.fulfilment.application.monolith.location;

import com.fulfilment.application.monolith.exception.LocationException;
import com.fulfilment.application.monolith.warehouses.domain.models.Location;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LocationGatewayTest {

    @Test
    public void testWhenResolveExistingLocationShouldReturn() {
        // given
        LocationGateway locationGateway = new LocationGateway();

        // when
        Location location = locationGateway.resolveByIdentifier("ZWOLLE-001");

        // then
        assertEquals(location.identification, "ZWOLLE-001");
    }

    @Test
    public void testWhenResolveExistingLocationShouldReturnEmpty() {
        // given
        LocationGateway locationGateway = new LocationGateway();

        // Throw NotFoundException when location is not available
        assertThrows(LocationException.class, () -> locationGateway.resolveByIdentifier("ZWOLLE-003"));
    }
}
