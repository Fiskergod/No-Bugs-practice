package homework_javaPatterns.factory.transport;

public class BicycleFactory extends TransportFactory{
    @Override
    public Transport creteTransport() {
        return new Bicycle();
    }
}