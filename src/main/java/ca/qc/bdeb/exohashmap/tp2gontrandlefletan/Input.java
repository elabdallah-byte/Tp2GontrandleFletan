package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.input.KeyCode;

import java.util.HashSet;
import java.util.Set;

public class Input {
    // Touches actuellement enfoncées
    private static final Set<KeyCode> touches = new HashSet<>();
    // Touches enfoncées depuis le dernier update (pour les touches "une seule fois")
    private static final Set<KeyCode> nouvellesTouches = new HashSet<>();

    public static boolean isKeyPressed(KeyCode code) {
        return touches.contains(code);
    }

    // Vrai une seule fois par appui : remove() retourne true si la touche était dans l'ensemble
    public static boolean isKeyJustPressed(KeyCode code) {
        return nouvellesTouches.remove(code);
    }

    public static void setKeyPressed(KeyCode code, boolean appuie) {
        if (appuie) {
            // add() retourne false si la touche était déjà enfoncée (touche maintenue)
            if (touches.add(code)) {
                nouvellesTouches.add(code);
            }
        } else {
            touches.remove(code);
        }
    }

    public static void reinitialiser() {
        touches.clear();
        nouvellesTouches.clear();
    }
}