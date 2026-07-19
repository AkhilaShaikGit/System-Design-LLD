package RobotClass;

import Flyable.Flyable;
import Talkable.Talkable;
import Walkable.Walkable;

public class SpecialRobot extends Robot {

	public SpecialRobot(Walkable walk, Talkable talk, Flyable fly) {
		super(walk,talk,fly);
	}

	@Override
	public void projection() {
		System.out.println("Hello I am Special Robot , I can able to talk, walk and fly");
		
	}
}
