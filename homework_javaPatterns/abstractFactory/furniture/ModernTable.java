package homework_javaPatterns.abstractFactory.furniture;

public class ModernTable implements Table{
    @Override
    public void use() {
        System.out.println("Используем современный стол.");
    }
}