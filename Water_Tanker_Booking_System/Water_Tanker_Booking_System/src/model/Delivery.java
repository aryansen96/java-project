package model;

public class Delivery {
    private int deliveryId;
    private int bookingId;
    private String driverName;
    private String driverMobile;
    private String deliveryStatus;

    public Delivery() {}

    public Delivery(int bookingId, String driverName, String driverMobile, String deliveryStatus) {
        this.bookingId = bookingId;
        this.driverName = driverName;
        this.driverMobile = driverMobile;
        this.deliveryStatus = deliveryStatus;
    }

    public int getDeliveryId() { return deliveryId; }
    public void setDeliveryId(int deliveryId) { this.deliveryId = deliveryId; }
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getDriverMobile() { return driverMobile; }
    public void setDriverMobile(String driverMobile) { this.driverMobile = driverMobile; }
    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
}
