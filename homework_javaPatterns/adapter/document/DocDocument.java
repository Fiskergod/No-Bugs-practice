package homework_javaPatterns.adapter.document;

public class DocDocument implements Document{
    @Override
    public void open() {
        System.out.println("Открываем Doc файл.");
    }
}