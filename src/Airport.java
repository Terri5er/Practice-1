public class Airport {
    private Flight[] flights;
    private int count;

    public Airport(int capacity) {
        flights = new Flight[capacity];
        count = 0;
    }

    public boolean add(Flight f) {
        if (count == flights.length) {
            return false; // массив полон
        }
        flights[count] = f;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    flights[j] = flights[j + 1];
                }
                flights[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Flight findByNumber(String number) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getNumber().equals(number)) {
                return flights[i];
            }
        }
        return null;
    }

    public double averagePrice() {
        if (count == 0) return 0; // массив пуст
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += flights[i].getPrice();
        }
        return sum / count;
    }

    public int countDelayed() {
        int res = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].isDelayed()) {
                res++;
            }
        }
        return res;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Airport is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(flights[i]);
        }
    }
}