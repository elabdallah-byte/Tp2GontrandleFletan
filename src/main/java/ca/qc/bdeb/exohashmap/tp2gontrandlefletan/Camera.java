package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

public class Camera {
        private double x = 0;

        // Convertit un x du monde (dans le niveau) en x sur l'écran
        public double calculerEcranX(double xMonde) {
            return xMonde - x;
        }
    }

