package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

public class Camera {
    private double x = 0;

    public double calculerEcranX(double xMonde) {
        return xMonde - x;
    }

    public double getX() {
        return x;
    }
}