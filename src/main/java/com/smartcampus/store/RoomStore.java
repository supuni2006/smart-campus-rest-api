package com.smartcampus.store;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.smartcampus.model.Room;

public class RoomStore {
    private static final Map<String, Room> ROOMS = new ConcurrentHashMap<>();

    private RoomStore() {}

    public static List<Room> all() {
        return new ArrayList<>(ROOMS.values());
    }

    public static Room get(String id) {
        return ROOMS.get(id);
    }

    public static Room create(Room r) {
        ROOMS.put(r.getId(), r);
        return r;
    }

    public static Room update(Room r) {
        ROOMS.put(r.getId(), r);
        return r;
    }

    public static Room delete(String id) {
        return ROOMS.remove(id);
    }

    public static boolean exists(String id) {
        return ROOMS.containsKey(id);
    }

    // optional: handy for tests
    public static void clear() {
        ROOMS.clear();
    }
}