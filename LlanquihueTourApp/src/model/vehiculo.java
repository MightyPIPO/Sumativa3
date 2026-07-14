package model;

public class vehiculo implements registrable {

    private String patente;
    private String marca;

    public vehiculo(String patente, String marca) {
        this.patente = patente;
        this.marca = marca;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Vehículo");
        System.out.println("Patente: " + patente);
        System.out.println("Marca: " + marca);
    }
}
