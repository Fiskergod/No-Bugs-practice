package homework_javaPatterns.factory.transport;

public class Main {
    static void main(String[] args) {
        TransportFactory car = new CarFactory();
        TransportFactory bicycle = new BicycleFactory();

        car.useTransport();
        bicycle.useTransport();
    }
}