package homework_javaPatterns.abstractFactory.furniture;

public class ClassicChair implements Chair{
    @Override
    public void sit() {
        System.out.println("Сидим на классическом стуле.");
    }
}