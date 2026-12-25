package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember{
    private int age;
    private int yearsInService;
    private String name;

    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getYearsInService(){
        return yearsInService;
    }
    @Override
    public boolean equals(Object obj){
        if (obj instanceof CrewMember){
            CrewMember other = (CrewMember) obj;
            return Objects.equals(name, other.getName());
    }
    return false;
    }
    @Override
	public int hashCode(){
		return Objects.hash(name);
	}
}