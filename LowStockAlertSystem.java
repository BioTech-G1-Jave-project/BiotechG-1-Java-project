import java.util.ArrayList;
import java.util.List;

public class LowStockAlertSystem {

    public List<String> generateAlerts(List<Consumable> consumables) {
        List<String> alerts = new ArrayList<>();

        if (consumables == null) {
            return alerts;
        }

        for (Consumable item : consumables) {
            if (item != null && item.isLowStock()) {
                String message = "Warning: " + item.getItemName() + " stock is low.";
                alerts.add(message);
            }
        }

        return alerts;
    }

    public void printAlerts(List<Consumable> consumables) {
        List<String> alerts = generateAlerts(consumables);

        if (alerts.isEmpty()) {
            System.out.println("All consumable supplies are above minimum stock levels.");
            return;
        }

        for (String alert : alerts) {
            System.out.println(alert);
        }
    }
}