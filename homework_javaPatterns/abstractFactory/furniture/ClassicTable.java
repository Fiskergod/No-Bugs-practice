package homework_javaPatterns.abstractFactory.furniture;

public class ClassicTable implements Table{
    @Override
    public void use() {
        System.out.println("Используем классический стол.");
    }
}