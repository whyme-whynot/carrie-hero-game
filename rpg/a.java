/*
 * Decompiled with CFR 0.152.
 */
package rpg;

import rpg.c;
import rpg.d;
import rpg.e;
import rpg.h;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class a
extends bj
implements Runnable,
d {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    private static byte b;
    public static boolean a;
    protected byte a = (byte)-1;
    public static dd a;
    public static int f;

    public abstract void a();

    public abstract void b();

    public a() {
        a = dm.a.getWidth();
        b = dm.a.getHeight();
        c = a >> 1;
        d = b >> 1;
    }

    public static void a(dd dd2) {
        dd2.b(0, 0, a, b);
    }

    public static void a(dd dd2, int n2) {
        dd2.b(0, 0, a, b);
        dd2.a(n2);
        dd2.a(0, 0, a, b);
    }

    public static void c() {
        if ((b = (byte)(b + 5)) < 0 || b > 100) {
            b = (byte)100;
        }
    }

    protected static void b(dd dd2) {
        int n2 = d;
        dd2.b(255);
        if (e == 3) {
            rpg.a.a(dd2, 0);
            dd2.a(14663551);
            ah.a(dd2, c - 48, n2 - 18, rpg.e.b.a(1), 0);
            dd2.e(c - 50, n2, c + 48, n2);
            dd2.a(c - 51, n2 + 1, 2, 2);
            dd2.a(c + 48, n2 + 1, 2, 2);
            dd2.a(10452799);
            dd2.e(c - 50, n2 + 5, c + 48, n2 + 5);
            dd2.a(c - 51, n2 + 3, 2, 2);
            dd2.a(c + 48, n2 + 3, 2, 2);
        }
        if (e > 3) {
            dd2.b(0, 0, a, b);
            dd2.a(0);
            dd2.a(c + 5, n2 - 16, 18, 10);
            dd2.a(14663551);
            ah.a(dd2, c + 5, n2 - 16, "...".substring(0, 3).getBytes(), 1);
            dd2.a(14655295);
            dd2.a(c - 48, n2 + 2, 95 * b / 100, 1);
            dd2.a(0xFFFF7F);
            dd2.a(c - 48, n2 + 3, 95 * b / 100, 1);
        } else if (e < 3) {
            dd2.a(0);
            int n3 = (b + 11) / 12;
            for (int i2 = 0; i2 < n3; ++i2) {
                dd2.a(0, i2 * 12 + (e << 2), a, 4);
            }
        }
        e = e < 100 ? ++e : 4;
        dd2.a(0xFFFFFF);
        byte[] byArray = rpg.e.a.a(15 + f);
        ah.a(dd2, 10, n2 + 10, a - 20, 0, byArray);
    }

    public static final void a(dd dd2, boolean bl2) {
        int n2;
        rpg.a.a(dd2, 10159117);
        dd2.a(0);
        dd2.a(0, 0, a, d);
        int n3 = rpg.e.b.a();
        int n4 = rpg.e.b.b();
        int n5 = a / n3 + 1;
        n4 = b - n4 >> 1;
        for (n2 = 0; n2 < n5; ++n2) {
            dd2.a(rpg.e.b, n2 * n3, n4, 20);
        }
        if (bl2 && b >= 200) {
            n3 = rpg.e.k.a();
            n4 = rpg.e.k.b();
            n5 = a / n3 + 1;
            for (n2 = 0; n2 < n5; ++n2) {
                if (b > 240) {
                    dd2.a(rpg.e.k, n2 * n3, 0, 20);
                    dd2.a(rpg.e.c, n2 * n3, n4, 20);
                }
                dd2.a(rpg.e.k, n2 * n3, b - n4, 20);
            }
        }
    }

    public static void c(dd dd2) {
        rpg.a.a(dd2, false);
        dd2.a(rpg.e.e, c, d - d / 3, 3);
        dd2.a(0xFF0000);
        ah.a(dd2, c, b - 15, h.a, 0, 1);
    }

    protected static void a(boolean bl2) {
        if (bl2) {
            e = 3;
        } else {
            b = 0;
            e = 3;
        }
        rpg.c.a().g();
    }
}

