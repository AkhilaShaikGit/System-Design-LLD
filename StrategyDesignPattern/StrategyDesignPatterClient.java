import Flyable.NoFly;
import Flyable.NormalFly;
import RobotClass.CompanionRobot;
import RobotClass.SpecialRobot;
import Talkable.NormalTalk;
import Walkable.NormalWalk;

public class StrategyDesignPatterClient {
	
	public static void main(String[] args) {
		System.out.println("-------------------------------Companion Robot------------------------------------");
		CompanionRobot companionRobot = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
		
		companionRobot.walk();
		companionRobot.talk();
		companionRobot.fly();
		
		System.out.println("-------------------------------Special Robot------------------------------------");
		SpecialRobot specialRobot = new SpecialRobot(new NormalWalk(), new NormalTalk(), new NormalFly());
		
		specialRobot.walk();
		specialRobot.talk();
		specialRobot.fly();
	}

}
