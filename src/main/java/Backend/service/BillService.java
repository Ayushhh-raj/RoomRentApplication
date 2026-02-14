package Backend.service;

public class BillService {

    public int calculateUnits(int current, int previous) {
        return current - previous;
    }

    public double calculateTotal(int units, double rate, double rent) {
        return (units * rate) + rent;
    }
}
