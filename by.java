/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 */
import javax.microedition.lcdui.Font;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class by {
    private Font a = null;
    private static final by a = new by(Font.getDefaultFont());

    private by(Font font) {
        this.a = font;
    }

    public static by a() {
        return a;
    }

    public final int a(String string, int n2, int n3) {
        return this.a.substringWidth(string, 0, n3);
    }
}

