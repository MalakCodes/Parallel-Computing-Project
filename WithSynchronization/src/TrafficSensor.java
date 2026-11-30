
public class TrafficSensor implements Runnable {

    private final String direction;
    private final TrafficLightController controller;

    // Constructor
    public TrafficSensor(
            String direction,
            TrafficLightController controller) {

        this.direction = direction;
        this.controller = controller;
    }

    @Override
    public void run() {

        System.out.println(
                direction + " sensor detected incoming cars."
        );

        // Request green light
        boolean permission =
                controller.requestGreen(direction);

        if (permission) {

            try {

                System.out.println(
                        direction + " : Vehicles are passing..."
                );

                // Simulate vehicles passing
                Thread.sleep(200);

            } catch (InterruptedException e) {

                System.out.println(
                        direction + " : Traffic simulation interrupted."
                );

                Thread.currentThread().interrupt();

            } finally {

                // Release the green light
                controller.releaseGreen(direction);
            }
        }
    }
}
