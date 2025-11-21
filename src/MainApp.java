// File: src/MainApp.java
import data.MetricSnapshot;
import interfaces.IMetricsAccess;
import interfaces.IPersistence;
import monitor.SystemMonitor;
import service.MetricsRepository;
import service.OsAdapter;

public class MainApp {
    public static void main(String[] args) {

        // 1. Ініціалізація компонентів
        IPersistence repository = new MetricsRepository();
        IMetricsAccess adapter = new OsAdapter();

        // 2. Створення Фасаду (System Monitor Core)
        // Ін'єкція залежностей: Фасад отримує всі необхідні компоненти
        SystemMonitor monitor = new SystemMonitor(adapter, repository);

        System.out.println("<<< System Activity Monitor Initialized >>>\n");

        // --- ДЕМОНСТРАЦІЯ СЦЕНАРІЮ 1 (Перегляд статистики) ---
        // Викликаємо 3 рази, щоб зібрати дані для звіту
        System.out.println("--- 1. DEMO: Getting Live Snapshot ---");
        System.out.println(monitor.getSystemSnapshot());

        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println(monitor.getSystemSnapshot());

        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println(monitor.getSystemSnapshot());

        // --- ДЕМОНСТРАЦІЯ СЦЕНАРІЮ 2 (Експорт звіту) ---
        System.out.println("\n--- 2. DEMO: Exporting Report ---");
        String reportResult = monitor.exportActivityReport("PDF", "Last 24 Hours");
        System.out.println(reportResult);
    }
}