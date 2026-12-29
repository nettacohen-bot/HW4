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
		List<Spaceship> sortedShips = new ArrayList<>(fleet);
		Collections.sort(sortedShips, (s1, s2) -> {
			int cmp = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if (cmp != 0){
				return cmp;
			}
			cmp = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if (cmp != 0){
				return cmp;
			}
			return s1.getName().compareTo(s2.getName());
		});
		List<String> descriptions = new ArrayList<>();
		for ( Spaceship ship : sortedShips){
			descriptions.add(ship.toString());
		}
		return  descriptions;

	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> map = new HashMap<>();
        for (Spaceship ship : fleet) {
          String className = ship.getClass().getSimpleName();
          map.put(className, map.getOrDefault(className, 0) + 1);
        }
		return map; 
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int sum = 0;
		for (Spaceship s : fleet){
			sum += s.getAnnualMaintenanceCost();
		}
		return sum;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		HashSet<String> weaponNames = new HashSet<>();
		for (Spaceship s : fleet){
			if ((s instanceof myBattleship)){
				for (Weapon w : ((myBattleship)s).getWeapon()){
					weaponNames.add(w.getName());
				}
			}
		}
		return  weaponNames;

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
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		HashMap<Officer, Spaceship> HighestRankingOfficerPerShip = new HashMap<>();
		for (Spaceship s : fleet){
			Officer highest = null;
			for (CrewMember m : s.getCrewMembers()){
				if (m instanceof Officer of){
					if (highest == null || of.getRank().compareTo(highest.getRank()) > 0) {
                        highest = of;
                }
				}
			}
			if(highest != null){
              HighestRankingOfficerPerShip.put(highest, s);	
			}
		}
		return HighestRankingOfficerPerShip;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		HashMap<OfficerRank, Integer> rankCount = new HashMap<>();
		for (Spaceship s : fleet){
			for (CrewMember m : s.getCrewMembers()){
				if (m instanceof Officer of){
					rankCount.put(of.getRank(),rankCount.getOrDefault(of.getRank(), 0)+1);
				}
			}
		}
	    var counts = rankCount.entrySet();
        var result = new ArrayList<>(counts);
		Collections.sort(result, (e1, e2) -> {
          int cmp = Integer.compare(e1.getValue(), e2.getValue());
          if (cmp != 0) {
           return cmp;
        }
        return e1.getKey().compareTo(e2.getKey());
    });

        return result;
	}

}
