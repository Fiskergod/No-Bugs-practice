package homework_javaPatterns.builder.character;

public class CharacterBuilder {
    private String health = "100";
    private String damage = "10";
    private String armor = "0";
    private String magic = "0";

    public CharacterBuilder setHealth(String health) {
        this.health = health;
        return this;
    }

    public CharacterBuilder setDamage(String damage) {
        this.damage = damage;
        return this;
    }

    public CharacterBuilder setArmor(String armor) {
        this.armor = armor;
        return this;
    }

    public CharacterBuilder setMagic(String magic) {
        this.magic = magic;
        return this;
    }

    public Character build() {
        return new Character(health, damage, armor, magic);
    }
}