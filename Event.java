
package projectgroupd;


public  class Event implements Displayable {

    private String name;
    private String contactInfo;
    private String city;
    private String date;
    private String time;
    private String location;
        private Ticket [] tickets;

    private static int eventCounter = 0;

    public Event() {
        eventCounter++;
    }

    public Event(String name, String contactInfo, String city,
                 String date, String time, String location,
                 Ticket ticket,Ticket ticket2) {

        this.name = name;
        this.contactInfo = contactInfo;
        this.city = city;
        this.date = date;
        this.time = time;
        this.location = location;
       tickets= new Ticket[2];
       tickets[0]=ticket;
              tickets[1]=ticket2;


        eventCounter++;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getCity() {
        return city;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getLocation() {
        return location;
    }

    public Ticket getTicket() {
        return tickets[0];
    }

    public Ticket getTicket2() {
        return tickets[1];
    }
    
    
    

    public static int getEventCounter() {
        return eventCounter;
    }

    @Override
    public void displayInfo() {
        System.out.println("Event Details[ Name: " + name +
                " | Contact Info: " + contactInfo +
                " | City: " + city +
                " | Date: " + date +
                " | Time: " + time +
                " | Location: " + location + " ]");

        if (tickets != null) {
           for(Ticket n: tickets) n.displayInfo();
        }
    }

    @Override
    public String toString() {
        return "Name: "+ name + "\nContact info: " +
                contactInfo + "\nCity: " +
                city + "\nDate: " +
                date + "\nTime: " +
                time + "\nLocation: " +
                location + "\nTickets Prices: " + 
                "\nBasic: $"+ tickets[0].getTicketPrice()+
                                        "\nVIP: $"+ tickets[1].getTicketPrice();

    }
    
     
    
    
public boolean isFull(){
return false;
}

public void incrementCapacity(){}
}
