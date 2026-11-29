package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

/**
 * Un niveau du jeu : son numéro, sa largeur et le rythme
 * auquel les groupes de poissons ennemis apparaissent.
 */
public class Niveau {

    public static final int NB_ECRANS = 8;

    private final int numero;

    public Niveau(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    // Largeur totale du niveau, en pixels
    public double getLargeur() {
        return NB_ECRANS * MainJavaFx.WIDTH;
    }

    // Secondes entre deux groupes de poissons : 0.75 + 1 / racine(niveau)
    // Plus le niveau est élevé, plus les groupes arrivent rapidement
    public double getSecondesEntreGroupes() {
        return 0.75 + 1 / Math.sqrt(numero);
    }
}