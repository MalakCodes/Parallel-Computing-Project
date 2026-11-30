package WithoutSynchronization.src;

public class Main {

    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();

        warehouse.addOrder("Order 1");
        warehouse.addOrder("Order 2");
        warehouse.addOrder("Order 3");
        warehouse.addOrder("Order 4");
        warehouse.addOrder("Order 5");

        Thread employee1 = new Thread(
            new Employee(warehouse, "Employee 1")
        );

        Thread employee2 = new Thread(
            new Employee(warehouse, "Employee 2")
        );

        Thread employee3 = new Thread(
            new Employee(warehouse, "Employee 3")
        );

        employee1.start();
        employee2.start();
        employee3.start();

        try {
            employee1.join();
            employee2.join();
            employee3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All orders processing finished.");
    }
}