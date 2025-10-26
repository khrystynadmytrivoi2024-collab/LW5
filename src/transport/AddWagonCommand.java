package transport;

/**
 * Команда для додавання вагона до потяга.
 * Поки що — лише виводить текст-заглушку.
 */
public class AddWagonCommand implements Command {

    @Override
    public String getDesc() {
        return "Додати вагон до потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("[Команда: додати вагон]");
        System.out.println("Тут у майбутньому буде реалізація логіки додавання вагона.");
    }
}

