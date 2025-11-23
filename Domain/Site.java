package Domain;//organizacion empezando por domain donde estan las clases modelo
import java.io.Serializable;//aqui esta la clase serializable 
import java.util.List;//estructura donde yo guardo listas dinamicas

public class Site implements Serializable {//declaro la clase e implemento, serializable osea puedo guardar en archivos
    private static final long serialVersionUID = 1L;//identifico  y garantizo la unica vercion de serailizacion y garantizo que un archivo coincida con la vercion de la clase

    private String name;
    private String location;
    private int maxCapacity;
    private List<String> availableHours;
    private List<String> amenities;
    private String contactPerson;//declaro los atrivutos privados que prertenece a encapsulamiento

    public Site(String name, String location, int maxCapacity,
                List<String> availableHours, List<String> amenities,
                String contactPerson) {
        this.name = name;
        this.location = location;
        this.maxCapacity = maxCapacity;
        this.availableHours = availableHours;
        this.amenities = amenities;
        this.contactPerson = contactPerson;
    }//es un constructor que inicializa el objeto con sus valores pertenece a abstraccion y encapsulamiento

    public boolean isAvailable() {//verifica la disponivilidad 
        return !availableHours.isEmpty();//regresa true si tiene disponivilidad
    }

    public void bookSlot(String hour) {//reserva una hora su logica es que elimina una hora, y simula reservar un horario de lugar
        availableHours.remove(hour);
    }

    public List<String> getAvailableHours() {
        return availableHours;//no permito modificar la lista directmente al menos que yo quiera.
    }

    // GETTERS Y SETTERS
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getMaxCapacity() { return maxCapacity; }//permite acceder a los valores sin exponerlos 
}
