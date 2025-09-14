package app;

public class Client {

    public void run() {
        System.out.println("=== ДЕМОНСТРАЦІЯ ФАБРИЧНОГО МЕТОДУ ===");

        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        System.out.println("\n--- Створення автомобіля ---");
        Transport car = carFactory.createTransport();
        System.out.println("Тип створеного транспорту: " + car.getType());
        car.move();

        System.out.println("\n--- Створення літака ---");
        Transport plane = planeFactory.createTransport();
        System.out.println("Тип створеного транспорту: " + plane.getType());
        plane.move();

        System.out.println("\n--- Використання displayInfo ---");
        System.out.println("Автомобіль через displayInfo:");
        carFactory.displayInfo();

        System.out.println("\nЛітак через displayInfo:");
        planeFactory.displayInfo();

        System.out.println("\n--- Перевірка типів об'єктів ---");
        System.out.println("car є екземпляром Car: " + (car instanceof Car));
        System.out.println("car є екземпляром Plane: " + (car instanceof Plane));
        System.out.println("plane є екземпляром Car: " + (plane instanceof Car));
        System.out.println("plane є екземпляром Plane: " + (plane instanceof Plane));
        System.out.println("car є екземпляром Transport: " + (car instanceof Transport));
        System.out.println("plane є екземпляром Transport: " + (plane instanceof Transport));
    }

    public static void main(String[] args) {
        Client client = new Client();
        client.run();
    }
}
