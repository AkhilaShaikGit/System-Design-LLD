package DecoratorPattern;

public class ExtraBedDecorator extends RoomDecorator{

    public ExtraBedDecorator(Room room){
        super(room);
    }
    @Override
    public String getDescription() {
        return room.getDescription()+" with extra bed";
    }

    @Override
    public int getCost() {
        return room.getCost()+100;
    }
}
