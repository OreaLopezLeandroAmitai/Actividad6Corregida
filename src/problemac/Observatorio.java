package problemac;

import java.util.ArrayList;

public class Observatorio {

    private ArrayList<CuerpoCeleste> listaCuerpos;

    public Observatorio() {

        listaCuerpos = new ArrayList<>();
    }

    public void agregarCuerpo(
            CuerpoCeleste c) {

        listaCuerpos.add(c);
    }

    public void mostrarCuerpos() {

        for (CuerpoCeleste c : listaCuerpos) {
            System.out.println(c);
        }
    }
}