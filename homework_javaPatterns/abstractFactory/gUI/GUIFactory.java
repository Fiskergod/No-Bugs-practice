package homework_javaPatterns.abstractFactory.gUI;

public interface GUIFactory {
    Button createButton();
    Window createWindow();
    Menu createMenu();
}