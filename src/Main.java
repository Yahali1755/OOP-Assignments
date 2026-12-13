/**
 * Main.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class Main {
    /** Number of floors in the parking lot. */
    private static final int NUM_FLOORS = 4;
    /** Number of spots per floor. */
    private static final int SPOTS_PER_FLOOR = 3;
    /** Total parking spots across the lot. */
    private static final int TOTAL_SPOTS = NUM_FLOORS * SPOTS_PER_FLOOR;
    /** Uniform spot capacity sized for cars. */
    private static final int SPOT_SIZE = 2;
    /** Multiplier used to have a unique ID for each floor. */
    private static final int FLOOR_ID_MULTIPLIER = 100;
    /** Sample parking duration in minutes to demonstrate fee calculation. */
    private static final int MINUTES_PARKED = 90;

    /**
     * Main method demonstrating ParkingLot observer.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();

        for (int floorIndex = 1; floorIndex <= NUM_FLOORS; floorIndex++) {
            ParkingFloor floor = new ParkingFloor(floorIndex);

            for (int spotNum = 1; spotNum <= SPOTS_PER_FLOOR; spotNum++) {
                floor.addSpot(new ParkingSpot(SPOT_SIZE, floorIndex * FLOOR_ID_MULTIPLIER + spotNum));
            }

            lot.addFloor(floor);
        }

        lot.addListener(new AvailabilitySign(TOTAL_SPOTS));
        lot.addListener(new AuditLog());

        for (int i = 1; i <= TOTAL_SPOTS; i++) {
            lot.parkVehicle(new Car("CAR-" + i));
        }

        lot.unparkVehicle("CAR-1", MINUTES_PARKED);
    }
}