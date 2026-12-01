package Testing.WarehouseTesting;

import WithoutSynchronization.src.Warehouse;

public class WarehouseWithoutSyncTest {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("WAREHOUSE TEST - WITHOUT SYNCHRONIZATION");
        System.out.println("====================================");

        Warehouse warehouse = new Warehouse();

        // Add test orders
        for (int i = 1; i <= 20; i++) {
            warehouse.addOrder("Order " + i);
        }

        // Store processed orders
        java.util.List<String> processedOrders =
                java.util.Collections.synchronizedList(
                        new java.util.ArrayList<>()
                );

        // Create multiple employee threads
        Thread[] employees = new Thread[10];

        for (int i = 0; i < employees.length; i++) {

            final int employeeNumber = i + 1;

            employees[i] = new Thread(() -> {

                while (true) {

                    String order = warehouse.getNextOrder();

                    if (order == null) {
                        break;
                    }

                    processedOrders.add(order);

                    System.out.println(
                            "Employee " + employeeNumber +
                            " processed " + order
                    );
                }
            });
        }

        // Start all threads
        for (Thread employee : employees) {
            employee.start();
        }

        // Wait for all threads
        for (Thread employee : employees) {
            try {
                employee.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Check results
        System.out.println("\n========== TEST RESULT ==========");

        System.out.println(
                "Expected orders: 20"
        );

        System.out.println(
                "Processed orders: " + processedOrders.size()
        );

        java.util.Set<String> uniqueOrders =
                new java.util.HashSet<>(processedOrders);

        System.out.println(
                "Unique orders: " + uniqueOrders.size()
        );

        if (processedOrders.size() == 20 &&
            uniqueOrders.size() == 20) {

            System.out.println("TEST PASSED");

        } else {

            System.out.println(
                    "TEST FAILED - Race condition detected!"
            );
        }
    }
}