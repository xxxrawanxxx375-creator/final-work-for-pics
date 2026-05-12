
package projectgroupd;

public class Booking implements Displayable {

    private Costumer customer;
    private Ticket ticket;
    private int quantity;
    private Payment payment;
    private Event event;
   

    public Booking() {
    }

    public Booking(Costumer customer, Ticket ticket,
                   Payment payment, Event event) {

        this.customer = customer;
        this.ticket = ticket;
        this.payment = payment;
        this.event = event;
    }     
    

    public Costumer getCustomer() {
        return customer; }
  public Ticket getTicket() {
        return ticket; }
 public int getQuantity() {
        return quantity; }
 public Payment getPayment() {
        return payment; }

    public Event getEvent() {
        return event;
    }

  
    @Override
 public void displayInfo() {
        System.out.println("Booking Details[ Quantity: " + quantity +
                " ]");

        customer.displayInfo();
        event.displayInfo();
        payment.displayInfo();
    }
}