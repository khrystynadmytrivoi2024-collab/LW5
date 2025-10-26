package transport;

/**
 * Команда для показу списку вагонів потяга.
 */
public class ShowTrainCommand implements Command {

    @Override
    public String getDesc() {
        return "Показати всі вагони потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("[Команда: показати потяг]");
        System.out.println("У майбутньому тут буде вивід усіх вагонів.");
    }
}
