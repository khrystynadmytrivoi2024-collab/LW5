package transport;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Клас відповідає за консольне меню, виклик команд і взаємодію з користувачем.
 */
public class Menu {
    private final Map<String, Command> commands = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);

    public Menu() {
        // Реєстрація команд
        commands.put("add", new AddWagonCommand());
        commands.put("remove", new RemoveWagonCommand());
        commands.put("show", new ShowTrainCommand());
    }

    /**
     * Виводить список усіх доступних команд (help)
     */
    private void help() {
        System.out.println("=== Доступні команди ===");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.printf("%s - %s%n", entry.getKey(), entry.getValue().getDesc());
        }
        System.out.println("help - показати цю підказку");
        System.out.println("exit - вихід із програми");
    }

    /**
     * Головний цикл роботи меню.
     */
    public void run() {
        System.out.println("Вітаємо у системі керування потягом!");
        System.out.println("Введіть команду (help для підказки):");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            // Розділяємо команду і параметри
            String[] parts = input.split(" ", 2);
            String cmdKey = parts[0];
            String args = parts.length > 1 ? parts[1] : "";

            if (cmdKey.equalsIgnoreCase("exit")) {
                System.out.println("Завершення роботи програми...");
                break;
            } else if (cmdKey.equalsIgnoreCase("help")) {
                help();
            } else {
                Command cmd = commands.get(cmdKey);
                if (cmd != null) {
                    cmd.execute(args);
                } else {
                    System.out.println("Невідома команда. Використайте 'help'.");
                }
            }
        }
    }
}
