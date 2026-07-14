package ui;

import data.GestorDatos;
import model.model;
import javax.swing.JOptionPane;
import data.GestorEntidades;
import model.GuiaTour;
import model.vehiculo;

public class ui {
    public static void main(String[] args) {
        GestorDatos datos = new GestorDatos();
        System.out.println(datos.getLista());

        GestorEntidades gestor = new GestorEntidades();
        String nombre = JOptionPane.showInputDialog("Nombre del guía:");
        String idioma = JOptionPane.showInputDialog("Idioma:");
        int experiencia = Integer.parseInt(
                JOptionPane.showInputDialog("Años de experiencia:")
        );
        GuiaTour guia = new GuiaTour(nombre, idioma, experiencia);
        gestor.addEntidad(guia);

        String patente = JOptionPane.showInputDialog("Patente:");
        String marca = JOptionPane.showInputDialog("Marca:");

        vehiculo vehiculo = new vehiculo(patente, marca);
        gestor.addEntidad(vehiculo);

        gestor.mostrarEntidades();

        JOptionPane.showMessageDialog(null,
                "Informacion registrada exitosamente.\n"
                        + "Resumen disponible en consola.");
    }
}
