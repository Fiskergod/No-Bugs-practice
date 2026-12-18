package homework_javaPatterns.abstractFactory.gUI;

public class MacMenu implements Menu{
    @Override
    public void render() {
        System.out.println("Меню Mac.");
    }
}