import java.util.Collection;

/**
 * SmallestFitParkingStrategy.
 *
 * @author Yahali Mashiach
 * ID: 214007346
 */
public class SmallestFitParkingStrategy implements ParkingStrategy {
    /**
     * Find an appropriate, unoccupied parking spot for the given vehicle.
     *
     * @param vehicle the vehicle to park
     * @param floors  the floors of the lot
     * @return the chosen spot, or null if none fit
     */
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, Collection<ParkingFloor> floors) {
        ParkingSpot bestMinimumSizedSpot = null;
        ParkingFloor bestFloor = null;

        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                boolean isBetterSpot = false;

                // Check if spot is empty and vehicle fits
                if (!spot.isOccupied() && vehicle.getSize() <= spot.getMaxVehicleSize()) {
                // If we don't have a spot yet, or the new one is strictly smaller in size
                    if (bestMinimumSizedSpot == null
                        || spot.getMaxVehicleSize() < bestMinimumSizedSpot.getMaxVehicleSize()) {
                        isBetterSpot = true;
                    } else if (spot.getMaxVehicleSize() == bestMinimumSizedSpot.getMaxVehicleSize()) {
                        // if there's an exact tie in spot size, use the floor and spot id to compare
                        if (floor.getFloorNumber() < bestFloor.getFloorNumber()
                        || (floor.getFloorNumber() == bestFloor.getFloorNumber()
                            && spot.getSpotId() < bestMinimumSizedSpot.getSpotId())) {
                            isBetterSpot = true;
                        }
                    }
                }

                if (isBetterSpot) {
                    bestMinimumSizedSpot = spot;
                    bestFloor = floor;
                }
            }
        }

        return bestMinimumSizedSpot;
    }
}
