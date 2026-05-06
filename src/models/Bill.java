package models;

import java.util.List;

public class Bill extends BaseModel {
    private int id;
    private Ticket ticket;
    private int amount;
    private List<Payment> payments;

    public Bill() {
        super();
    }

    public Bill(Ticket ticket, int amount, List<Payment> payments) {
        this.ticket = ticket;
        this.amount = amount;
        this.payments = payments;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }
}
