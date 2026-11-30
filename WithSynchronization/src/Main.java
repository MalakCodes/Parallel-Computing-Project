
public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("    SMART TRAFFIC LIGHT SYSTEM");
        System.out.println("    WITH SYNCHRONIZATION");
        System.out.println("================================\n");

        // Create shared controller
        TrafficLightController controller =
                new TrafficLightController();

        // Create four traffic sensors
        TrafficSensor northSensor =
                new TrafficSensor("North", controller);

        TrafficSensor southSensor =
                new TrafficSensor("South", controller);

        TrafficSensor eastSensor =
                new TrafficSensor("East", controller);

        TrafficSensor westSensor =
                new TrafficSensor("West", controller);

        // Create four threads
        Thread northThread = new Thread(northSensor);
        Thread southThread = new Thread(southSensor);
        Thread eastThread = new Thread(eastSensor);
        Thread westThread = new Thread(westSensor);

        // Start all threads
        northThread.start();
        southThread.start();
        eastThread.start();
        westThread.start();

        // Wait for all threads
        try {

            northThread.join();
            southThread.join();
            eastThread.join();
            westThread.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\n================================");
        System.out.println("       SIMULATION COMPLETED");
        System.out.println("================================");
    }
}
