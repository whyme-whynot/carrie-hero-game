package javax.microedition.lcdui;

/**
 * J2ME Canvas stub for Android porting.
 * Phase 2: Will be replaced by GameSurfaceView (extends SurfaceView)
 *           which calls the game's paint(Graphics) on each frame.
 */
public abstract class Canvas extends Displayable {

    // Key code constants (numeric keypad)
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_STAR = 42;
    public static final int KEY_POUND = 35;

    // Game action constants
    public static final int UP    = 1;
    public static final int DOWN  = 6;
    public static final int LEFT  = 2;
    public static final int RIGHT = 5;
    public static final int FIRE  = 8;
    public static final int GAME_A = 9;
    public static final int GAME_B = 10;
    public static final int GAME_C = 11;
    public static final int GAME_D = 12;

    protected void setFullScreenMode(boolean mode) {
        // Phase 2: handle via window flags in MainActivity
    }

    protected void repaint() {
        // Phase 2: surfaceView.postInvalidate() or trigger render thread
    }

    protected void repaint(int x, int y, int width, int height) {
        // Phase 2: partial repaint (may be ignored for full-frame rendering)
    }

    protected void serviceRepaints() {
        // Phase 2: ensure pending repaints are flushed
    }

    protected int getKeyCode(int gameAction) {
        // Phase 2: map Android KeyEvent to J2ME key codes
        return 0;
    }

    protected int getGameAction(int keyCode) {
        // Phase 2: map key codes to game actions
        return 0;
    }

    // --- Lifecycle callbacks (called by the shim layer) ---

    protected abstract void paint(Graphics g);

    protected void keyPressed(int keyCode) {}

    protected void keyReleased(int keyCode) {}

    protected void keyRepeated(int keyCode) {}

    protected void pointerPressed(int x, int y) {}

    protected void pointerReleased(int x, int y) {}

    protected void pointerDragged(int x, int y) {}

    protected void sizeChanged(int w, int h) {}
}
