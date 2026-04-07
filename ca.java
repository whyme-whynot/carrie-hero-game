/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ca
extends u {
    private static boolean b;
    private static int c;
    public static cw[] a;
    private cw a;
    private int d = 0;

    public ca(ch ch2) {
        a = new cw[2];
        for (int i2 = 0; i2 < a.length; ++i2) {
            ca.a[i2] = cw.a("/lottery" + i2 + ".png");
        }
    }

    public final void a() {
        byte[] byArray = e.a.a(1);
        byte[] byArray2 = e.a.a(0);
        ca ca2 = this;
        super.a(byArray2, byArray);
    }

    public final void b() {
        super.b();
    }

    public final void a(byte[] byArray, byte[] byArray2) {
        super.a(byArray, byArray2);
    }

    public final void a(int n2, int n3) {
        super.a(n2, n3);
        if (n2 == 0) {
            b = false;
            return;
        }
        b = true;
    }

    public final void a(dd dd2) {
        super.a(dd2);
        dd2.a(3550755);
        if (b) {
            if (c == 0) {
                int n2 = a[1].a() - a[0].a() >> 1;
                int n3 = 160 - a[0].a() * 3 - n2 * 4 >> 1;
                ah.a(dd2, f.a + 10, (rpg.a.b - ab.a >> 1) + 10, 150, 1, e.a.a(9));
                for (int i2 = 0; i2 < 3; ++i2) {
                    dd2.a(a[0], f.a + n3 + i2 * (a[0].a() + n2 * 2), (rpg.a.b - ab.a >> 1) + 65, 0);
                }
                dd2.a(a[1], f.a + n3 - n2 + this.d * a[1].a(), (rpg.a.b - ab.a >> 1) + 65 - n2, 0);
                return;
            }
            ah.a(dd2, rpg.a.a >> 1, (rpg.a.b - ab.a >> 1) + 5 + 10, e.a.a(5), 0, 1);
            if (z.a != null) {
                int n4 = ah.a(z.a.a);
                int n5 = ah.a(" x 9".getBytes());
                n5 = rpg.a.a - (n4 + 14 + n5) >> 1;
                dd2.a(0x660000);
                dd2.d(n5 - 5, (rpg.a.b - ab.a >> 1) + 45, n4 + 14 + ah.a("     ".getBytes()) + 2, 20);
                dd2.a(0);
                ah.a(dd2, n5 + 14 + 3, (rpg.a.b - ab.a >> 1) + 48, z.a.a, 0, 4);
                z.a.a(dd2, n5, (rpg.a.b - ab.a >> 1) + 48, true, false);
                ah.a(dd2, n5 + n4 + 14 + ah.a(" ".getBytes()), (rpg.a.b - ab.a >> 1) + 48, (String.valueOf('x') + " " + String.valueOf(z.a)).getBytes(), 0, 4);
            } else {
                dd2.a(0x660000);
                dd2.d((rpg.a.a >> 1) - 35 - 5, (rpg.a.b - ab.a >> 1) + 45, 78, 20);
                dd2.a(0);
                ah.a(dd2, (rpg.a.a >> 1) + 5, (rpg.a.b - ab.a >> 1) + 48, String.valueOf(z.b * z.a).getBytes(), 0, 1);
                ah.a(dd2, (rpg.a.a >> 1) + 30, (rpg.a.b - ab.a >> 1) + 48, e.a.a(10), 0, 1);
                if (this.a == null) {
                    this.a = cw.a("/gold.png");
                }
                dd2.a(this.a, (rpg.a.a >> 1) - 35, (rpg.a.b - ab.a >> 1) + 48, 0);
            }
            byte[] byArray = null;
            byte[] byArray2 = e.a.a(2);
            ca ca2 = this;
            super.a(byArray2, byArray);
            boolean bl2 = ab.a;
            int n6 = (rpg.a.b - 110 >> 1) + 110 - 30;
            dd2.a(0x660000);
            if (bl2) {
                dd2.a(rpg.a.c - 25, n6, 50, 20);
                dd2.a(0xFFFFFF);
                ah.a(dd2, rpg.a.c, n6 + 4, e.a.a(2), 0, 1);
            }
            return;
        }
        ah.a(dd2, f.a + 10, (rpg.a.b - ab.a >> 1) + 10, 150, 1, e.a.a(8));
        byte[] byArray = null;
        byte[] byArray3 = e.a.a(2);
        ca ca3 = this;
        super.a(byArray3, byArray);
        ab.a(dd2, ab.a);
    }

    public final int a(long l2) {
        return super.a(l2);
    }

    public final void b(int n2, int n3) {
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
            case 52: {
                --this.d;
                if (this.d >= 0) break;
                this.d = 2;
                return;
            }
            case 54: {
                ++this.d;
                if (this.d <= 2) break;
                this.d = 0;
                return;
            }
            case 53: {
                if (c == 0) {
                    c = 1;
                    return;
                }
                ax.a();
                ed.d = (byte)2;
                return;
            }
            case -6: {
                if (c != 1 && b) break;
                ax.a();
                ed.d = (byte)2;
            }
        }
    }

    static {
        (new int[1])[0] = 100;
    }
}

