public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport(3);

        Flight f1 = new Flight("KC851", 100, 2);
        Flight f2 = new Flight("DV702", 200);
        Flight f3 = new Flight("IQ410", 300, 0);

        airport.add(f1);
        airport.add(f2);
        airport.add(f3);
        System.out.println("Can we add 4th (full): " + airport.add(new Flight("FZ900", 150)));

        f1.bookSeat();
        f1.applyDiscount(10);
        f2.delay();

        System.out.println("All flights:");
        airport.printAll();

        System.out.println("Found DV702: " + airport.findByNumber("DV702"));
        System.out.println("Average price: " + airport.averagePrice());
        System.out.println("Delayed count: " + airport.countDelayed());

        System.out.println("Remove id=2: " + airport.removeById(2));
        System.out.println("After remove:");
        airport.printAll();

        try {
            new Flight("BAD", -50, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}