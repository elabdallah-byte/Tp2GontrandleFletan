package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.input.KeyCode;
import java.util.HashSet;
import java.util.Set;
public class Input {

    private static final Set<KeyCode> touches = new HashSet<>();

    private static final Set<KeyCode> nouvellesTouches = new HashSet<>();
    public static boolean isKeyPressed(KeyCode code){
        return touches.contains(code);

    }
    public static boolean isKeyJustPressed (KeyCode code ){
        return nouvellesTouches.remove(code);
    }
    public static void setKeyPressed(KeyCode code, boolean appuie ){
        if (appuie){
            if (touches.add(code)){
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

