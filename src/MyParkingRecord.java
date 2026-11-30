/**
 * MyParkingRecord.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class MyParkingRecord implements ParkingRecord {
    private Vehicle vehicle;
    private ParkingSpot spot;

    /**
     * Construct a MyParkingRecord.
     *
     * @param vehicle vehicle object
     * @param spot parking spot object
     */
    public MyParkingRecord(Vehicle vehicle, ParkingSpot spot) {
        this.vehicle = vehicle;
        this.spot = spot;
    }

    /**
     * Return the vehicle.
     *
     * @return vehicle
     */
    @Override
    public Vehicle getVehicle() {
        return this.vehicle;
    }

    /**
     * Return the parking spot.
     *
     * @return parking spot
     */
    @Override
    public ParkingSpot getSpot() {
        return this.spot;
    }
}