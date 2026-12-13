import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * ParkingLot.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class ParkingLot {
    /** Hourly rate, in currency units per billable hour. */
    public static final int HOURLY_RATE = 10;
    /** Free parking period, in minutes. */
    public static final int FREE_PARKING_MINUTES = 15;
    /** minutes in hour. */
    public static final int MINUTES_PER_HOUR = 60;

    /**
     * attributes.
     */
    private Collection<ParkingFloor> floors;
    private Map<String, ParkingRecord> activeRecords;
    private ParkingStrategy parkingStrategy;
    private List<ParkingLotListener> listeners;

    /**
     * Calculate the parking fee for a given duration in minutes.
     *
     * @param durationInMinutes duration in minutes the vehicle parked
     * @return calculated parking cost
     */
    private int calculateFee(int durationInMinutes) {
        // Free parking for the first 15 minutes
        if (durationInMinutes <= FREE_PARKING_MINUTES) {
            return 0;
        }

        // Get the full hours
        int hours = durationInMinutes / MINUTES_PER_HOUR;

        // If there are any leftover minutes, round up to the next hour
        if (durationInMinutes % MINUTES_PER_HOUR > 0) {
            hours++;
        }

        return hours * HOURLY_RATE;
    }

    /**
     * Helper to return whether there is at least one free spot in the parking lot.
     *
     * @return 'true' if there is at least one free spot.
     */
    private boolean hasFreeSpot() {
        for (ParkingFloor floor : this.floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (!spot.isOccupied()) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Default constructor. Initializes an empty lot using the smallest-fit
     * allocation strategy.
     */
    public ParkingLot() {
        this.floors = new ArrayList<>();
        this.activeRecords = new LinkedHashMap<>();
        this.parkingStrategy = new SmallestFitParkingStrategy();
        this.listeners = new ArrayList<>();
    }

    /**
     * Construct a ParkingLot with the given spot-allocation strategy.
     *
     * @param parkingStrategy strategy for finding parking spots
     */
    public ParkingLot(ParkingStrategy parkingStrategy) {
        this.floors = new ArrayList<>();
        this.activeRecords = new LinkedHashMap<>();
        this.parkingStrategy = parkingStrategy;
        this.listeners = new ArrayList<>();
    }

    /**
     * Register a listener to be notified of parking-lot events.
     *
     * @param listener the listener to add
     */
    public void addListener(ParkingLotListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Unregister a previously added listener.
     *
     * @param listener the listener to remove
     */
    public void removeListener(ParkingLotListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Return the collection of floors in the parking lot.
     *
     * @return collection of floors
     */
    public Collection<ParkingFloor> getFloors() {
        return new ArrayList<>(this.floors);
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
        ParkingSpot spot = this.parkingStrategy.findSpot(v, this.getFloors());

        // If a valid spot was found, park the vehicle
        if (spot != null) {
            spot.setOccupied(true);

            ParkingRecord record = new MyParkingRecord(v, spot);
            // Add to active records hash map
            this.activeRecords.put(v.getLicensePlate(), record);

            List<ParkingLotListener> listenersCopy = new ArrayList<>(this.listeners);

            // Notify listeners of the park event
            listenersCopy.forEach(listener -> listener.onVehicleParked(record));

            // Notify listeners if the lot is now full
            if (!this.hasFreeSpot()) {
                listenersCopy.forEach(listener -> listener.onLotFull());
            }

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
        ParkingRecord record = this.activeRecords.remove(licensePlate);

        // Return -1 if vehicle with the given license plate is not found
        if (record == null) {
            return -1;
        }

        boolean wasLotFullBeforeUnpark = !this.hasFreeSpot();
        List<ParkingLotListener> listenersCopy = new ArrayList<>(this.listeners);
        int fee = this.calculateFee(durationInMinutes);

        // Free spot
        record.getSpot().setOccupied(false);

        // Notify listeners of the unpark event
        listenersCopy.forEach(listener -> listener.onVehicleUnparked(record, fee));

        // Notify listeners if the lot is no longer full
        if (wasLotFullBeforeUnpark && this.hasFreeSpot()) {
            listenersCopy.forEach(listener -> listener.onSpotAvailable());
        }

        return fee;
    }

    /**
     * Return the current parking records, in insertion order.
     *
     * @return parking records
     */
    public Collection<ParkingRecord> getRecords() {
        return new ArrayList<>(this.activeRecords.values());
    }
}
