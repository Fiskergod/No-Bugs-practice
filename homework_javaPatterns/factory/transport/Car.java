package homework_javaPatterns.factory.transport;

public class Car implements Transport{
    @Override
    public void drive() {
        System.out.println("Машина едет по дороге.");
    }
}