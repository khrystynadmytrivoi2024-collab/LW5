package transport;

/**
 * Команда для видалення вагона з потяга.
 */
public class RemoveWagonCommand implements Command {

    @Override
    public String getDesc() {
        return "Видалити вагон з потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("[Команда: видалити вагон]");
        System.out.println("Тут у майбутньому буде реалізація логіки видалення вагона.");
    }
}
