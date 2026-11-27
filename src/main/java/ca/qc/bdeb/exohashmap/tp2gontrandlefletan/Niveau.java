package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

public class Niveau {

    public static final int NB_ECRANS = 8;

    private int numero;

    public Niveau(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public double getLargeur() {
        return NB_ECRANS * MainJavaFx.WIDTH;
    }


    public double getSecondesEntreGroupes() {
        return 0.75 + 1 / Math.sqrt(numero);
    }
}
