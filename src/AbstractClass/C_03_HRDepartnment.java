package AbstractClass;

public class C_03_HRDepartnment extends C_02_ITDepartment {
	public void dept() {
		System.out.println("Dept: Engineering , IT");
		
	}
	public void salary() {
		System.out.println("Salary: This is the Salary ");
	
	}
	public void bonus() {
		System.out.println("Bonus: This is the Bonus");
	}
	
	public static void main(String[] args) {
		C_03_HRDepartnment obj = new C_03_HRDepartnment();
		obj.dept();
		obj.salary();
		obj.setup();
		obj.support();
		obj.bonus();
		
		System.out.println("===============================");
		
		C_02_ITDepartment obj1 = new C_03_HRDepartnment();
		obj1.dept();
		obj1.salary();
		obj1.setup();
		obj1.support();

		
		

	}

}
