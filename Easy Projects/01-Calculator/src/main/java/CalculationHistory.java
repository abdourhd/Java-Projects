import java.util.ArrayList;
import java.util.List;

public class CalculationHistory {
    private final List<String> history = new ArrayList<>();

    public void addCalculation(String calculation) {
        history.add(calculation);
    }

    public void displayHistory() {
        if(history.isEmpty()) {
            System.out.println("No Calculation found!");
            return;
        }

        System.out.println("\n--- History ---");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
        System.out.println("---------------");
    }

    public void clearHistory() {
        history.clear();
        System.out.println("History cleared!");
    }

}
