package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myAbstractBattleship{
	private final static int base_cost = 3500;
	private final static int per_member = 500;
	private final static int em = 1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}
	@Override
	public int getAnnualMaintenanceCost() {
		// TODO (Question 2): implement
		return base_cost + getWeaponsCost() + getCrewMembers().size() * per_member + ((int) (em * getMaximalSpeed()));
	}

}
