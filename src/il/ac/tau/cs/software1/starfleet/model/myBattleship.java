package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;
import java.util.Objects;

public abstract class myBattleship extends myAbstractSpaceship {
    private List<Weapon> weapon;

    public myBattleship(String name, int commissionYear,float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapon){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapon = weapon;
    }

    public List<Weapon> getWeapon(){
        return this.weapon;
    }

    @Override
    public int getFirePower(){
       return super.getFirePower() + this.weapon.stream().mapToInt(w -> w.getFirePower()).sum();

    }

    protected int getWeaponsMaintenance(){
        return this.weapon.stream().mapToInt(w -> w.getAnnualMaintenanceCost()).sum();
    }

   @Override
	public String toString(){
		return super.toString() + 
		"\n" + "\tWeaponArray=" + getWeapon().toString() ;
	}



}
