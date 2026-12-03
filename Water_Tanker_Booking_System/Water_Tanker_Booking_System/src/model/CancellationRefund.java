package model;

public class CancellationRefund {
    private int cancellationId;
    private int bookingId;
    private String reason;
    private String cancellationDate;
    private double refundAmount;
    private String refundStatus;

    public CancellationRefund() {}

    public CancellationRefund(int bookingId, String reason, String cancellationDate,
                              double refundAmount, String refundStatus) {
        this.bookingId = bookingId;
        this.reason = reason;
        this.cancellationDate = cancellationDate;
        this.refundAmount = refundAmount;
        this.refundStatus = refundStatus;
    }

    public int getCancellationId() { return cancellationId; }
    public void setCancellationId(int cancellationId) { this.cancellationId = cancellationId; }
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getCancellationDate() { return cancellationDate; }
    public void setCancellationDate(String cancellationDate) { this.cancellationDate = cancellationDate; }
    public double getRefundAmount() { return refundAmount; }
    public void setRefundAmount(double refundAmount) { this.refundAmount = refundAmount; }
    public String getRefundStatus() { return refundStatus; }
    public void setRefundStatus(String refundStatus) { this.refundStatus = refundStatus; }
}
