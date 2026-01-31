import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HistoryManager historyManager = new HistoryManager();
        HistoryIterator iterator = new HistoryIterator(historyManager);
        CommandParser parser = new CommandParser(historyManager);

        System.out.println("Shell Command History (type EXIT to quit)");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("EXIT")) break;

            if (input.equals("HISTORY")) {
                historyManager.printHistory();
            }
            else if (input.startsWith("EXEC ")) {
                String cmd = input.substring(5);
                historyManager.executeCommand(cmd);
                iterator.reset();
            }
            else if (input.startsWith("!")) {
                parser.handleBangCommand(input);
                iterator.reset();
            }
            else {
                System.out.println("Unknown command.");
            }
        }

        sc.close();
    }
}
