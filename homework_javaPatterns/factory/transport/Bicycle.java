package homework_javaPatterns.factory.transport;

public class Bicycle implements Transport{
    @Override
    public void drive() {
        System.out.println("Велосипед движется по велодорожке.");
    }
}