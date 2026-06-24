
public class Teacher extends Staff{
	
	private String subject;
	
	public Teacher(String name, int age, String employeeId) {
		super(name, age, employeeId);
		
	}
	
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public String teach () {
		return getName() + "is teaching " + subject;
	}
	
	@Override
	public String details() {
		return super.details() + ", Subject : " + subject;
	}


}
