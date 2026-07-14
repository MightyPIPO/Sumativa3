package data;

import model.model;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {
    private ArrayList<String> lista = new ArrayList<>();
    private void strDatos() {
        try {
            String datos = Files.readString(Path.of("resources/tours.txt"));
            String[] partes = datos.split(";");
            String md1 = partes[0];
            String md2 = partes[1];
            String md3 = partes[2];
            String md4 = partes[3];
            String md5 = partes[4];
            lista.add(md1);
            lista.add(md2);
            lista.add(md3);
            lista.add(md4);
            lista.add(md5);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
   public ArrayList<String> getLista() {
        return lista;
   };
}
