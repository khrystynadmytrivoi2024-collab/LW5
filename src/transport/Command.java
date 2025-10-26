package transport;

/**
 * Інтерфейс, який реалізують усі команди меню.
 * Має два методи:
 * - getDesc(): повертає опис команди (для help())
 * - execute(): виконує логіку команди
 */
public interface Command {
    String getDesc();              // Повертає опис команди
    void execute(String args);     // Виконує дію (args — параметри)
}
