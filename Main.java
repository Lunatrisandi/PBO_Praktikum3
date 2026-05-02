// Main.java
public class Main {
    public static void main(String[] args) {
        Goblin goblin = new Goblin("Goblin Hijau", 50);
        Dragon dragon = new Dragon("Naga Merah", 200, 75);

        goblin.monsterSound();
        dragon.monsterSound();
    }
}

