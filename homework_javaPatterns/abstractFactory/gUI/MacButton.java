package homework_javaPatterns.abstractFactory.gUI;

public class MacButton implements Button{
    @Override
    public void render() {
        System.out.println("Кнопка Mac.");
    }
}