package app;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        client.run();

        System.out.println("\n\n=== ДОДАТКОВА ДЕМОНСТРАЦІЯ ===");

        TransportFactory[] factories = {
                new CarFactory(),
                new PlaneFactory(),
                new CarFactory(),
                new PlaneFactory()
        };

        System.out.println("\n--- Масове створення транспорту ---");
        for (int i = 0; i < factories.length; i++) {
            Transport transport = factories[i].createTransport();
            System.out.println((i + 1) + ". " + transport.getType() + " - створено через фабрику");
            transport.move();
        }
    }
}
