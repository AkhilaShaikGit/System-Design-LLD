package DecoratorPattern;

/*
Decorator Pattern
It is a structural design pattern that allow us to add new behaviour or feature
to an object dynamically

It allows us to wrap an existing  object and keep adding new features or behavior dynamically
at runtime

Eg: Pizza, Hotel Room Design

 */
public class DecoratorMain {
    public static void main(String[] args) {
        Room broom = new BasicRoom();
        System.out.println(broom.getDescription() + " "+broom.getCost());
        broom = new ExtraBedDecorator(broom);
        System.out.println(broom.getDescription() + " "+broom.getCost());
        broom = new MiniBarDecorator(broom);
        System.out.println(broom.getDescription() + " "+broom.getCost());
        broom = new BreakfastDecorator(broom);
    }
}
