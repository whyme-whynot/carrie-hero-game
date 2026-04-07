/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class ea
extends q {
    protected static final byte[] a = new byte[]{2, 0, -1, 6, 1, 7, 3};
    protected static byte[] b;
    protected static byte[][] a;
    protected static int[] d;
    protected static int[] e;
    protected int e;
    protected int f;
    protected boolean e = false;
    protected boolean f = false;
    protected static boolean g;

    public ea(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, (byte)3, by4);
        ((o)this).e = 0;
        this.e = 0;
        this.f = 1;
        this.f = false;
        this.e = false;
        ((o)this).b = true;
    }

    /*
     * WARNING - void declaration
     */
    protected final void a(dd dd2, byte by2, ba ba2, boolean bl2, boolean bl3) {
        void var5_10;
        int n2;
        int byArray;
        int n3;
        int n4;
        int bx2;
        this.a(dd2, false, true, true, false);
        int n5 = ((o)this).b + 66;
        o.a(dd2, ((o)this).a, n5, 16);
        this.a(dd2, ((o)this).a, n5 + 2, ba2, false, true);
        int n8 = ((o)this).a + 19;
        n5 = ((o)this).b + 24;
        for (bx2 = 0; bx2 < 6; bx2 = (byte)(bx2 + 1)) {
            n4 = bx2 / 3;
            this.a(dd2, (byte)bx2, n8 + n3 * 15, n5 + n4 * 15 + ((n3 = bx2 % 3) == 1 ? -7 : 0));
        }
        this.a(dd2, (byte)6, n8 + 15, n5 + 30 - 7);
        n4 = by2;
        n3 = ((o)this).b + 17;
        n5 = ((o)this).a + 19 + 56;
        dd dd3 = dd2;
        ea ea2 = this;
        dd3.a(0xAAA27A);
        o.c(dd3, n5 - 7, n3 - 2, 73, 48);
        dd3.a(15723216);
        o.c(dd3, n5 - 6, n3 - 1, 71, 46);
        dd3.a(0xAAA27A);
        dd3.d(n5 - 7 + 5, n3 - 2, 62, 47);
        for (bx2 = 0; bx2 < 3; ++bx2) {
            for (byArray = 0; byArray < 4; ++byArray) {
                o.c(dd3, n5 + byArray * 15, n3 + bx2 * 15, 14, 14);
            }
        }
        dd3.a(3550755);
        for (bx2 = 0; bx2 < 4; ++bx2) {
            for (byArray = 0; byArray < 3; ++byArray) {
                dd3.a(n5 + 1 + bx2 * 15, n3 + 1 + byArray * 15, 12, 12);
            }
        }
        if (a[n4] != null) {
            byte[] byArray2 = a[n4];
            n4 = byArray2.length;
            ea2.f = n4 / 12 + 1;
            block5: for (int i2 = 0; i2 < 3; ++i2) {
                for (int i3 = 0; i3 < 4; ++i3) {
                    bx2 = i3 + (i2 << 2);
                    if ((bx2 += ea2.e * 12) >= n4) continue block5;
                    bx bx3 = (bx)ed.a().a(byArray2[bx2]);
                    if (bx3 == null) continue;
                    n2 = n5 + i3 * 15;
                    int n6 = n3 + i2 * 15;
                    bx3.a(dd3, n2, n6);
                }
            }
            if (ea2.f > 1) {
                ea2.e(dd3, 0xAAA27A, n5 - 6, n3 + 21);
                ea2.f(dd3, 0xAAA27A, n5 + 73 - 11, n3 + 21);
            }
        }
        n3 = var5_10;
        n5 = bl2 ? 1 : 0;
        dd3 = dd2;
        ea2 = this;
        n4 = ((o)ea2).a + 2;
        int n10 = 2 + (rpg.a.a >> 1);
        int n7 = ((o)ea2).b + 100;
        dd3.b(((o)ea2).a, ((o)ea2).b, 160, 174);
        dd3.a(3550755);
        dd3.a(n4 + 60, n7 - 1, 18, 68);
        dd3.a(n10 + 50, n7 - 1, 18, 68);
        dd3.a(rpg.e.l[2], n4, n7, 20);
        dd3.a(rpg.e.l[4], n4, n7 + 25, 20);
        dd3.a(rpg.e.l[5], n4, n7 + 50, 20);
        dd3.a(rpg.e.l[3], n10, n7, 20);
        dd3.a(rpg.e.l[6], n10, n7 + 25, 20);
        dd3.a(rpg.e.l[7], n10, n7 + 50, 20);
        for (n2 = 0; n2 < 3; n2 = (int)((byte)(n2 + 1))) {
            ea2.a(dd3, n2, n4 + 60 + 18, n7 + n2 * 25 + 5, n5 != 0, n3 != 0);
            ea2.a(dd3, n2 + 3, n10 + 50 + 18, n7 + n2 * 25 + 5, n5 != 0, n3 != 0);
        }
    }

    private void a(dd dd2, byte by2, int n2, int n3) {
        if (b == null || b[by2] < 0) {
            int n4 = n2;
            int n5 = n3;
            n3 = by2;
            n2 = n5;
            by2 = (byte)n4;
            dd2.b(by2, n2, 14, 14);
            dd2.a(rpg.e.n, by2 - n3 * 14, n2, 20);
            ce.e(dd2);
            return;
        }
        ba ba2 = ea.a(by2);
        ba2.a(dd2, n2, n3);
        dd2.a(15723216);
        dd2.d(n2, n3, 13, 13);
    }

    private static void a(dd dd2, int n2, int n3, byte by2, int n4, boolean bl2) {
        dd2.a(n4);
        for (n4 = 0; n4 < 3; ++n4) {
            if (by2 == 4) {
                dd2.e(n2 + n4, n3 - n4, n2 + n4, n3 + n4);
                continue;
            }
            dd2.e(n2 + 3 - n4 - 1, n3 - n4, n2 + 3 - n4 - 1, n3 + n4);
        }
    }

    protected final void e(dd dd2, int n2, int n3, int n4) {
        ea.a(dd2, n3, n4, (byte)4, n2, false);
    }

    protected final void f(dd dd2, int n2, int n3, int n4) {
        ea.a(dd2, n3, n4, (byte)3, n2, false);
    }

    private void a(dd dd2, int n2, int n3, int n4, boolean bl2, boolean bl3) {
        int n5 = n2;
        if (n2 == 1 && bl3) {
            n5 = 6;
        }
        o.b(dd2, d[n5], n3 - 26, n4, 8, 0);
        if (bl2) {
            n2 = 0;
            if (e[n5] > 0) {
                n2 = e[n5] - d[n5];
            }
            if (n2 == 0) {
                this.b(dd2, n3 - 24, n4 + 2);
                return;
            }
            if (n2 > 0) {
                ea.g(dd2, n3 - 20, n4 + 3, 0x6666FF);
            } else {
                ea.g(dd2, n3 - 20, n4 + 3, 0xFF0000);
            }
            o.b(dd2, e[n5], n3 - 1, n4, 8, 0);
            return;
        }
        this.b(dd2, n3 - 24, n4 + 2);
    }

    private static void g(dd dd2, int n2, int n3, int n4) {
        int n5;
        dd2.a(3550755);
        for (n5 = 0; n5 < 4; ++n5) {
            dd2.e(n2 - n5, n3 - n5, n2 - n5, n3 + n5);
        }
        dd2.e(n2 - 4, n3 - 3, n2 - 4, n3 + 3);
        dd2.a(n4);
        for (n5 = 0; n5 < 3; ++n5) {
            dd2.e(n2 - 1 - n5, n3 - n5, n2 - 1 - n5, n3 + n5);
        }
    }

    private void b(dd dd2, int n2, int n3) {
        dd2.a(3550755);
        dd2.a(n2, n3, 5, 3);
        dd2.a(0xFFFFFF);
        dd2.e(n2 + 1, n3 + 1, n2 + 3, n3 + 1);
        b.a(dd2, n2 + 12, n3 + 1);
    }

    protected static ba a(byte by2) {
        ba ba2 = null;
        if (b != null && b[by2] >= 0) {
            ba2 = ed.a().a(b[by2]);
        }
        return ba2;
    }

    protected static int[] a() {
        ek ek2 = ed.a;
        int[] nArray = new int[7];
        ek2.i();
        nArray[0] = ek2.f((byte)0);
        nArray[3] = ek2.f((byte)1);
        nArray[1] = ek2.b(false);
        nArray[4] = ek2.b((byte)2);
        nArray[2] = ek2.a;
        nArray[5] = ek2.b((byte)0);
        nArray[6] = ek2.b(true);
        return nArray;
    }

    protected final void a() {
        d = new int[7];
        d = ea.a();
    }

    static {
        g = false;
    }
}

