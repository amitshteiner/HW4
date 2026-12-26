package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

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









}