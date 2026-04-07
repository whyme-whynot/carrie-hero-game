/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class f
extends Canvas {
    public static bj a = null;
    private static int a = 0;
    private static int b = 0;
    private static int c = 0;
    public static boolean a = false;
    private static byte a = 0;
    private static ex a = null;
    private static boolean b = false;

    public f() {
        this.setFullScreenMode(true);
    }

    protected final void paint(Graphics object) {
        if (!ep.a) {
            int n2 = this.getWidth();
            int n3 = this.getHeight();
            object.setClip(0, 0, n2, n3);
            object.setColor(0);
            object.fillRect(0, 0, n2, n3);
            object.setColor(0xFFFFFF);
            object = new dd((Graphics)object);
            ah.a((dd)object, n2 >> 1, n3 >> 1, d.T, 0, 1);
            return;
        }
        if (a) {
            int n4 = this.getWidth();
            int n5 = this.getHeight();
            object.setClip(0, 0, n4, n5);
            object.setColor(0);
            object.fillRect(0, 0, n4, n5);
            object.setColor(0xFFFFFF);
            if (a < 20) {
                object = new dd((Graphics)object);
                ah.a((dd)object, n4 >> 1, n5 >> 1, d.u, 0, 1);
            }
            byte by2 = a;
            a = (byte)(by2 + 1);
            if (by2 > 30) {
                a = 0;
            }
            return;
        }
        if (dd.a != null) {
            object.drawImage(dd.a, 0, 0, 20);
        }
    }

    protected final void keyPressed(int n2) {
        if (n2 == -12) {
            cc.i();
        }
        if (!ep.a) {
            return;
        }
        if (a) {
            if (this.isShown()) {
                a = false;
                cc.j();
                if (a != null) {
                    a.b();
                }
            }
            return;
        }
        if (n2 == 109) {
            a = 48;
            return;
        }
        if (n2 == 114) {
            a = 49;
            return;
        }
        if (n2 == 116) {
            a = 50;
            return;
        }
        if (n2 == 121) {
            a = 51;
            return;
        }
        if (n2 == 102) {
            a = 52;
            return;
        }
        if (n2 == 103) {
            a = 53;
            return;
        }
        if (n2 == 104) {
            a = 54;
            return;
        }
        if (n2 == 118) {
            a = 55;
            return;
        }
        if (n2 == 98) {
            a = 56;
            return;
        }
        if (n2 == 110) {
            a = 57;
            return;
        }
        if (n2 == 117) {
            a = 42;
            return;
        }
        if (n2 == 106) {
            a = 35;
            return;
        }
        a = n2;
    }

    protected final void keyReleased(int n2) {
        if (n2 == 109) {
            b = 48;
            return;
        }
        if (n2 == 114) {
            b = 49;
            return;
        }
        if (n2 == 116) {
            b = 50;
            return;
        }
        if (n2 == 121) {
            b = 51;
            return;
        }
        if (n2 == 102) {
            b = 52;
            return;
        }
        if (n2 == 103) {
            b = 53;
            return;
        }
        if (n2 == 104) {
            b = 54;
            return;
        }
        if (n2 == 118) {
            b = 55;
            return;
        }
        if (n2 == 98) {
            b = 56;
            return;
        }
        if (n2 == 110) {
            b = 57;
            return;
        }
        if (n2 == 117) {
            b = 42;
            return;
        }
        if (n2 == 106) {
            b = 35;
            return;
        }
        b = n2;
    }

    public static void a() {
        if (a != 0) {
            if (c != 0) {
                if (a != null) {
                    a.a(1, c);
                }
                c = 0;
            }
            c = a;
            if (a != null) {
                a.a(0, a);
            }
            a = 0;
        }
        if (b != 0) {
            if (c != 0) {
                if (a != null) {
                    a.a(1, c);
                }
                c = 0;
            }
            b = 0;
        }
    }

    protected final void showNotify() {
    }

    protected final void hideNotify() {
        if (!ep.a) {
            return;
        }
        a = true;
        cc.i();
        if (a != null) {
            a.a(1, c);
            c = 0;
            a.a();
        }
    }

    public static boolean a(bj bj2) {
        boolean bl2 = a == null;
        a = bj2;
        return bl2;
    }
}

