package homework_javaPatterns.factory.weapon;

public class Sword implements Weapon{
    @Override
    public void hit() {
        System.out.println("Удар мечом.");
    }
}