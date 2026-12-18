package homework_javaPatterns.abstractFactory.gUI;

public class Main {
    static void main(String[] args) {
        GUIFactory factory = new WindowsGUIFactory();

        Button button = factory.createButton();
        Window window = factory.createWindow();
        Menu menu = factory.createMenu();

        button.render();
        window.render();
        menu.render();

        factory = new MacGUIFactory();

        button = factory.createButton();
        window = factory.createWindow();
        menu = factory.createMenu();

        button.render();
        window.render();
        menu.render();
    }
}