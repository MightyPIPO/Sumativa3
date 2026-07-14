package data;

import java.util.ArrayList;
import model.GuiaTour;
import model.registrable;
import model.vehiculo;

public class GestorEntidades {
    private ArrayList<registrable> entidades;
    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void addEntidad(registrable r) {
        entidades.add(r);
    }

    public void mostrarEntidades() {
        for (registrable r : entidades) {
            r.mostrarResumen();
            if (r instanceof GuiaTour) {
                System.out.println("Tipo detectado: Guía Turístico");
            }
            else if (r instanceof vehiculo) {
                System.out.println("Tipo detectado: Vehículo");
            }

            System.out.println("------------------------");
        }
    }
}