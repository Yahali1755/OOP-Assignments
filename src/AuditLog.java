import java.util.ArrayList;
import java.util.List;

/**
 * AuditLog.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class AuditLog implements ParkingLotListener {
    private List<String> logs;

    /**
     * Construct an empty AuditLog.
     */
    public AuditLog() {
        this.logs = new ArrayList<>();
    }

    /**
     * Return a copy of all recorded audit log entries.
     *
     * @return list of audit log lines
     */
    public List<String> getLogs() {
        return new ArrayList<>(this.logs);
    }

    /**
     * Record a vehicle entry event with license plate and spot ID.
     *
     * @param record the record of the parked vehicle and its spot
     */
    @Override
    public void onVehicleParked(ParkingRecord record) {
        String entry = "Vehicle Parked: Plate: " + record.getVehicle().getLicensePlate()
            + " | Spot: " + record.getSpot().getSpotId();
        this.logs.add(entry);
        System.out.println(entry);
    }

    /**
     * Record a vehicle exit event with license plate, spot ID, and fee.
     *
     * @param record the record of the unparked vehicle and its spot
     * @param fee    the fee returned by unparkVehicle
     */
    @Override
    public void onVehicleUnparked(ParkingRecord record, int fee) {
        String entry = "Vehicle Unparked: Plate: " + record.getVehicle().getLicensePlate()
            + " | Spot: " + record.getSpot().getSpotId()
            + " | Fee: " + fee;

        this.logs.add(entry);
        System.out.println(entry);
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