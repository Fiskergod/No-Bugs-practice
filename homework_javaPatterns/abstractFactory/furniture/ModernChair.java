package homework_javaPatterns.abstractFactory.furniture;

public class ModernChair implements Chair{
    @Override
    public void sit() {
        System.out.println("Сидим на современном стуле.");
    }
}