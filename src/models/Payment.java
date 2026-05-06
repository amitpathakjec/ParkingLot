package models;

public class Payment extends BaseModel{
    private int id;
    private PaymentMode paymentMode;
    private Bill bill;
    private PaymentStatus paymentStatus;

    public Payment() {
        super();
    }

    public Payment(PaymentMode paymentMode, Bill bill, PaymentStatus paymentStatus) {
        this.paymentMode = paymentMode;
        this.bill = bill;
        this.paymentStatus = paymentStatus;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
