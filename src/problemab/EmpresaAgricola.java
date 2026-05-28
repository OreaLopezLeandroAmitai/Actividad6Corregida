package problemab;

import java.util.ArrayList;

public class EmpresaAgricola {

    private ArrayList<Fruta> listaFrutas;

    public EmpresaAgricola() {
        listaFrutas = new ArrayList<>();
    }

    public void agregarFruta(Fruta f) {
        listaFrutas.add(f);
    }

    public void mostrarFrutas() {

        for (Fruta f : listaFrutas) {
            System.out.println(f);
        }
    }
}