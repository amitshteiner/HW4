package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;



public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		// TODO (Question 4): implement
		List<Spaceship> ships = new ArrayList<Spaceship>(fleet);
		Collections.sort(ships,(s1,s2) -> {
			int c = Integer.compare(s2.getFirePower(),s1.getFirePower());
			if(c != 0){
				return c;
			}
			int com = Integer.compare(s2.getCommissionYear(),s1.getCommissionYear());
			if(com != 0){
				return com;
			}
			return s1.getName().compareTo(s2.getName());
		
		});
		List<String> res = new ArrayList<>();
		for(Spaceship s : ships){
			res.add(s.toString());
		}
		return res;
			
		
		
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		// TODO (Question 5): implement
		Map<String, Integer> res = new HashMap<>();
		for(Spaceship s : fleet){
			String name = s.getClass().getSimpleName();
			if (res.containsKey(name)){
				res.put(name, res.get(name) + 1);

			} else{
				res.put(name,1);
			}
		}
		return res;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		// TODO (Question 6): implement
		int sum = 0;
		for(Spaceship ship : fleet){
			sum = sum + ship.getAnnualMaintenanceCost();
		}
		return sum;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		// TODO (Question 7): implement
		Set<String> weapons = new HashSet<>();
		for(Spaceship ship : fleet){
			if(ship instanceof myAbstractBattleship){
				myAbstractBattleship ship2 = (myAbstractBattleship) ship;
				for(Weapon w: ship2.getWeapon()){
					weapons.add(w.getName());

				}
			}
		}
		
	return weapons;	
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		// TODO (Question 8): implement
		Map<Officer, Spaceship> res = new HashMap<>();
		Officer max;
		for(Spaceship ship: fleet){
			max = null;
			for(CrewMember member : ship.getCrewMembers()){
				if (member instanceof Officer){
					Officer o = (Officer) member;
					if(max == null){
						max = o;
					}else if (o.getRank().compareTo(max.getRank()) > 0){
						max = o;


					}
				}
			}
			if(max != null){
				res.put(max, ship);
			}
		}
		return res;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		// TODO (Question 9): implement
		Map<OfficerRank, Integer> counts = new HashMap<>();
		for(Spaceship ship: fleet){
			for(CrewMember member : ship.getCrewMembers()){
				if (member instanceof Officer){
					Officer o = (Officer) member;
					OfficerRank rank = o.getRank();
					if(counts.containsKey(rank)){
						counts.put(rank,counts.get(rank) + 1);

					}else{
						counts.put(rank,1);
					}
				}
			}
	}
	List<Map.Entry<OfficerRank, Integer>> res = new ArrayList<>(counts.entrySet());
	Collections.sort(res, (s1,s2) ->{
		int c = s1.getValue().compareTo(s2.getValue());
		if(c != 0){
			return c;
		}
		return s1.getKey().compareTo(s2.getKey());
	});
	return res;

}
}
