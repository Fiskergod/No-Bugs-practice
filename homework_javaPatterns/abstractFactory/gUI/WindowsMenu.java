package homework_javaPatterns.abstractFactory.gUI;

public class WindowsMenu implements Menu{
    @Override
    public void render() {
        System.out.println("Меню Windows.");
    }
}