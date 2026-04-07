package javax.microedition.lcdui;

/**
 * J2ME Graphics stub for Android porting.
 * Phase 2: Will wrap android.graphics.Canvas + android.graphics.Paint.
 */
public class Graphics {

    // Anchor constants
    public static final int HCENTER = 1;
    public static final int VCENTER = 2;
    public static final int LEFT    = 4;
    public static final int RIGHT   = 8;
    public static final int TOP     = 16;
    public static final int BOTTOM  = 32;
    public static final int BASELINE = 64;

    // Stroke style constants
    public static final int SOLID  = 0;
    public static final int DOTTED = 1;

    // --- Color ---

    public void setColor(int rgb) {
        // Phase 2: paint.setColor(0xFF000000 | rgb)
    }

    public void setColor(int red, int green, int blue) {
        // Phase 2: paint.setColor(Color.rgb(red, green, blue))
    }

    public int getColor() {
        return 0;
    }

    public void setGrayScale(int value) {
        // Phase 2: paint.setColor(Color.rgb(value, value, value))
    }

    public void setAlpha(int alpha) {
        // Phase 2: paint.setAlpha(alpha)
    }

    // --- Clipping ---

    public void setClip(int x, int y, int width, int height) {
        // Phase 2: canvas.clipRect(x, y, x+width, y+height)
    }

    public void clipRect(int x, int y, int width, int height) {
        // Phase 2: canvas.clipRect (intersect)
    }

    public int getClipX() { return 0; }
    public int getClipY() { return 0; }
    public int getClipWidth() { return 0; }
    public int getClipHeight() { return 0; }

    // --- Drawing ---

    public void drawLine(int x1, int y1, int x2, int y2) {
        // Phase 2: canvas.drawLine(...)
    }

    public void fillRect(int x, int y, int width, int height) {
        // Phase 2: canvas.drawRect(...)
    }

    public void drawRect(int x, int y, int width, int height) {
        // Phase 2: canvas.drawRect(...) with stroke style
    }

    public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        // Phase 2: canvas.drawRoundRect(...)
    }

    public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        // Phase 2: canvas.drawRoundRect(...) with stroke
    }

    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        // Phase 2: canvas.drawArc(...)
    }

    public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        // Phase 2: canvas.drawArc(...) with stroke
    }

    public void drawString(String str, int x, int y, int anchor) {
        // Phase 2: canvas.drawText(...)
    }

    public void drawSubstring(String str, int offset, int len, int x, int y, int anchor) {
        // Phase 2: canvas.drawText(str, offset, offset+len, x, y, paint)
    }

    public void drawChar(char character, int x, int y, int anchor) {
        // Phase 2: canvas.drawText(String.valueOf(character), x, y, paint)
    }

    public void drawImage(Image img, int x, int y, int anchor) {
        // Phase 2: canvas.drawBitmap(bitmap, x, y, paint)
    }

    public void drawRegion(Image src, int x_src, int y_src, int width, int height,
                           int transform, int x_dest, int y_dest, int anchor) {
        // Phase 2: canvas.drawBitmap with Matrix transform
    }

    public void drawRGB(int[] rgbData, int offset, int scanlength,
                        int x, int y, int width, int height, boolean processAlpha) {
        // Phase 2: canvas.drawBitmap(rgbData, ...)
    }

    public void copyArea(int x_src, int y_src, int width, int height, int x_dest, int y_dest, int anchor) {
        // Phase 2: Bitmap region copy
    }

    // --- Font ---

    public void setFont(Font font) {
        // Phase 2: configure paint typeface/size
    }

    public Font getFont() {
        return Font.getDefaultFont();
    }

    // --- Stroke ---

    public void setStrokeStyle(int style) {
        // Phase 2: paint.setPathEffect(...)
    }

    public int getStrokeStyle() {
        return SOLID;
    }

    // --- Translation ---

    public void translate(int x, int y) {
        // Phase 2: canvas.translate(x, y)
    }

    public int getTranslateX() { return 0; }
    public int getTranslateY() { return 0; }
}
