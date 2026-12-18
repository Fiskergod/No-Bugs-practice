package homework_javaPatterns.factory.weapon;

public class Bow implements Weapon{
    @Override
    public void hit() {
        System.out.println("Выстрел из лука.");
    }
}