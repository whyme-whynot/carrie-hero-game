/*
 * Decompiled with CFR 0.152.
 */
import rpg.c;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ey
extends o {
    public byte f;
    protected int e = 0;
    protected int f = 0;
    protected int g;
    protected int h;
    protected int i;
    public byte g = 0;
    public static boolean f = true;
    public static byte h = 0;

    public static byte[] a() {
        byte[] byArray = rpg.c.a.a(0);
        if (h == 0) {
            byte[][] byArrayArray = new byte[6][];
            byte[][] byArrayArray2 = byArrayArray;
            byArrayArray[0] = rpg.d.q;
            byArrayArray2[1] = rpg.d.r;
            byte[] byArray2 = rpg.c.a.a(0);
            byArrayArray2[2] = ("" + byArray2[0]).getBytes();
            byArrayArray2[3] = ("" + byArray2[1]).getBytes();
            byArrayArray2[4] = ("" + byArray2[0] / byArray2[1]).getBytes();
            byArrayArray2[5] = null;
            return ci.a(byArrayArray2, rpg.d.d);
        }
        if (h < byArray[1]) {
            byte[][] byArrayArray = new byte[8][];
            byte[][] byArrayArray3 = byArrayArray;
            byArrayArray[0] = rpg.d.q;
            byArrayArray3[1] = rpg.d.r;
            byte[] byArray3 = rpg.c.a.a(0);
            byArrayArray3[2] = ("" + byArray3[0]).getBytes();
            byArrayArray3[3] = ("" + byArray3[1]).getBytes();
            byArrayArray3[4] = ("" + byArray3[0] / byArray3[1]).getBytes();
            byArrayArray3[5] = ("" + h).getBytes();
            byArrayArray3[6] = ("" + (byArray[1] - h)).getBytes();
            byArrayArray3[7] = null;
            return ci.a(byArrayArray3, rpg.d.c);
        }
        return null;
    }

    public ey(o o2, int n2, int n3, int n4, byte by2) {
        super(o2, (byte)n2, (byte)n3, (byte)n4);
        this.f = by2;
    }

    public final byte a() {
        return this.a;
    }

    public static void f(dd dd2, int n2, int n3, int n4, int n5) {
        dd2.b(n2 - 1, n3 - 1, n4 + 2, n5 + 2);
        int n6 = n4 / 20 + 1;
        int n7 = n5 / 20 + 1;
        for (int i2 = 0; i2 < n6; ++i2) {
            for (int i3 = 0; i3 < n7; ++i3) {
                dd2.a(rpg.e.v, n2 + i2 * 20, n3 + i3 * 20, 20);
            }
        }
        dd2.a(15723216);
        dd2.d(n2, n3, n4 - 1, n5 - 1);
        dd2.a(3550755);
        dd2.d(n2 - 1, n3 - 1, n4 + 1, n5 + 1);
    }
}

