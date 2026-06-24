
public class Principal extends Staff{

	private int yearsOfExperience;
	
	public Principal(String name, int age, String employeeId) {
		super(name, age, employeeId);
	}
	
	public void setExperience(int yearsOfExperience) {
		this. yearsOfExperience = yearsOfExperience;
	}
	
	public String lead() {
		return getName()+ " is leading the school with yearsOfExperience : "+ yearsOfExperience + " years of experience";
	}
	
	@Override
	public String details() {
		return super.details() + ", Experience : " + yearsOfExperience;
	}

}
