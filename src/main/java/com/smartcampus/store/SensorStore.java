package com.smartcampus.store;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.smartcampus.model.Sensor;

public class SensorStore {

    private final Map<String, Sensor> sensors = new ConcurrentHashMap<>();

    public List<Sensor> all() {
        return new ArrayList<>(sensors.values());
    }

    public Optional<Sensor> get(String id) {
        return Optional.ofNullable(sensors.get(id));
    }

    public boolean exists(String id) {
        return sensors.containsKey(id);
    }

    public Sensor upsert(Sensor s) {
        sensors.put(s.getId(), s);
        return s;
    }

    public boolean delete(String id) {
        return sensors.remove(id) != null;
    }
}