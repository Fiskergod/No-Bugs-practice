package homework_javaPatterns.abstractFactory.furniture;

public class Main {
    static void main(String[] args) {
        FurnitureFactory factory = new ModernFurnitureFactory();

        Chair chair = factory.createChair();
        Table table = factory.createTable();

        chair.sit();
        table.use();

        factory = new ClassicFurnitureFactory();

        chair = factory.createChair();
        table = factory.createTable();

        chair.sit();
        table.use();
    }
}