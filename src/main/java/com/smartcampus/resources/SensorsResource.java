package com.smartcampus.resources;

import java.net.URI;
import java.util.List;

import com.smartcampus.model.Sensor;
import com.smartcampus.store.SensorStore;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorsResource {

    private static final SensorStore store = new SensorStore();

    @GET
    public List<Sensor> list() {
        return store.all();
    }

    @GET
    @Path("/{id}")
    public Sensor get(@PathParam("id") String id) {
        return store.get(id).orElseThrow(() ->
                new NotFoundException("Sensor not found: " + id));
    }

    @POST
    public Response create(Sensor sensor, @Context UriInfo uriInfo) {
        validateSensor(sensor, true);

        if (store.exists(sensor.getId())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Sensor id already exists: " + sensor.getId())
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }

        store.upsert(sensor);

        URI location = uriInfo.getAbsolutePathBuilder().path(sensor.getId()).build();
        return Response.created(location).entity(sensor).build();
    }

    @PUT
    @Path("/{id}")
    public Sensor update(@PathParam("id") String id, Sensor sensor) {
        if (sensor == null) throw new BadRequestException("Body is required.");
        sensor.setId(id);

        validateSensor(sensor, false);

        if (!store.exists(id)) {
            throw new NotFoundException("Sensor not found: " + id);
        }

        store.upsert(sensor);
        return sensor;
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id) {
        boolean removed = store.delete(id);
        if (!removed) throw new NotFoundException("Sensor not found: " + id);
        return Response.noContent().build();
    }

    // ---- Validation ----
    private void validateSensor(Sensor s, boolean requireId) {
        if (s == null) throw new BadRequestException("Body is required.");

        if (requireId && isBlank(s.getId())) {
            throw new BadRequestException("Field 'id' is required.");
        }

        if (isBlank(s.getType())) {
            throw new BadRequestException("Field 'type' is required.");
        }

        if (s.getRoomId() != null && isBlank(s.getRoomId())) {
            throw new BadRequestException("Field 'roomId' cannot be empty string.");
        }
    }

    private boolean isBlank(String x) {
        return x == null || x.trim().isEmpty();
    }
}