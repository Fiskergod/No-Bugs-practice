package homework_javaPatterns.abstractFactory.gUI;

public class WindowsButton implements Button{
    @Override
    public void render() {
        System.out.println("Кнопка Windows.");
    }
}