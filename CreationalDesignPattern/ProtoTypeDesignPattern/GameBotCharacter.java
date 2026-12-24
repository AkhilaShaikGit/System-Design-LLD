package ProtoTypeDesignPattern;

import java.util.List;

public class GameBotCharacter implements Clonable<GameBotCharacter>{

    private String name;
    private String health;
    private int attackPower;
    private List<String> weapons;

    public GameBotCharacter(String name, String health, int attackPower, List<String> weapons){

        //Expensive Operations
        System.out.println("Loading character animations from DB...");
        System.out.println("Loading sound effects from DB...");
        System.out.println("Preparing AI battle Settings File...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Error in thread");
        }

        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.weapons = weapons;
    }

    public GameBotCharacter (GameBotCharacter g){
        this.name = g.name;
        this.health = g.health;
        this.attackPower = g.attackPower;
        this.weapons = g.weapons;
    }
    @Override
    public GameBotCharacter customClonable() {
        return new GameBotCharacter(this);
    }

    @Override
    public String toString() {
        return "GameBotCharacter{" +
                "name='" + name + '\'' +
                ", health='" + health + '\'' +
                ", attackPower=" + attackPower +
                ", weapons=" + weapons +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHealth() {
        return health;
    }

    public void setHealth(String health) {
        this.health = health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public List<String> getWeapons() {
        return weapons;
    }

    public void setWeapons(List<String> weapons) {
        this.weapons = weapons;
    }
}
