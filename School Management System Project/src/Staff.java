
public class Staff {

	private String name;
	private int age;
	private String employeeId;

	private static String schoolName;

	public Staff(String name, int age, String employeeId) {
		this.name = name;
		this.age = age;
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}
	
	public String work() {

		return name + "is working";

	}

	public String details() {

		return "name : " + name + ", Age : " + age + ", Employee ID : " + employeeId;
	}

	public static void shoeSchoolName() {
		System.out.println("School Name : " + schoolName);
	}

	static {
		schoolName = "Pentagon Space";
	}
}