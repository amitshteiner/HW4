package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.Objects;

public abstract class myAbstractSpaceship implements Spaceship{
    private String name;
    private int CommissionYear;
    private float MaximalSpeed;
    private static final int BASE_FIRE_POWER = 10;
    private Set<? extends CrewMember> CrewMembers;
    public myAbstractSpaceship(String name,int CommissionYear,float MaximalSpeed, Set<? extends CrewMember> CrewMembers){
        this.CommissionYear = CommissionYear;
        this.name = name;
        this.MaximalSpeed = MaximalSpeed;
        this.CrewMembers = CrewMembers;

    }






    public String getName(){return name;}

	
	public int getCommissionYear(){return CommissionYear;}


	public float getMaximalSpeed(){return MaximalSpeed;}

	
	public int getFirePower(){return BASE_FIRE_POWER;}

	
	public Set<? extends CrewMember> getCrewMembers(){return CrewMembers;}
    
    @Override
    public boolean equals(Object obj){
        if(obj instanceof myAbstractSpaceship){
            myAbstractSpaceship other = (myAbstractSpaceship) obj;
            return Objects.equals(other.getName(),name);
        }
        return false;
    }
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + System.lineSeparator() +
           "\tName=" + getName() + System.lineSeparator() +
           "\tCommissionYear=" + getCommissionYear() + System.lineSeparator() +
           "\tMaximalSpeed=" + getMaximalSpeed() + System.lineSeparator() +
           "\tFirePower=" + getFirePower() + System.lineSeparator() +
           "\tCrewMembers=" + getCrewMembers().size() + System.lineSeparator() +
           "\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
}









}