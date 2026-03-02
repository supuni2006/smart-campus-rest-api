package com.smartcampus.resources;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.smartcampus.model.Room;
import com.smartcampus.store.RoomStore;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomsResource {

    @GET
    public List<Room> listRooms() {
        return RoomStore.all();
    }

    @POST
    public Response createRoom(Room room, @Context UriInfo uriInfo) {
        validate(room);

        if (RoomStore.exists(room.getId())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "Room already exists"))
                    .build();
        }

        RoomStore.create(room);

        URI location = uriInfo.getAbsolutePathBuilder().path(room.getId()).build();
        return Response.created(location).entity(room).build();
    }

    @GET
    @Path("/{roomId}")
    public Response getRoom(@PathParam("roomId") String roomId) {
        Room r = RoomStore.get(roomId);
        if (r == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(r).build();
    }

    @DELETE
    @Path("/{roomId}")
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        Room r = RoomStore.get(roomId);
        if (r == null) return Response.status(Response.Status.NOT_FOUND).build();

        if (r.getSensorIds() != null && !r.getSensorIds().isEmpty()) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "Room not empty. Remove sensors first."))
                    .build();
        }

        RoomStore.delete(roomId);
        return Response.noContent().build();
    }

    // ---- Validation helper (NOT an endpoint) ----
    private void validate(Room r) {
        if (r == null) throw new BadRequestException("Body is required.");

        if (r.getId() == null || r.getId().trim().isEmpty()) {
            throw new BadRequestException("Field 'id' is required.");
        }

        if (r.getName() == null || r.getName().trim().isEmpty()) {
            throw new BadRequestException("Field 'name' is required.");
        }

        if (r.getCapacity() < 0) {
            throw new BadRequestException("Field 'capacity' must be >= 0.");
        }

        // Default to empty list (never null)
        if (r.getSensorIds() == null) {
            r.setSensorIds(new ArrayList<>());
        }
    }
}