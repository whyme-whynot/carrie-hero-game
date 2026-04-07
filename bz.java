/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class bz
extends q {
    protected cx a;
    protected byte[] a = new cx("/t/n");
    protected byte f = 0;

    public bz(o o2) {
        super(o2, (byte)28, (byte)4, (byte)7);
        this.b = rpg.a.b < 240 ? rpg.a.b - 174 - 33 >> 1 : this.b;
        this.b = this.b < 0 ? 0 : this.b;
    }

    protected boolean a(ba ba2) {
        return true;
    }

    protected final void a(dd dd2, bt bt2) {
        int n2 = ((o)this).a + 40;
        int n3 = this.b + 17;
        dd2.a(15723216);
        o.c(dd2, n2 - 1, n3 - 1, 106, 61);
        for (int i2 = 0; i2 < 28; ++i2) {
            ba ba2 = bt2.a(i2);
            int n4 = i2 / 7;
            int n5 = i2 - n4 * 7;
            n5 = n2 + n5 * 15;
            n4 = n3 + n4 * 15;
            if (ba2 != null) {
                boolean bl2 = this.a(ba2);
                if (!bl2) {
                    dd2.b(127);
                }
                ba2.a(dd2, n5, n4);
                if (!bl2) {
                    dd2.b(255);
                }
                if (ba2.c > 1) {
                    o.b(dd2, ba2.c, n5 + 14 - 1, n4 + 14 - 7, 8, 0);
                }
                if (!ba2.c()) continue;
                dd2.a(0xFF0000);
                dd2.d(n5, n4, 13, 13);
                continue;
            }
            dd2.a(0);
            o.c(dd2, n5, n4, 14, 14);
        }
    }

    protected final void b(dd dd2) {
        int n2 = ((o)this).a / 7;
        int n3 = ((o)this).a % 7;
        n3 = ((o)this).a + 40 + n3 * 15;
        n2 = this.b + 17 + n2 * 15;
        bz.b(dd2, n3, n2);
    }

    protected static void b(dd dd2, int n2, int n3) {
        dd2.a(0x660000);
        dd2.d(n2, n3 - 1, 13, 15);
        dd2.e(n2 - 1, n3, n2 - 1, n3 + 14 - 1);
        dd2.e(n2 + 14, n3, n2 + 14, n3 + 14 - 1);
        dd2.a(0xFF0000);
        dd2.e(n2, n3 + 1, n2, n3 + 14 - 1 - 1);
        dd2.e(n2 + 14 - 1, n3 + 1, n2 + 14 - 1, n3 + 14 - 1 - 1);
        dd2.e(n2 + 1, n3, n2 + 14 - 2, n3);
        dd2.e(n2 + 1, n3 + 14 - 1, n2 + 14 - 2, n3 + 14 - 1);
    }

    protected final void a(dd dd2, byte n2, byte by2, boolean bl2) {
        int n3 = this.b + 16;
        byte[] byArray = new byte[1];
        byte[] byArray2 = byArray;
        byArray[0] = 65;
        for (int i2 = 0; i2 < n2; ++i2) {
            dd2.a(i2 == by2 ? (bl2 ? 0xFF0000 : 15723216) : 3550755);
            int n4 = n3 + i2 * 10 + 3;
            dd2.a(((o)this).a + 20, n4, 11, 12);
            dd2.e(((o)this).a + 11 + 20, n4 + 1, ((o)this).a + 11 + 20, n4 + 9 - 2);
            dd2.a(!bl2 && i2 == by2 ? 3550755 : 0xFFFFFF);
            ah.a(dd2, ((o)this).a + 2 + 20, n4 - 2, byArray2, 0);
            byArray2[0] = (byte)(byArray2[0] + 1);
        }
    }

    static void a(dd dd2, int n2, int n3, byte[] byArray, int n4) {
        int n5 = 3 + n4 * 15;
        dd2.b(n2 + 10, n3 + (n5 + 174 >> 1), 140, n5);
        o.b(dd2, n2 + 10, n3 + (n5 + 174 >> 1), 140, n5);
        dd2.a(0);
        dd2.d(n2 + 10, n3 + (n5 + 174 >> 1), 139, n5 - 1);
        dd2.a(0xFFFFFF);
        dd2.d(n2 + 10 + 1, n3 + (n5 + 174 >> 1) + 1, 137, n5 - 3);
        dd2.a(0);
        if (n4 < 2) {
            ah.a(dd2, n2 + 80, n3 + (n5 + 174 >> 1) + 2, byArray, 0, 1);
            return;
        }
        ah.a(dd2, n2 + 10 + 5, n3 + (n5 + 174 >> 1) + 2, byArray, 0, 4);
    }
}

