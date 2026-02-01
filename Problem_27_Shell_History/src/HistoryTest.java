public class HistoryTest {

    public static void main(String[] args) {

        HistoryManager history = new HistoryManager();
        CommandParser parser = new CommandParser(history);

        history.executeCommand("ls -la");
        history.executeCommand("git status");
        history.executeCommand("make build");

        System.out.println("\nTesting !!");
        parser.handleBangCommand("!!");

        System.out.println("\nTesting !git");
        parser.handleBangCommand("!git");

        System.out.println("\nTesting duplicate");
        history.executeCommand("make build");

        System.out.println("\nHISTORY:");
        history.printHistory();
    }
}

  

