/**
 * AvailabilitySign.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class AvailabilitySign implements ParkingLotListener {
    /**
     * attributes.
     */
    private int freeSpots;

    /**
     * Constructor for AvailabilitySign with the initial number of free spots.
     *
     * @param initialFreeSpots total available spots when the sign starts
     */
    public AvailabilitySign(int initialFreeSpots) {
        this.freeSpots = initialFreeSpots;
    }

    /**
     * Return the current number of free spots.
     *
     * @return number of free spots
     */
    public int getFreeSpots() {
        return this.freeSpots;
    }

    /**
     * Decrement free spot count and display updated availability.
     *
     * @param record the record of the parked vehicle and its spot
     */
    @Override
    public void onVehicleParked(ParkingRecord record) {
        if (this.freeSpots > 0) {
            this.freeSpots--;
        }
        System.out.println("Vehicle parked. Free spots: " + this.freeSpots);
    }

    /**
     * Increment free spot count and display updated availability.
     *
     * @param record the record of the unparked vehicle and its spot
     * @param fee    the fee returned by unparkVehicle
     */
    @Override
    public void onVehicleUnparked(ParkingRecord record, int fee) {
        this.freeSpots++;
        System.out.println("Vehicle unparked. Free spots: " + this.freeSpots);
    }

    /**
     * Display full-lot message when the last spot is taken.
     */
    @Override
    public void onLotFull() {
        System.out.println("LOT FULL");
    }

    /**
     * Display availability message when a spot frees up from a full lot.
     */
    @Override
    public void onSpotAvailable() {
        System.out.println("SPOTS AVAILABLE");
    }
}