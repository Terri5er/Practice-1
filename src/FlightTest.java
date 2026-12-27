public class FlightTest {
    public static void main(String[] args) {
        // создание объекта
        Flight f1 = new Flight("KC101", 100, 5);
        check("1. normal create", f1.getPrice() == 100 && f1.getSeats() == 5);

        // бронь места и скидка
        f1.bookSeat();
        f1.applyDiscount(20);
        check("2. normal book and discount", f1.getSeats() == 4 && f1.getPrice() == 80);

        // добавление, поиск и удаление
        Airport a = new Airport(2);
        a.add(f1);
        check("3. normal find", a.findByNumber("KC101") != null);
        check("4. normal remove", a.removeById(f1.getId()));

        // 0 мест разрешено, но бронировать нельзя
        Flight f2 = new Flight("KC202", 50, 0);
        check("5. boundary 0 seats", !f2.bookSeat());

        // пустой аэропорт
        Airport empty = new Airport(1);
        check("6. boundary empty avg", empty.averagePrice() == 0);

        // полный аэропорт
        empty.add(f2);
        check("7. boundary full add", !empty.add(new Flight("KC303", 60)));

        // отрицательная цена
        try {
            new Flight("KC404", -10, 5);
            check("8. invalid price", false);
        } catch (IllegalArgumentException e) {
            check("8. invalid price", true);
        }

        // пустой номер рейса
        try {
            new Flight("", 100, 5);
            check("9. invalid number", false);
        } catch (IllegalArgumentException e) {
            check("9. invalid number", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}