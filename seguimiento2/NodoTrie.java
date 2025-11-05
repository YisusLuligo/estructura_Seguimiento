package co.edu.uniquindio.genericos.genericos.seguimiento2;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NodoTrie {
    private final Map<Character, NodoTrie> hijos;
    private boolean FinDePalabra;
    private String palabraCompleta;
    private final List<String> idsDeCancion;


    public NodoTrie() {
        this.hijos = new HashMap<Character, NodoTrie>();
        this.FinDePalabra = false;
        this.palabraCompleta = null;
        this.idsDeCancion = new ArrayList<String>();
    }




    //-----------------------------------------------------

    public Map<Character, NodoTrie> getHijos() {
        return hijos;
    }

    public boolean esFinDePalabra() {
        return !this.idsDeCancion.isEmpty();
    }

    public void setEsFinDePalabra(boolean esFinDePalabra) {
        this.FinDePalabra = esFinDePalabra;
    }

    public String getPalabraCompleta() {
        return palabraCompleta;
    }

    public void setPalabraCompleta(String palabraCompleta) {
        this.palabraCompleta = palabraCompleta;
    }

    public List<String> getIdsDeCancion() {
        return idsDeCancion;
    }
}
