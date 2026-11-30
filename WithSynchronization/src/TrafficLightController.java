
public class TrafficLightController {

    // Shared resources
    // Number of active vehicles in each traffic group
    private int northSouthActive = 0;
    private int eastWestActive = 0;

    // Request permission using synchronization
    public synchronized boolean requestGreen(String direction) {

        boolean isNorthSouth =
                direction.equals("North") ||
                direction.equals("South");

        boolean isEastWest =
                direction.equals("East") ||
                direction.equals("West");

        if (!isNorthSouth && !isEastWest) {
            System.out.println("Invalid direction: " + direction);
            return false;
        }

        System.out.println(
                direction + " sensor is requesting GREEN light."
        );

        try {

            // Wait while the conflicting group is active
            while (isNorthSouth
                    ? eastWestActive > 0
                    : northSouthActive > 0) {

                System.out.println(
                        direction + " : RED (Waiting)"
                );

                wait();
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return false;
        }

        // Allow the requested direction
        if (isNorthSouth) {
            northSouthActive++;
        } else {
            eastWestActive++;
        }

        System.out.println(direction + " : GREEN");

        return true;
    }

    // Release permission after vehicles pass
    public synchronized void releaseGreen(String direction) {

        if (direction.equals("North") ||
            direction.equals("South")) {

            if (northSouthActive > 0) {
                northSouthActive--;
            }

        } else if (direction.equals("East") ||
                   direction.equals("West")) {

            if (eastWestActive > 0) {
                eastWestActive--;
            }
        }

        System.out.println(
                direction + " : RED (Vehicles passed)"
        );

        // Notify waiting threads
        notifyAll();
    }
}
