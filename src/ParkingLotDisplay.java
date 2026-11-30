import java.util.Collection;

/**
 * ParkingLotDisplay.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class ParkingLotDisplay {

    /**
     * Display parking records to standard output.
     *
     * @param records the parking records to display
     */
    public void displayParkingRecords(Collection<ParkingRecord> records) {
        for (ParkingRecord record : records) {
            ParkingSpot spot = record.getSpot();
            Vehicle v = record.getVehicle();

            System.out.println(spot.getSpotId() + " : " + v.getLicensePlate());
        }
    }
}
