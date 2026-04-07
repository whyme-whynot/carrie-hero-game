package javax.microedition.lcdui;

import javax.microedition.midlet.MIDlet;

/**
 * J2ME Display stub for Android porting.
 * Phase 2: Will delegate to Activity.setContentView() / SurfaceView management.
 */
public class Display {

    private static Display instance;

    public static Display getDisplay(MIDlet midlet) {
        if (instance == null) {
            instance = new Display();
        }
        return instance;
    }

    public void setCurrent(Displayable displayable) {
        // Phase 2: will switch the active Android View
    }

    public Displayable getCurrent() {
        // Phase 2: will return the currently shown View wrapper
        return null;
    }
}
