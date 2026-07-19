package RobotClass;

import Flyable.Flyable;
import Talkable.Talkable;
import Walkable.Walkable;

public class CompanionRobot extends Robot {
	
	public CompanionRobot(Walkable walk, Talkable talk, Flyable fly) {
		super(walk, talk, fly);
	}

	@Override
	public void projection() {
		System.out.println("Hello! I am companion Robot , How may I help you?");
	}

}
