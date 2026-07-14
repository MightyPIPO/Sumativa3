package model;

public class model {
    private String tour;
    private String producto;
    private String ruta;


    public String getRuta() {
        return ruta;
    }

    public void setTour(String newTour) {
        this.tour = newTour;
    }

    public model(String producto) {
        this.producto = producto;
    }
    @Override
    public String toString() {
        return "Producto: "+producto;
    }
}
