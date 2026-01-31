public class CommandParser {
    private HistoryManager historyManager;

    public CommandParser(HistoryManager hm) {
        this.historyManager = hm;
    }

    public void handleBangCommand(String input) {

        // !!
        if (input.equals("!!")) {
            String cmd = historyManager.getLastCommand();
            if (cmd != null) {
                System.out.println("Executing: " + cmd);
                historyManager.executeCommand(cmd);
            } else {
                System.out.println("No commands in history.");
            }
            return;
        }

        // !N
        if (input.matches("!\\d+")) {
            int index = Integer.parseInt(input.substring(1));
            String cmd = historyManager.getCommandByIndex(index);
            if (cmd != null) {
                System.out.println("Executing: " + cmd);
                historyManager.executeCommand(cmd);
            } else {
                System.out.println("Invalid command index.");
            }
            return;
        }

        // !prefix
        String prefix = input.substring(1);
        String cmd = historyManager.getCommandByPrefix(prefix);
        if (cmd != null) {
            System.out.println("Found \"" + cmd + "\". Executing...");
            historyManager.executeCommand(cmd);
        } else {
            System.out.println("No matching command found.");
        }
    }
}

    

