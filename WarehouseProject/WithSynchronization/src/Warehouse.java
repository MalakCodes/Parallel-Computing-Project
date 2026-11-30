package WithSynchronization.src;

import java.util.ArrayList;
import java.util.List;

public class Warehouse {

    List<String> orders = new ArrayList<>();
    int nextOrderIndex = 0;

    public void addOrder(String order) {
        orders.add(order);
        System.out.println("New order received: " + order);
    }

    // With Synchronization
    public synchronized String getNextOrder() {

        if (nextOrderIndex >= orders.size()) {
            return null;
        }

        int index = nextOrderIndex;

        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }

        nextOrderIndex++;

        return orders.get(index);
    }
}
