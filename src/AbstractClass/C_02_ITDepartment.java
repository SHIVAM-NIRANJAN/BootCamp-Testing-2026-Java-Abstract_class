package AbstractClass;

public abstract class C_02_ITDepartment implements C_01_Employee {
	public abstract void dept();
	
	public abstract void salary();
	
	@Override
	public void setup() {
		
		System.out.println("Setup : Dell Desktop setup and additional Mon");
	}
	@Override
	public void support() {
		System.out.println("Support: ReliSource IT , Helpdesk");
	}

}
