/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

public final class ct
extends ce {
    private static boolean f = true;

    public static void b(int n2, int n3) {
        switch (n2) {
            case 2: {
                n3 = 52;
                break;
            }
            case 5: {
                n3 = 54;
                break;
            }
            case 8: {
                n3 = 53;
            }
        }
        switch (n3) {
            case -6: 
            case 53: {
                if (f) {
                    au.a().a();
                    return;
                }
                ed.d = (byte)2;
                return;
            }
            case 52: {
                f = !f;
                return;
            }
            case 54: {
                f = !f;
                return;
            }
            case -7: {
                ed.d = (byte)2;
            }
        }
    }

    public static void b(dd dd2, int n2) {
        ey.f(dd2, rpg.f.a, rpg.a.b - 110 >> 1, 160, 110);
        dd2.a(15723216);
        dd2.d(rpg.f.a, rpg.a.b - 110 >> 1, 159, 109);
        dd2.a(3550755);
        ah.a(dd2, rpg.f.a + 10, (rpg.a.b - 110 >> 1) + 10, 150, 1, rpg.e.a.a(4));
        n2 = (rpg.a.b - 110 >> 1) + 110 - 30;
        dd2.a(0x660000);
        if (f) {
            dd2.a(rpg.a.c - 50 - 25, n2, 50, 20);
            dd2.a(0xFFFFFF);
            ah.a(dd2, rpg.a.c - 50, n2 + 4, rpg.e.a.a(0), 0, 1);
            dd2.a(0);
            ah.a(dd2, rpg.a.c + 50, n2 + 4, rpg.e.a.a(1), 0, 1);
            return;
        }
        dd2.a(rpg.a.c + 25, n2, 50, 20);
        dd2.a(0);
        ah.a(dd2, rpg.a.c - 50, n2 + 4, rpg.e.a.a(0), 0, 1);
        dd2.a(0xFFFFFF);
        ah.a(dd2, rpg.a.c + 50, n2 + 4, rpg.e.a.a(1), 0, 1);
    }
}

