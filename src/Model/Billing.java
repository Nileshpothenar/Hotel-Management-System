package Model;

public class Billing {
    private int billId;
    private int bookingId;
    private double roomCharge;
    private double tax;
    private double totalAmount;

    public Billing() {}

    public Billing(int billId, int bookingId, double roomCharge, double tax, double totalAmount) {
        this.billId = billId;
        this.bookingId = bookingId;
        this.roomCharge = roomCharge;
        this.tax = tax;
        this.totalAmount = totalAmount;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public double getRoomCharge() {
        return roomCharge;
    }

    public void setRoomCharge(double roomCharge) {
        this.roomCharge = roomCharge;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Bill ID:" + billId + ", Booking ID:" + bookingId +
               ", Room Charge:" + roomCharge + ", Tax:" + tax +
               ", Total Amount:" + totalAmount + "]";
    }
}
