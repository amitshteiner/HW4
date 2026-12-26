package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myAbstractSpaceship{
	private int cargoCapacity;
	private int passengerCapacity;
	private final static int base_cost = 3000;
	private static final int COST_PER_MEGATON = 5;
    private static final int COST_PER_PASSENGER = 3;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		// TODO (Question 2): implement
		super(name,commissionYear,maximalSpeed,crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	

	@Override
	public int getAnnualMaintenanceCost() {
		// TODO (Question 2): implement
		return base_cost + COST_PER_MEGATON*cargoCapacity + COST_PER_PASSENGER*passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		// TODO (Question 2): implement
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		// TODO (Question 2): implement
		return passengerCapacity;
	}
	@Override
    public String toString() {
        return super.toString() + System.lineSeparator() +
           "\tCargoCapacity=" + getCargoCapacity() + System.lineSeparator() +
           "\tPassengerCapacity=" + getPassengerCapacity();
}

	// TODO (Question 3): ships also need toString, equals and hashCode.
	// Decide in which classes they should be written.
}
