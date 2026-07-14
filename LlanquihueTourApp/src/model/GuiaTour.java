package model;

public class GuiaTour implements registrable {

    private String nombre;
    private String idioma;
    private int exp;

    public GuiaTour(String nombre, String idioma, int exp) {
        this.nombre = nombre;
        this.idioma = idioma;
        this.exp = exp;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Guía: " + nombre);
        System.out.println("Idioma: " + idioma);
        System.out.println("Experiencia: " + exp + " años");
    }
}
