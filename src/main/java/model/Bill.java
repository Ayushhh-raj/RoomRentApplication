package model;

public class Bill {

    private int id;
    private String month;
    private int units;
    private double total;

    // Default Constructor
    public Bill() {
    }

    // Parameterized Constructor
    public Bill(int id, String month, int units, double total) {
        this.id = id;
        this.month = month;
        this.units = units;
        this.total = total;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // toString method
    @Override
    public String toString() {
        return "Bill [month=" + month + ", units=" + units + ", total=" + total + "]";
    }
}
