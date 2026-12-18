package homework_javaPatterns.factory.weapon;

public class Gun implements Weapon{
    @Override
    public void hit() {
        System.out.println("Выстрел из пистолета.");
    }
}