import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

/**
 * ParkingLot.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class ParkingLot {
    /** Hourly rate, in currency units per billable hour. */
    public static final int HOURLY_RATE = 10;

    /**
     * attributes.
     */
    private Collection<ParkingFloor> floors;
    private Collection<ParkingRecord> activeRecords;
    private ParkingStrategy parkingStrategy;

    /**
     * Default constructor. Initializes an empty lot using the smallest-fit
     * allocation strategy.
     */
    public ParkingLot() {
        this.floors = new ArrayList<>();
        this.activeRecords = new LinkedList<>();
        this.parkingStrategy = new SmallestFitParkingStrategy();
    }

    /**
     * Construct a ParkingLot with the given spot-allocation strategy.
     *
     * @param parkingStrategy strategy for finding parking spots
     */
    public ParkingLot(ParkingStrategy parkingStrategy) {
        this.floors = new ArrayList<>();
        this.activeRecords = new LinkedList<>();
        this.parkingStrategy = parkingStrategy;
    }

    /**
     * Return the collection of floors in the parking lot.
     *
     * @return collection of floors
     */
    public Collection<ParkingFloor> getFloors() {
        return this.floors;
    }

    /**
     * Add a floor to the parking lot.
     *
     * @param floor floor to add
     */
    public void addFloor(ParkingFloor floor) {
        this.floors.add(floor);
    }

    /**
     * Attempt to park the provided vehicle in the parking lot.
     *
     * @param v vehicle to park
     * @return `true` if successful, `false` otherwise
     */
    public boolean parkVehicle(Vehicle v) {
        ParkingSpot spot = this.parkingStrategy.findSpot(v, this.floors);

        // If a valid spot was found, park the vehicle
        if (spot != null) {
            spot.setOccupied(true);

            ParkingRecord record = new MyParkingRecord(v, spot);
            // Add to active records linked list
            this.activeRecords.add(record);

            return true;
        }

        // return false if no suitable spot was found on this floor
        return false;
    }

    /**
     * Unpark the vehicle associated with the given license plate.
     * Return the calculated parking fee, or `-1` if not found.
     *
     * @param licensePlate license plate string of the vehicle to unpark
     * @param durationInMinutes duration in minutes the vehicle was parked
     * @return parking fee, or `-1` if not found
     */
    public int unparkVehicle(String licensePlate, int durationInMinutes) {
        for (ParkingRecord record : this.activeRecords) {
            if (record.getVehicle() != null && record.getVehicle().getLicensePlate().equals(licensePlate)) {
                // Free spot
                record.getSpot().setOccupied(false);
                // Remove from active records
                this.activeRecords.remove(record);

                // Free parking for the first 15 minutes
                if (durationInMinutes <= 15) {
                    return 0;
                }

                // Get the full hours
                int hours = durationInMinutes / 60;

                // If there are any leftover minutes, round up to the next hour
                if (durationInMinutes % 60 > 0) {
                    hours++;
                }

                // Calculate and return the parking fee (loop exits instantly)
                return hours * HOURLY_RATE;
            }
        }

        // Return -1 if vehicle with the given license plate is not found
        return -1;
    }

    /**
     * Return the current parking records, in insertion order.
     *
     * @return parking records
     */
    public Collection<ParkingRecord> getRecords() {
        return this.activeRecords;
    }
}
