// File: src/service/OsAdapter.java
package service;

import data.MetricSnapshot;
import interfaces.IMetricsAccess;
import java.util.Random;

/**
 * Реалізація IMetricsAccess. Імітує взаємодію з ОС 
 * (наприклад, WindowsAdapter або LinuxAdapter).
 */
public class OsAdapter implements IMetricsAccess {
    private final Random random = new Random();
    private static final long TOTAL_MEM = 8192; // 8 GB RAM для прикладу

    @Override
    public MetricSnapshot collectMetrics() {
        System.out.println("-> OsAdapter: Collecting real-time metrics from the OS...");

        // Імітація збору даних
        double cpuLoad = 10 + random.nextDouble() * 80; // CPU 10% - 90%
        long usedMemory = TOTAL_MEM / 2 + random.nextInt(4000); // 4GB + випадковий діапазон
        int processes = 50 + random.nextInt(150);

        // Створюємо та повертаємо об'єкт-знімок
        return new MetricSnapshot(cpuLoad, TOTAL_MEM, usedMemory, processes);
    }
}