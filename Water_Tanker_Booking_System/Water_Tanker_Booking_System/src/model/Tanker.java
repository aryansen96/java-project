package model;

public class Tanker {
    private int tankerId;
    private String tankerNumber;
    private double capacity;
    private String tankerType;
    private double price;
    private String status;

    public Tanker() {}

    public Tanker(String tankerNumber, double capacity, String tankerType, double price, String status) {
        this.tankerNumber = tankerNumber;
        this.capacity = capacity;
        this.tankerType = tankerType;
        this.price = price;
        this.status = status;
    }

    public Tanker(int tankerId, String tankerNumber, double capacity, String tankerType, double price, String status) {
        this.tankerId = tankerId;
        this.tankerNumber = tankerNumber;
        this.capacity = capacity;
        this.tankerType = tankerType;
        this.price = price;
        this.status = status;
    }

    public int getTankerId() { return tankerId; }
    public void setTankerId(int tankerId) { this.tankerId = tankerId; }
    public String getTankerNumber() { return tankerNumber; }
    public void setTankerNumber(String tankerNumber) { this.tankerNumber = tankerNumber; }
    public double getCapacity() { return capacity; }
    public void setCapacity(double capacity) { this.capacity = capacity; }
    public String getTankerType() { return tankerType; }
    public void setTankerType(String tankerType) { this.tankerType = tankerType; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
