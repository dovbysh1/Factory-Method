package app;

public abstract class TransportFactory {
    public abstract Transport createTransport();

    public void displayInfo() {
        Transport transport = createTransport();
        System.out.println("Створено: " + transport.getType());
        transport.move();
    }
}
