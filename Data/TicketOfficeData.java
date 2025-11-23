package Data;
import java.io.*;
import java.util.List;

import org.w3c.dom.events.Event;

import Domain.TicketOffice;
import Domain.VipCustomer;
public class TicketOfficeData {
    public static void saveSerializet (TicketOffice oficce, String path){
               try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
                out.writeObject(office);
                System.out.println("Error al serializar"+e.getMessage());
                  } catch (IOException e) {
            System.out.println("Error al serializar TicketOffice: " + e.getMessage());
        }
    }
     public static TicketOffice loadSerialized(String path) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))) {

            return (TicketOffice) in.readObject(); // Restaura el sistema completo

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar archivo serializado: " + e.getMessage());
            return null;
        }
    }
     public static void exportEventsToCSV(List<Event> events, String path) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {

            // Encabezados de tabla
            writer.println("ID,Nombre,Fecha,Capacidad Disponible");

            // Recorrer eventos y escribirlos en forma de tabla CSV
            for (Event e : events) {
                writer.println(e.getId() + "," +
                               e.getName() + "," +
                               e.getDate() + "," +
                               e.getRemainingCapacity());
            }

            System.out.println(" Eventos exportados a CSV correctamente.");

        } catch (IOException e) {
            System.out.println("Error al exportar eventos a CSV: " + e.getMessage());
        }
    }
    public static void exportCustomersToCSV(List<Customer> customers, String path) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {

            writer.println("ID,Nombre,Email,Tipo");

            for (Customer c : customers) {
                String type = (c instanceof VipCustomer) ? "VIP" : "Regular";
                writer.println(c.getId() + "," + c.getName() + "," + c.getEmail() + "," + type);
            }

            System.out.println("Clientes exportados a CSV correctamente.");

        } catch (IOException e) {
            System.out.println(" Error al exportar clientes a CSV: " + e.getMessage());
        }
    }
}

 

    

