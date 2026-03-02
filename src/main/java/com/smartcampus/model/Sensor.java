package com.smartcampus.model;

import java.util.Objects;

public class Sensor {
    private String id;
    private String type;      // e.g. "temperature", "motion"
    private String roomId;    // room this sensor belongs to (optional)
    private boolean active;   // true/false

    public Sensor() {}

    public Sensor(String id, String type, String roomId, boolean active) {
        this.id = id;
        this.type = type;
        this.roomId = roomId;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sensor)) return false;
        Sensor sensor = (Sensor) o;
        return Objects.equals(id, sensor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}