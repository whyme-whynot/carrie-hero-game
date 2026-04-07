/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import rpg.RPGHeroEx;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dm {
    public static Display a = null;
    private static dm a = null;
    public static Canvas a = null;

    private dm(Display display) {
        a = display;
    }

    public static int a(int n2) {
        if (a != null) {
            return a.getGameAction(n2);
        }
        return n2;
    }

    public static void a(bj bj2) {
        if (f.a(bj2)) {
            a.setCurrent((Displayable)a);
        }
    }

    public static dm a() {
        if (a == null) {
            a = new dm(Display.getDisplay((MIDlet)RPGHeroEx.a));
            a = new f();
        }
        return a;
    }
}

