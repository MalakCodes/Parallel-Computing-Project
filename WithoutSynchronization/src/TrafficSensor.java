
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

                // Simulate vehicle crossing time
                Thread.sleep(200);

            } catch (InterruptedException e) {

                System.out.println(
                        direction + " : Traffic simulation interrupted."
                );

                Thread.currentThread().interrupt();

            } finally {

                // Always release the green light
                controller.releaseGreen(direction);
            }

        } else {

            System.out.println(
                    direction + " : Request was not granted."
            );
        }
    }
}
