package problemaa;

import java.util.ArrayList;

public class Empresa {

    private ArrayList<Prenda> listaPrendas;
    private ArrayList<Lote> listaLotes;

    public Empresa() {

        listaPrendas = new ArrayList<>();
        listaLotes = new ArrayList<>();
    }

    public void agregarPrenda(Prenda p) {
        listaPrendas.add(p);
    }

    public void agregarLote(Lote l) {
        listaLotes.add(l);
    }

    public void mostrarPrendas() {

        for (Prenda p : listaPrendas) {
            System.out.println(p);
        }
    }

    public void mostrarLotes() {

        for (Lote l : listaLotes) {
            System.out.println(l);
        }
    }
}