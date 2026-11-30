
public class TrafficLightController {

    // Shared Resources: Individual traffic light states
    private volatile boolean northGreen = false;
    private volatile boolean southGreen = false;
    private volatile boolean eastGreen = false;
    private volatile boolean westGreen = false;

    // Request permission for a specific direction
    public boolean requestGreen(String direction) {

        System.out.println(
                direction + " sensor is requesting GREEN light."
        );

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

        // Check the conflicting traffic group
        boolean oppositeGroupGreen = isNorthSouth
                ? (eastGreen || westGreen)
                : (northGreen || southGreen);

        if (oppositeGroupGreen) {
            System.out.println(
                    direction + " : RED (Waiting)"
            );
            return false;
        }

        // Simulate processing delay to expose race conditions
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        // Activate the requested direction
        switch (direction) {
            case "North":
                northGreen = true;
                break;
            case "South":
                southGreen = true;
                break;
            case "East":
                eastGreen = true;
                break;
            case "West":
                westGreen = true;
                break;
        }

        System.out.println(direction + " : GREEN");

        checkRaceCondition();

        return true;
    }

    // Release only the requested direction
    public void releaseGreen(String direction) {

        switch (direction) {
            case "North":
                northGreen = false;
                break;
            case "South":
                southGreen = false;
                break;
            case "East":
                eastGreen = false;
                break;
            case "West":
                westGreen = false;
                break;
        }

        System.out.println(
                direction + " : RED (Vehicles passed)"
        );
    }

    // Detect conflicting green lights
    private void checkRaceCondition() {

        boolean northSouthGreen = northGreen || southGreen;
        boolean eastWestGreen = eastGreen || westGreen;

        if (northSouthGreen && eastWestGreen) {

            System.out.println(
                    "WARNING: RACE CONDITION DETECTED!"
            );

            System.out.println(
                    "Both conflicting traffic groups are GREEN!"
            );
        }
    }
}
