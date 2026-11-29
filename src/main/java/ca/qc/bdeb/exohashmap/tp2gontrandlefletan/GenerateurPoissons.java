package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import java.util.ArrayList;

// Fait apparaître des petits groupes de poissons ennemis à intervalles réguliers
public class GenerateurPoissons {
    // Temps écoulé depuis l'apparition du dernier groupe
    private double tempsDepuisGroupe = 0;

    // Appelé à chaque image. Quand le délai du niveau est écoulé,
    // un nouveau groupe est ajouté à la liste des poissons.
    public void update(double deltaTemps, Niveau niveau, double xApparition,
                       ArrayList<PoissonEnnemi> poissons) {
        tempsDepuisGroupe += deltaTemps;

        if (tempsDepuisGroupe >= niveau.getSecondesEntreGroupes()) {
            tempsDepuisGroupe = 0;

            // Entre 1 et 5 poissons par groupe, tous à la même position x
            int nombre = 1 + (int) (Math.random() * 5);
            for (int i = 0; i < nombre; i++) {
                poissons.add(new PoissonEnnemi(xApparition, niveau.getNumero()));
            }
        }
    }
}