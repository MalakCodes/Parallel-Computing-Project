package Testing.TrafficLightTesting;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class TrafficLightWithSyncTest {

    private static final int NUMBER_OF_THREADS = 20;

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       TRAFFIC LIGHT TEST");
        System.out.println("       WITH SYNCHRONIZATION");
        System.out.println("========================================");

        try {

            // Load the TrafficLightController from the default package
            Class<?> controllerClass =
                    Class.forName("TrafficLightController");

            Object controller =
                    controllerClass.getDeclaredConstructor().newInstance();

            Method requestGreen =
                    controllerClass.getMethod(
                            "requestGreen",
                            String.class
                    );

            Method releaseGreen =
                    controllerClass.getMethod(
                            "releaseGreen",
                            String.class
                    );

            AtomicInteger successfulRequests =
                    new AtomicInteger(0);

            AtomicInteger northSouthActive =
                    new AtomicInteger(0);

            AtomicInteger eastWestActive =
                    new AtomicInteger(0);

            AtomicInteger violations =
                    new AtomicInteger(0);

            CountDownLatch startLatch =
                    new CountDownLatch(1);

            CountDownLatch doneLatch =
                    new CountDownLatch(NUMBER_OF_THREADS);

            Object monitor = new Object();

            String[] directions = {
                    "North",
                    "South",
                    "East",
                    "West"
            };

            Thread[] threads =
                    new Thread[NUMBER_OF_THREADS];

            for (int i = 0; i < NUMBER_OF_THREADS; i++) {

                final String direction =
                        directions[i % directions.length];

                threads[i] = new Thread(() -> {

                    try {

                        startLatch.await();

                        boolean permission =
                                (Boolean) requestGreen.invoke(
                                        controller,
                                        direction
                                );

                        if (permission) {

                            successfulRequests.incrementAndGet();

                            boolean isNorthSouth =
                                    direction.equals("North") ||
                                    direction.equals("South");

                            synchronized (monitor) {

                                if (isNorthSouth) {
                                    northSouthActive.incrementAndGet();
                                } else {
                                    eastWestActive.incrementAndGet();
                                }

                                // Check for conflicting groups
                                if (northSouthActive.get() > 0 &&
                                    eastWestActive.get() > 0) {

                                    violations.incrementAndGet();

                                    System.out.println(
                                            "TEST DETECTED CONFLICT: "
                                            + direction
                                    );
                                }
                            }

                            // Keep the light active
                            Thread.sleep(300);

                            synchronized (monitor) {

                                releaseGreen.invoke(
                                        controller,
                                        direction
                                );

                                if (isNorthSouth) {
                                    northSouthActive.decrementAndGet();
                                } else {
                                    eastWestActive.decrementAndGet();
                                }
                            }
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "Thread error: "
                                        + e.getMessage()
                        );

                    } finally {

                        doneLatch.countDown();
                    }

                });

            }

            // Start all threads
            for (Thread thread : threads) {
                thread.start();
            }

            // Allow all threads to start together
            startLatch.countDown();

            // Wait for all threads
            doneLatch.await();

            System.out.println("\n========== TEST RESULT ==========");

            System.out.println(
                    "Threads created: "
                            + NUMBER_OF_THREADS
            );

            System.out.println(
                    "Successful requests: "
                            + successfulRequests.get()
            );

            System.out.println(
                    "Conflicting states detected: "
                            + violations.get()
            );

            if (violations.get() == 0) {

                System.out.println(
                        "TEST PASSED - Synchronization prevented conflicts!"
                );

            } else {

                System.out.println(
                        "TEST FAILED - Conflicting state detected!"
                );
            }

            System.out.println(
                    "========================================"
            );

        } catch (Exception e) {

            System.out.println(
                    "TEST ERROR: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}