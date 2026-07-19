package RobotClass;

import Flyable.Flyable;
import Talkable.Talkable;
import Walkable.Walkable;
 abstract class Robot {
	
	private Walkable walkBehaviour;
	private Talkable talkBehaviour;
	private Flyable flyBehaviour;
	
	public Robot(Walkable walkBehavior, Talkable talkBehaviour, Flyable flyBehaviour) {
		this.walkBehaviour = walkBehavior;
		this.talkBehaviour = talkBehaviour;
		this.flyBehaviour = flyBehaviour;
	}
	
	public void talk() {
		talkBehaviour.talk();
	}
	
	public void walk() {
		walkBehaviour.walk();
	}
	
	public void fly() {
		flyBehaviour.fly();
	}
	
	public abstract void projection();
}
