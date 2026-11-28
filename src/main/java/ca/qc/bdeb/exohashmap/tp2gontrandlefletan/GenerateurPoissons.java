package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import java.util.ArrayList;

public class GenerateurPoissons {
    private double tempsDepuisGroupe = 0;

    public void update(double deltaTemps, Niveau niveau, double xApparition,
                       ArrayList<PoissonEnnemi> poissons) {
        tempsDepuisGroupe += deltaTemps;

        if (tempsDepuisGroupe >= niveau.getSecondesEntreGroupes()) {
            tempsDepuisGroupe = 0;

            // Entre 1 et 5 poissons par groupe
            int nombre = 1 + (int) (Math.random() * 5);
            for (int i = 0; i < nombre; i++) {
                poissons.add(new PoissonEnnemi(xApparition, niveau.getNumero()));
            }
        }
    }
}