package DecoratorPattern;

public class MiniBarDecorator extends RoomDecorator{

    public MiniBarDecorator(Room room){
        super(room);
    }
    @Override
    public String getDescription() {
        return room.getDescription()+" with mini bar";
    }

    @Override
    public int getCost() {
        return room.getCost()+500;
    }
}
