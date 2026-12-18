package homework_javaPatterns.factory.transport;

abstract class TransportFactory {
    public abstract Transport creteTransport();

    public void useTransport() {
        Transport transport = creteTransport();
        transport.drive();
    }
}