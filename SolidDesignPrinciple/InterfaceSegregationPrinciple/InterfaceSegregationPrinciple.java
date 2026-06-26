package InterfaceSegregationPrinciple;

interface Develop{
	void writeCode();
}

interface Test{
	void testCode();
}

interface Support{
	void monitorCode();
}

class Developer implements Develop{

	@Override
	public void writeCode() {
		System.out.println("All developers develop the code.");
		
	}

	
}

class TestEngineer implements Test{

	@Override
	public void testCode() {
		System.out.println("All testers responsibility to test the code properly.");		
	}
	
}

class SupportEngineer implements Support{

	@Override
	public void monitorCode() {
		System.out.println("All support engineers monitor the code once it is in production!");
		
	}
	
}
public class InterfaceSegregationPrinciple {
	
	public static void main(String[] args) {
	Develop d = new Developer();
	d.writeCode();
	
	Test t = new TestEngineer();
	t.testCode();
	
	Support s = new SupportEngineer();
	s.monitorCode();
	
	}
	

}
