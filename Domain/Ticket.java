package Domain;//indica a que capa del modelo pertenece 
import java.io.Serializable;//importa la interfaz para que el objeto se guarde en archivos

public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;//mantiene la integridad del objeto al cargarce a un archivo 

    // Attributes from your diagram
    private int id;
    private Event event;
    private Customer customer;
    private double price;
    private String seatNumber;//hago el encapsulamiento pertinente 

    // Constructor matching your class design
    public Ticket(int id, Event event, Customer customer, double price, String seatNumber) {
        this.id = id;
        this.event = event;
        this.customer = customer;
        this.price = price;
        this.seatNumber = seatNumber;//creo el objeto ticket 
    }

    // Method from your diagram
    public void printTicket() {
        System.out.println("TICKET");
        System.out.println("ID: " + id);
        System.out.println("Event: " + event.getName());
        System.out.println("Customer: " + customer.getName());
        System.out.println("Seat: " + seatNumber);
        System.out.println("Price: $" + price);//mi metodo para imprimir un tikete 
    }

    // GETTERS
    public int getId() { return id; }
    public Event getEvent() { return event; }
    public Customer getCustomer() { return customer; }
    public double getPrice() { return price; }
    public String getSeatNumber() { return seatNumber; }//para accer seguros.
}
