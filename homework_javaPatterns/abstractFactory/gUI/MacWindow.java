package homework_javaPatterns.abstractFactory.gUI;

public class MacWindow implements Window{
    @Override
    public void render() {
        System.out.println("Окно Mac.");
    }
}