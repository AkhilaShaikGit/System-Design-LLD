package Walkable;

public class NoWalk implements Walkable {

	@Override
	public void walk() {
		System.out.println("Robot can walk at normal speed");
	}

}
