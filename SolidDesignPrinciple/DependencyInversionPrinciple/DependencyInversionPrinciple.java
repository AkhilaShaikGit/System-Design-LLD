package DependencyInversionPrinciple;


interface ISim{
	void makeCall(String number);
}

class JioSim implements ISim {

	@Override
	public void makeCall(String number) {
		System.out.println("Making a call using jio number "+number);
	}
	
}

class AirtelSim implements ISim{

	@Override
	public void makeCall(String number) {
		System.out.println("Making a call using Airtel number "+number);
	}
	
}

class SmartPhone {
	private ISim sim;
	
	public SmartPhone(ISim sim) {
		this.sim = sim;
	}
	
	public void tapCallButton(String number) {
		System.out.println("Calling using smart phone");
		sim.makeCall(number);
	}
}

class KeypadPhone{
	private ISim sim;
	
	public KeypadPhone(ISim sim) {
		this.sim = sim;
	}
	
	public void pressCallButton(String number) {
		System.out.println("Calling using keypad phone");
		sim.makeCall(number);
	}
}
public class DependencyInversionPrinciple {
	
	public static void main(String[] args) {

	AirtelSim airtel = new AirtelSim();
	JioSim jio = new JioSim();
	
	SmartPhone smart = new SmartPhone(jio);
	KeypadPhone keypad = new KeypadPhone(airtel);
	
	smart.tapCallButton("6301096807");
	keypad.pressCallButton("9032360358");
	}
}
