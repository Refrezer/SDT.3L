// File: src/interfaces/IMetricsAccess.java
package interfaces;

import data.MetricSnapshot;

/**
 * Інтерфейс для отримання поточних метрик ОС.
 * (Реалізується класом OsAdapter)
 */
public interface IMetricsAccess {
    MetricSnapshot collectMetrics();
}