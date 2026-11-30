package WithoutSynchronization.src;

public class Employee implements Runnable {

    private Warehouse warehouse;
    private String employeeName;

    public Employee(Warehouse warehouse, String employeeName) {
        this.warehouse = warehouse;
        this.employeeName = employeeName;
    }

    @Override
    public void run() {
        while (true) {

            String order = warehouse.getNextOrder();

            if (order == null) {
                break;
            }

            System.out.println(employeeName + " is preparing " + order);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}