package homework_javaPatterns.abstractFactory.gUI;

public class WindowsWindow implements Window{
    @Override
    public void render() {
        System.out.println("Окно Windows.");
    }
}