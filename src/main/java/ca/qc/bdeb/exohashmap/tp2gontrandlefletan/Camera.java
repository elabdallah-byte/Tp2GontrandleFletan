package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

public class Camera {
    private double x = 0;

    public double calculerEcranX(double xMonde) {
        return xMonde - x;
    }

    public double getX() {
        return x;
    }

    // La caméra avance avec Gontrand, ne recule jamais, et s'arrête à la fin du niveau
    public void suivre(double xGontrand, double largeurNiveau) {
        double limite = MainJavaFx.WIDTH / 5.0;

        if (xGontrand - x > limite) {
            x = xGontrand - limite;
        }

        if (x > largeurNiveau - MainJavaFx.WIDTH) {
            x = largeurNiveau - MainJavaFx.WIDTH;
        }
    }

    // Vrai si l'objet est au moins en partie dans l'écran
    public boolean estVisible(ObjetDuJeu objet) {
        return objet.getDroite() > x && objet.getGauche() < x + MainJavaFx.WIDTH;
    }
}