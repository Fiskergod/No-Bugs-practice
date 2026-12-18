package homework_javaPatterns.builder.character;

public class Main {
    static void main(String[] args) {
        Character warrior = new CharacterBuilder()
                .setHealth("1000")
                .setDamage("100")
                .setArmor("50")
                .setMagic("0")
                .build();

        System.out.println("Воин -");
        warrior.showCharStats();

        Character mage = new CharacterBuilder()
                .setHealth("400")
                .setDamage("120")
                .setArmor("10")
                .setMagic("50")
                .build();

        System.out.println("\nМаг -");
        mage.showCharStats();
    }
}