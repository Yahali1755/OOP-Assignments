import java.util.Collection;

/**
 * ClosestToEntranceParkingStrategy.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class ClosestToEntranceParkingStrategy implements ParkingStrategy {

    /**
     * Find an appropriate, unoccupied parking spot for the given vehicle.
     *
     * @param vehicle the vehicle to park
     * @param floors  the floors of the lot
     * @return the chosen spot, or null if none fit
     */
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, Collection<ParkingFloor> floors) {
        ParkingSpot closestSpot = null;
        ParkingFloor bestFloor = null;

        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                boolean isBetterSpot = false;

                // Check if spot is empty and vehicle fits
                if (!spot.isOccupied() && vehicle.getSize() <= spot.getMaxVehicleSize()) {
                    // if there's an exact tie in spot size, use the floor and spot id to compare
                    if (bestFloor == null
                        || floor.getFloorNumber() < bestFloor.getFloorNumber()
                        || (floor.getFloorNumber() == bestFloor.getFloorNumber()
                        && spot.getSpotId() < closestSpot.getSpotId())) {
                        isBetterSpot = true;
                    }
                }

                if (isBetterSpot) {
                    closestSpot = spot;
                    bestFloor = floor;
                }
            }
        }

        return closestSpot;
    }
}
