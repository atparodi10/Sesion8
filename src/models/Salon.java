package models;

public class Salon {
    private String numero_salon;
    private int capacidad;
    private boolean proyector;

    public Salon() {
    }

    public String getNumero_salon() {
        return numero_salon;
    }

    public void setNumero_salon(String numero_salon) {
        this.numero_salon = numero_salon;
    }

    public boolean isProyector() {
        return proyector;
    }

    public void setProyector(boolean proyector) {
        this.proyector = proyector;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Salon{" +
                "numero_salon='" + numero_salon + '\'' +
                ", capacidad=" + capacidad +
                ", proyector=" + proyector +
                '}';
    }
}
