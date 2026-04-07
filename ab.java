/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ab {
    private static byte[] a;
    private static byte[] b;
    public static int a;
    public static boolean a;
    int b;

    public void a(byte[] byArray, byte[] byArray2) {
        a = (byte[])(byArray == null ? null : byArray);
        if (byArray2 == null) {
            b = null;
            return;
        }
        b = byArray2;
    }

    public void a(dd dd2) {
        dd dd3 = dd2;
        rpg.a.a(dd3, false);
        dd3.a(e.e, rpg.a.c, rpg.a.d - rpg.a.d / 3, 3);
        ey.f(dd2, f.a, rpg.a.b - a >> 1, 160, a);
        dd2.a(15723216);
        dd2.d(f.a, rpg.a.b - a >> 1, 159, a - 1);
    }

    public static void a(dd dd2, boolean bl2) {
        int n2 = (rpg.a.b - a >> 1) + a - 30;
        dd2.a(0x660000);
        if (bl2) {
            if (a != null) {
                dd2.a(rpg.a.c - 50 - 25, n2, 50, 20);
            }
            dd2.a(0xFFFFFF);
            if (a != null) {
                ah.a(dd2, rpg.a.c - 50, n2 + 4, a, 0, 1);
            }
            dd2.a(0);
            if (b != null) {
                ah.a(dd2, rpg.a.c + 50, n2 + 4, b, 0, 1);
                return;
            }
        } else {
            if (b != null) {
                dd2.a(rpg.a.c + 25, n2, 50, 20);
            }
            dd2.a(0);
            if (a != null) {
                ah.a(dd2, rpg.a.c - 50, n2 + 4, a, 0, 1);
            }
            dd2.a(0xFFFFFF);
            if (b != null) {
                ah.a(dd2, rpg.a.c + 50, n2 + 4, b, 0, 1);
            }
        }
    }

    public void a(int n2) {
        this.b = n2;
    }

    public final int a() {
        return this.b;
    }

    public void a() {
        this.b = 0;
        this.a("OK".getBytes(), null);
    }

    public void b() {
        System.out.print("exit");
    }

    public int a(long l2) {
        if (this.b != 0) {
            return -1;
        }
        return 0;
    }

    public void b(int n2, int n3) {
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
            case 52: 
            case 54: {
                if (b != null && a != null) {
                    a = !a;
                    return;
                }
                if (a != null) {
                    a = true;
                    return;
                }
                if (b == null) break;
                a = false;
            }
        }
    }

    static {
        a = 110;
        a = true;
    }
}

