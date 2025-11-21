// File: src/service/MetricsRepository.java
package service;

import data.MetricSnapshot;
import interfaces.IPersistence;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Реалізація IPersistence. Імітує роботу з БД.
 */
public class MetricsRepository implements IPersistence {
    // Імітація БД за допомогою HashMap
    private final Map<Integer, MetricSnapshot> storage = new HashMap<>();
    private int currentId = 0;

    @Override
    public void save(MetricSnapshot snapshot) {
        // Імітація SQL-запиту: INSERT INTO METRICS_SNAPSHOTS
        snapshot.setId(++currentId);
        storage.put(currentId, snapshot);
        System.out.println("-> Repository: Snapshot saved with ID: " + currentId + " to DB.");
    }

    @Override
    public List<MetricSnapshot> getSnapshotsByPeriod(String period) {
        System.out.println("-> Repository: Fetching data for period: " + period);
        // Імітація фільтрації за періодом
        return storage.values().stream()
                .collect(Collectors.toList());
    }

    @Override
    public List<MetricSnapshot> getAll() {
        // Імітація SQL-запиту: SELECT * FROM METRICS_SNAPSHOTS
        return new ArrayList<>(storage.values());
    }
}