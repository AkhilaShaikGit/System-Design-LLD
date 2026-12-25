package DecoratorPattern;

public class BreakfastDecorator extends RoomDecorator{

    public BreakfastDecorator(Room room){
       super(room);
    }
    @Override
    public String getDescription() {
        return room.getDescription() +" with breakfast";
    }

    @Override
    public int getCost() {
        return room.getCost()+400;
    }
}
