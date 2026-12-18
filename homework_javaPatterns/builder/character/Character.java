package homework_javaPatterns.builder.character;

public class Character {
    private String health;
    private String damage;
    private String armor;
    private String magic;

    public Character(String health, String damage, String armor, String magic) {
        this.health = health;
        this.damage = damage;
        this.armor = armor;
        this.magic = magic;
    }

    public void showCharStats() {
        System.out.println("Здоровье: " + health);
        System.out.println("Урон: " + damage);
        System.out.println("Броня: " + armor);
        System.out.println("Магия: " + magic);
    }
}