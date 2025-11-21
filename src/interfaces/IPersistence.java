// File: src/interfaces/IPersistence.java
package interfaces;

import data.MetricSnapshot;
import java.util.List;

/**
 * Інтерфейс для роботи зі сховищем даних (БД).
 * (Реалізується класом MetricsRepository)
 */
public interface IPersistence {
    void save(MetricSnapshot snapshot);
    List<MetricSnapshot> getSnapshotsByPeriod(String period);
    List<MetricSnapshot> getAll(); // Для сценарію "Експорт звіту"
}