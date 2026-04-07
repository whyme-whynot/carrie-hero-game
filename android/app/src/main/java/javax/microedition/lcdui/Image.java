package javax.microedition.lcdui;

/**
 * J2ME Image stub for Android porting.
 * Phase 2: Will wrap android.graphics.Bitmap.
 */
public class Image {

    private int width;
    private int height;
    private boolean mutable;

    private Image(int width, int height, boolean mutable) {
        this.width = width;
        this.height = height;
        this.mutable = mutable;
    }

    public static Image createImage(int width, int height) {
        // Phase 2: Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        return new Image(width, height, true);
    }

    public static Image createImage(String name) {
        // Phase 2: BitmapFactory.decodeStream(AssetManager.open(name))
        return new Image(0, 0, false);
    }

    public static Image createImage(byte[] imageData, int imageOffset, int imageLength) {
        // Phase 2: BitmapFactory.decodeByteArray(...)
        return new Image(0, 0, false);
    }

    public static Image createImage(int[] rgb, int width, int height, boolean processAlpha) {
        // Phase 2: Bitmap.createBitmap(rgb, width, height, Bitmap.Config.ARGB_8888)
        return new Image(width, height, false);
    }

    public static Image createImage(Image source, int x, int y, int width, int height, int transform) {
        // Phase 2: Bitmap.createBitmap with sub-region + transform
        return new Image(width, height, false);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isMutable() {
        return mutable;
    }

    public Graphics getGraphics() {
        // Phase 2: return Graphics wrapping a Canvas for this mutable bitmap
        return new Graphics();
    }

    public void getRGB(int[] rgbData, int offset, int scanlength, int x, int y, int width, int height) {
        // Phase 2: Bitmap.getPixels(...)
    }
}
