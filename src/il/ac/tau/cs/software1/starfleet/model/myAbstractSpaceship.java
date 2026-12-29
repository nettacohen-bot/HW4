 package il.ac.tau.cs.software1.starfleet.model;
 import java.util.Objects;
 import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    private static final int BASE_FIRE_POWER = 10;
   
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private int firePower;

 public myAbstractSpaceship(String name, int commissionYear,float maximalSpeed, Set<? extends CrewMember> crewMembers){
    this.name = name;
    this.commissionYear = commissionYear;
    this.maximalSpeed = maximalSpeed;
    this.crewMembers = crewMembers;
    this.firePower = BASE_FIRE_POWER;
 }
 
 public String getName(){
    return this.name;
 }

 public int getCommissionYear(){
    return this.commissionYear;
 }

 public float getMaximalSpeed(){
    return this.maximalSpeed;
 }

 public Set<? extends CrewMember> getCrewMembers(){
    return this.crewMembers;
 }

 public int getFirePower(){
    return this.firePower;
 }

 @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(!(obj instanceof Spaceship)){
            return  false;
        }
        Spaceship other = (Spaceship) obj;
        return Objects.equals(this.name, other.getName());
    }
  @Override
  public int hashCode(){
    return Objects.hash(this.name);
  }  

  @Override
  public String toString(){
    return getClass().getSimpleName()+
     "\n" + "\tName=" + getName() +
     "\n" + "\tCommissionYear=" + getCommissionYear() + 
     "\n" + "\tMaximalSpeed=" + getMaximalSpeed() + 
     "\n" + "\tFirePower=" + getFirePower() + 
     "\n" + "\tCrewMembers=" + getCrewMembers().size() + 
     "\n" + "\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();

     
    

  }
}


