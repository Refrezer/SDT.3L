// File: src/data/MetricSnapshot.java
package data;

import java.time.LocalDateTime;

public class MetricSnapshot {
    private int id;
    private LocalDateTime timestamp;
    private double cpuLoadPercent;
    private long totalMemoryMB;
    private long usedMemoryMB;
    private int runningProcesses;

    // Конструктор
    public MetricSnapshot(double cpuLoadPercent, long totalMemoryMB, long usedMemoryMB, int runningProcesses) {
        this.timestamp = LocalDateTime.now();
        this.cpuLoadPercent = cpuLoadPercent;
        this.totalMemoryMB = totalMemoryMB;
        this.usedMemoryMB = usedMemoryMB;
        this.runningProcesses = runningProcesses;
    }

    // --- Геттери та Сеттери ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public double getCpuLoadPercent() { return cpuLoadPercent; }
    public long getTotalMemoryMB() { return totalMemoryMB; }
    public long getUsedMemoryMB() { return usedMemoryMB; }
    public int getRunningProcesses() { return runningProcesses; }

    @Override
    public String toString() {
        return String.format("--- Snapshot [%d] at %s ---\n" +
                        "CPU Load: %.2f%%\n" +
                        "Memory: %d / %d MB used\n" +
                        "Processes: %d\n",
                id,
                timestamp.toLocalTime(),
                cpuLoadPercent,
                usedMemoryMB,
                totalMemoryMB,
                runningProcesses);
    }
}