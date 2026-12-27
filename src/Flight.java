public class Flight {
    private static int nextId = 1;

    private final int id;
    private String number;
    private double price;
    private int seats;
    private boolean delayed;

    public Flight(String number, double price, int seats) {
        this.id = nextId++;
        setNumber(number);
        setPrice(price);
        setSeats(seats);
        this.delayed = false;
    }

    public Flight(String number, double price) {
        this(number, price, 100);
    }

    public int getId() { return id; }
    public String getNumber() { return number; }
    public double getPrice() { return price; }
    public int getSeats() { return seats; }
    public boolean isDelayed() { return delayed; }

    public void setNumber(String number) {
        if (number == null || number.isEmpty()) {
            throw new IllegalArgumentException("Number cannot be empty");
        }
        this.number = number;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be > 0");
        }
        this.price = price;
    }

    public void setSeats(int seats) {
        if (seats < 0) {
            throw new IllegalArgumentException("Seats cannot be < 0");
        }
        this.seats = seats;
    }

    public boolean bookSeat() {
        if (seats == 0) return false;
        seats--;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 90) {
            throw new IllegalArgumentException("Discount must be 0..90");
        }
        price = price - price * percent / 100;
    }

    public void delay() {
        delayed = true;
    }

    @Override
    public String toString() {
        return "Flight " + id + ": " + number + ", price=" + price
                + ", seats=" + seats + ", delayed=" + delayed;
    }
}