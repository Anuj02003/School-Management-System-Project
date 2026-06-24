
public class SMS {
	public static void main(String[] args) {
		Staff.shoeSchoolName();
		
		Staff pr = new Principal("Dinga", 35, "Emp001");                        //upcasting
		Principal p = (Principal) pr;                                          //downcasting
		p.setExperience(5);
		
		String det = pr.details();
		System.out.println(det);
	
		
		Staff teach = new Teacher("Sundra", 28, "EmpT005");                   //upcasting
		Teacher t = (Teacher) teach;                                        //downcasting
		t.setSubject("Mathematics");  
		
		det = t.details();
		System.out.println(det);
	}

}
