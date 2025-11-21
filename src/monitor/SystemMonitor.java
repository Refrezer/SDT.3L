// File: src/monitor/SystemMonitor.java
package monitor;

import data.MetricSnapshot;
import interfaces.IMetricsAccess;
import interfaces.IPersistence;
import service.MetricsRepository;
import service.OsAdapter;
import java.util.List;

/**
 * Клас-Фасад (System Monitor Core). 
 * Координує роботу компонентів та надає простий інтерфейс користувачу.
 */
public class SystemMonitor {

    // Залежності (ін'єкція залежностей через конструктор)
    private final IMetricsAccess adapter;
    private final IPersistence repository;

    public SystemMonitor(IMetricsAccess adapter, IPersistence repository) {
        this.adapter = adapter;
        this.repository = repository;
    }

    /**
     * Сценарій 1: Перегляд статистики системи (зберігає в БД)
     */
    public String getSystemSnapshot() {
        System.out.println("\n--- MONITOR: Getting System Snapshot ---");

        // 1. Збираємо поточні метрики через адаптер
        MetricSnapshot snapshot = adapter.collectMetrics();

        // 2. Зберігаємо знімок у сховищі (фонове логування)
        repository.save(snapshot);

        // 3. Форматуємо для відображення
        return "Current Snapshot successfully collected and logged:\n" + snapshot.toString();
    }

    /**
     * Сценарій 2: Експорт звіту про активність
     */
    public String exportActivityReport(String format, String period) {
        System.out.println("\n--- MONITOR: Exporting Activity Report ---");

        // 1. Отримуємо дані за період
        List<MetricSnapshot> data = repository.getSnapshotsByPeriod(period);

        if (data.isEmpty()) {
            return "No data found for the specified period: " + period;
        }

        // 2. Імітація роботи ReportGenerator
        String filePath = generateReport(data, format);

        return "Report successfully exported to: " + filePath;
    }

    // Імітація роботи компонента ReportGenerator
    private String generateReport(List<MetricSnapshot> data, String format) {
        // Тут має бути виклик ReportGenerator (компонент з Діаграми послідовностей)
        // Generator generator = new ReportGenerator();
        // generator.createFile(data, format);
        int totalRecords = data.size();
        System.out.printf("-> ReportGenerator: Generating %s report with %d records.\n", format, totalRecords);
        return String.format("/reports/activity_log_%d.%s", System.currentTimeMillis(), format.toLowerCase());
    }
}