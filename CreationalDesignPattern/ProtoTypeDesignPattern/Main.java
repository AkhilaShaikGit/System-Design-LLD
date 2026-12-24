package ProtoTypeDesignPattern;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        long start = System.nanoTime();
        GameBotCharacter gbc1 = new GameBotCharacter("Bot1", "100",
                0, new ArrayList<>(Arrays.asList("Rifle")));
        GameBotCharacter gbc2 = new GameBotCharacter("Bot1", "100",
                0, new ArrayList<>(Arrays.asList("Gun")));
        GameBotCharacter gbc3 = new GameBotCharacter("Bot1", "100",
                0, new ArrayList<>(Arrays.asList("Sniper")));
        long end = System.nanoTime();
        //approximatly 6ms it took
        System.out.println("Total time taken : "+ (end-start));

        //By cloning the objects
        long cloneStart = System.nanoTime();
        GameBotCharacter gbc4 = gbc3.customClonable();
        GameBotCharacter gbc5 = gbc4.customClonable();
        gbc5.setName("Bot2");
        GameBotCharacter gbc6 = gbc4.customClonable();
        gbc5.setName("Bot2");
        long cloneEnd = System.nanoTime();
        //It tooks 11 microseconds
        System.out.println("Total Time Taken using clone method : "+(cloneEnd-cloneStart));
    }
}
