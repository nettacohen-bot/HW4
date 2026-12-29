package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public abstract class myCrewMember implements CrewMember {
  private String name;
  private int age;
  private int yearsInService;

  public myCrewMember(int age, int yearsInService, String name) {
    this.age = age;
    this.yearsInService = yearsInService;
    this.name = name;
  }

  public int getAge(){
    return this.age;
  }

  public int getYearsInService(){
    return this.yearsInService;
  }

  public String getName(){
    return this.name;
  }

  @Override
  public boolean equals(Object obj){
    if (this == obj){
        return true;
    }
    if (!(obj instanceof myCrewMember)){
        return false;
    }
    myCrewMember other = (myCrewMember)obj;
    return Objects.equals(this.name, other.getName());
  }

  @Override
  public int hashCode(){
    return Objects.hash(this.name);
  }
    
}
