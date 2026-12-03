package model;

public class Booking {
    private int bookingId;
    private int customerId;
    private int tankerId;
    private String bookingDate;
    private String deliveryAddress;
    private double amount;
    private String status;

    public Booking() {}

    public Booking(int customerId, int tankerId, String bookingDate, String deliveryAddress,
                   double amount, String status) {
        this.customerId = customerId;
        this.tankerId = tankerId;
        this.bookingDate = bookingDate;
        this.deliveryAddress = deliveryAddress;
        this.amount = amount;
        this.status = status;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public int getTankerId() { return tankerId; }
    public void setTankerId(int tankerId) { this.tankerId = tankerId; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
