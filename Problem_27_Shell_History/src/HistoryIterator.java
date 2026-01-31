public class HistoryIterator {

    private HistoryManager historyManager;
    private int currentIndex;

    public HistoryIterator(HistoryManager hm) {
        this.historyManager = hm;
        this.currentIndex = hm.size();
    }

    // Simulate UP arrow
    public String up() {
        if (currentIndex > 0) {
            currentIndex--;
            return historyManager.get(currentIndex);
        }
        return null;
    }

    // Simulate DOWN arrow
    public String down() {
        if (currentIndex < historyManager.size() - 1) {
            currentIndex++;
            return historyManager.get(currentIndex);
        }
        return null;
    }

    public void reset() {
        currentIndex = historyManager.size();
    }
}
