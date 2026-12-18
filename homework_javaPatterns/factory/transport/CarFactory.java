package homework_javaPatterns.factory.transport;

public class CarFactory extends TransportFactory{
    @Override
    public Transport creteTransport() {
        return new Car();
    }
}