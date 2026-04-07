/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class o
implements d {
    protected static final int[] a = new int[]{0x660000, 0x3F3F3F, 0x996600, 39168, 39321, 0x990099};
    protected static final int[] b = new int[]{0x990000, 0xFF0000};
    protected o a;
    protected o b;
    protected byte a;
    protected byte b;
    protected byte c;
    protected byte d;
    protected byte e;
    private boolean e;
    boolean a;
    boolean b;
    protected int a;
    protected int b;
    private static cw b = cw.a("/sks/ok.png");
    public static final cw a = cw.a("/sks/back.png");
    public static boolean c = false;
    public static int c = 0;
    protected int d;
    protected boolean d = false;

    public static void a(dd dd2, int n2) {
        int n3 = dd2.a();
        int n4 = dd2.b();
        int n5 = dd2.c();
        int n6 = dd2.d();
        dd2.b(0, 0, rpg.a.a, rpg.a.b);
        try {
            if ((n2 & 1) != 0) {
                dd2.a(b, 0, rpg.a.b, 36);
            }
            if ((n2 & 2) != 0) {
                dd2.a(a, rpg.a.a, rpg.a.b, 40);
            }
            if (c) {
                dd2.a(rpg.e.k, rpg.a.a < 240 ? -32 : 0, rpg.a.b, 36);
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
        dd2.b(n3, n4, n5, n6);
    }

    abstract boolean a(int var1, int var2);

    protected abstract void a(dd var1);

    public o(o o2, byte by2, byte by3, byte by4) {
        this.a = o2;
        this.b = null;
        this.e = true;
        this.a = true;
        this.b = false;
        this.b = by2;
        this.d = by3;
        this.c = by4;
        this.a = 0;
        this.a = rpg.a.a - 160 >> 1;
        this.b = rpg.a.b - 174 >> 1;
    }

    public o(o o2, byte by2) {
        this(null, 10, 1, 1);
    }

    void a(byte by2, byte by3) {
        this.c();
    }

    final void c() {
        this.b = null;
        if (ce.a() != null) {
            ce.a();
            ce.e();
        }
        this.d();
    }

    void d() {
        this.a = true;
        if (this.a != null) {
            this.a.d();
        }
    }

    public final void e() {
        while (true) {
            o2.a = true;
            if (o2.b == null) break;
            o o2 = o2.b;
        }
    }

    public final void c(dd dd2) {
        if (rpg.a.a) {
            this.e();
            rpg.a.a = false;
        }
        this.d(dd2);
    }

    final void d(dd dd2) {
        boolean bl2 = false;
        if (this.d >= 0) {
            --this.d;
            if (this.d < 0 && this.b == null) {
                this.a = true;
                boolean bl3 = this.d = !this.d;
            }
        }
        if (this.a) {
            this.a = false;
            this.a(dd2);
            bl2 = true;
        }
        if (this.b == null) {
            if (this.e) {
                if (!bl2) {
                    this.a(dd2);
                }
                this.e = false;
            }
            if (this.b) {
                this.b(dd2);
            }
        } else {
            this.b.d(dd2);
        }
        if (this.b) {
            this.e = (byte)(this.e + 1);
            this.b();
        }
    }

    protected void b() {
        if (this.e >= b.length) {
            this.e = 0;
        }
    }

    protected void b(dd dd2) {
    }

    public final void a(dd dd2, int n2, int n3, int n4, int n5) {
        dd2.a(b[this.e]);
        dd2.d(n2, n3, n4, n5);
    }

    final boolean b(int n2, int n3) {
        if (this.b != null && this.b.a(n2, n3)) {
            return true;
        }
        this.a = true;
        return false;
    }

    protected final boolean c(int n2, int n3) {
        if (n3 == 50 || n2 == 1) {
            this.b((byte)3);
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            this.b((byte)4);
            return true;
        }
        return false;
    }

    protected final boolean d(int n2, int n3) {
        if (n3 == 52 || n2 == 2) {
            this.b((byte)3);
            return true;
        }
        if (n3 == 54 || n2 == 5) {
            this.b((byte)4);
            return true;
        }
        return false;
    }

    protected boolean e(int n2, int n3) {
        if (n3 == 50 || n2 == 1) {
            this.a((byte)3);
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            this.a((byte)4);
            return true;
        }
        return false;
    }

    protected final void a(byte by2) {
        if (by2 == 4) {
            this.a = (byte)(this.a + this.c);
            if (this.a >= this.b) {
                this.a = (byte)(this.a - this.c * this.d);
                if (this.a < 0) {
                    this.a = 0;
                    return;
                }
            }
        } else {
            this.a = (byte)(this.a - this.c);
            if (this.a < 0) {
                this.a = (byte)(this.c * this.d + this.a);
                if (this.a >= this.b) {
                    this.a = (byte)(this.b - 1);
                }
            }
        }
    }

    public static final boolean f(int n2, int n3) {
        return n2 == 8 || n3 == 53 || n2 == -6;
    }

    protected static boolean g(int n2, int n3) {
        return n3 == 0 || n2 == -7;
    }

    protected static boolean h(int n2, int n3) {
        return n2 == 2 || n3 == 52;
    }

    protected static boolean i(int n2, int n3) {
        return n2 == 5 || n3 == 54;
    }

    protected final void f() {
        this.b = true;
        this.e = 0;
    }

    protected final void b(byte by2) {
        if (by2 == 4) {
            this.a = (byte)(this.a + 1);
            if (this.a >= this.b) {
                this.a = 0;
                return;
            }
        } else {
            this.a = (byte)(this.a - 1);
            if (this.a < 0) {
                this.a = (byte)(this.b - 1);
            }
        }
    }

    protected static final void b(dd dd2, int n2, int n3, int n4, int n5) {
        n4 = n4 / 20 + 1;
        n5 = n5 / 20 + 1;
        for (int i2 = 0; i2 < n4; ++i2) {
            for (int i3 = 0; i3 < n5; ++i3) {
                dd2.a(rpg.e.v, n2 + i2 * 20, n3 + i3 * 20, 20);
            }
        }
    }

    protected static final void c(dd dd2, int n2, int n3, int n4, int n5) {
        dd2.a(n2 + 1, n3, n4 - 2, n5);
        dd2.d(n2, n3 + 1, n4 - 1, n5 - 3);
    }

    protected static final void a(dd dd2, int n2, int n3, int n4, int n5, int n6, int n7) {
        dd2.a(n7);
        dd2.d(n2, n3 - 1, n4 - 1, n5 - 1);
        dd2.d(n2 - 1, n3, n4 + 1, n5 - 3);
        dd2.a(n6);
        dd2.a(n2, n3, n4, n5 - 2);
    }

    protected final void a(dd dd2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        if (bl3) {
            this.a(dd2, bh.a.a(bh.f), bl4, bl5);
            return;
        }
        this.a(dd2, null, bl4, bl5);
    }

    protected final void a(dd dd2, boolean bl2, boolean bl3, byte[] byArray, boolean bl4) {
        this.a(dd2, null, true, bl4);
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, this.b - 1, byArray, 0, 1);
    }

    protected final void a(dd dd2, byte[] byArray, boolean bl2, boolean bl3) {
        if (rpg.a.a > 120) {
            dd2.b(this.a - 2, this.b - 2, 164, 178);
            dd2.a(0);
            dd2.a(this.a - 2, this.b - 2, 164, 178);
        }
        dd2.b(this.a, this.b, 160, 174);
        if (bl2) {
            o.b(dd2, this.a, this.b + 13, 174, 161);
        }
        dd2.a(3550755);
        dd2.a(this.a, this.b, 160, 13);
        dd2.a(15723216);
        dd2.e(this.a, this.b + 13, this.a + 160, this.b + 13);
        if (byArray != null) {
            dd2.a(14597755);
            ah.a(dd2, rpg.a.c, this.b, byArray, 0, 1);
        }
        if (bl3) {
            o.a(dd2, this.a + 1, this.b + 1, 1, true);
            o.a(dd2, this.a + 160 - 2, this.b + 1, 3, false);
        }
    }

    private static void a(dd dd2, int n2, int n3, int n4, boolean bl2) {
        int n5;
        dd2.a(13682856);
        for (int i2 = 0; i2 < 2; ++i2) {
            n5 = n2 + (bl2 ? i2 : -i2);
            dd2.e(n5, n3 + 2 - i2, n5, n3 + 9 - 3 + i2);
        }
        n5 = bl2 ? n2 + 2 : n2 - 9 + 1;
        dd2.a(n5, n3, 7, 9);
        o.b(dd2, n4, n5 + 1, n3 + 1, 4, 0);
    }

    protected final void a(dd dd2, byte by2, boolean bl2, int n2, boolean bl3) {
        int n3 = this.b + 16;
        int n4 = (rpg.a.a - 105 >> 1) - 12;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n5;
            cw[] cwArray;
            dd dd3;
            dd2.a(i2 == by2 ? (bl2 ? 0xFF0000 : 15723216) : 3550755);
            int n6 = n3 + i2 * 13;
            dd2.a(n4, n6, 11, 11);
            dd2.e(n4 + 11, n6 + 1, n4 + 11, n6 + 11 - 2);
            if (bl3) {
                dd3 = dd2;
                cwArray = rpg.e.b;
                n5 = i2 + (by2 == i2 ? 3 : 0);
            } else {
                dd3 = dd2;
                cwArray = rpg.e.b;
                n5 = by2 == i2 ? 3 : 0;
            }
            dd3.a(cwArray[n5], n4 + 1, n6 + 1, 20);
        }
    }

    protected static void a(dd dd2, int n2, int n3, int n4) {
        dd2.a(15723216);
        dd2.d(n2, n3 - 1, 159, n4 + 1);
        dd2.a(3550755);
        dd2.a(n2, n3, 160, n4);
    }

    protected final void b(dd dd2, int n2, int n3, int n4) {
        int n5 = o.a(n4);
        rpg.a.a(dd2);
        dd2.a(rpg.e.u, n2 - n5, n3, 24);
        o.b(dd2, n4, n2, n3, 8, 0);
    }

    protected static int a(int n2) {
        int n3 = 1;
        do {
            n3 += 4;
        } while ((n2 /= 10) != 0);
        return n3;
    }

    protected static void a(dd dd2, int n2, int n3, int n4, int n5, boolean bl2) {
        dd2.a(n5);
        for (n5 = 0; n5 < 3; ++n5) {
            dd2.e(n2 + n5, n3 - n5, n2 + n5, n3 + n5);
            dd2.e(n2 + n4 - n5 - 1, n3 - n5, n2 + n4 - n5 - 1, n3 + n5);
        }
    }

    protected static void c(dd dd2, int n2, int n3, int n4) {
        for (int i2 = 0; i2 < 3; ++i2) {
            dd2.e(n2 - i2, n3 + i2, n2 + i2, n3 + i2);
            dd2.e(n2 - 2 + i2, n3 + n4 + i2, n2 + 2 - i2, n3 + n4 + i2);
        }
    }

    protected static void a(dd dd2, byte[] byArray, int n2, int n3, int n4) {
        cw cw2 = rpg.e.s;
        int n5 = cw2.a() / 10;
        int n6 = cw2.b();
        for (int i2 = 0; i2 < 9; ++i2) {
            dd2.b(n2 + i2 * n4, n3, n5, n6);
            dd2.a(cw2, n2 + i2 * n4 - byArray[9 - i2 - 1] * n5, n3, 20);
        }
        rpg.a.a(dd2);
    }

    protected static void d(dd dd2, int n2, int n3, int n4, int n5) {
        byte[] byArray = new byte[9];
        cw cw2 = rpg.e.s;
        int n6 = cw2.a() / 10;
        int n7 = cw2.b();
        int n8 = 0;
        do {
            byte by2 = (byte)(n2 % 10);
            int n9 = n8;
            n8 = (byte)(n8 + 1);
            byArray[n9] = by2;
        } while ((n2 /= 10) != 0);
        for (n2 = 0; n2 < 9; ++n2) {
            dd2.b(n3 + n2 * 7, n4, n6, n7);
            dd2.a(cw2, n3 + n2 * 7 - byArray[9 - n2 - 1] * n6, n4, 20);
        }
        rpg.a.a(dd2);
    }

    protected static void d(dd dd2, int n2, int n3, int n4) {
        o.b(dd2, n2, n3 + 8, n4, 8, 0);
        dd2.b(n3 + 10, n4, 7, 7);
        dd2.a(rpg.e.x, n3 + 10, n4, 20);
        dd2.b(0, 0, rpg.a.a, rpg.a.b);
    }

    public static final void b(dd dd2, int n2, int n3, int n4, int n5, int n6) {
        cw cw2;
        byte[] byArray = new byte[9];
        boolean bl2 = false;
        if (n6 == 0) {
            cw2 = rpg.e.s;
        } else {
            cw2 = rpg.e.h[n6 - 1];
            bl2 = true;
        }
        int n7 = cw2.a() / 10;
        int n8 = n7 - 1;
        int n9 = cw2.b();
        int n10 = 0;
        do {
            byte by2 = (byte)(n2 % 10);
            int n11 = n10;
            n10 = (byte)(n10 + 1);
            byArray[n11] = by2;
        } while ((n2 /= 10) != 0);
        n2 = n3;
        if (n5 == 1) {
            n2 = n3 - n10 * n8 / 2;
        } else if (n5 == 8) {
            n2 = n3 - n10 * n8;
        }
        for (n3 = 0; n3 < n10; ++n3) {
            if (bl2) {
                ce.e(dd2);
                dd2.c(n2 + n3 * n8, n4, n7, n9);
            } else {
                dd2.b(n2 + n3 * n8, n4, n7, n9);
            }
            dd2.a(cw2, n2 + n3 * n8 - byArray[n10 - n3 - 1] * n7, n4, 20);
        }
        if (n6 == 0) {
            rpg.a.a(dd2);
            return;
        }
        ce.e(dd2);
    }

    protected static void c(dd dd2, int n2, int n3, int n4, int n5, int n6) {
        dd2.a(n6);
        dd2.a(n2, n3 + 1, n4, n5 - 2);
        dd2.e(n2 + 1, n3, n2 + n4 - 2, n3);
        dd2.e(n2 + 1, n3 + n5 - 1, n2 + n4 - 2, n3 + n5 - 1);
    }

    protected static void d(dd dd2, int n2, int n3, int n4, int n5, int n6) {
        dd2.a(0xFF0000);
        dd2.e(n2, n3 + 1, n2, n3 + 13 - 2);
        dd2.e(n2 + 40 - 1, n3 + 1, n2 + 40 - 1, n3 + 13 - 2);
        dd2.e(n2 + 1, n3, n2 + 40 - 2, n3);
        dd2.e(n2 + 1, n3 + 13 - 1, n2 + 40 - 2, n3 + 13 - 1);
    }

    protected final void a(dd dd2, int n2, int n3, int n4, byte[] byArray, boolean bl2) {
        o.c(dd2, n2, n3, 154, 14, bl2 ? 0x660000 : 3550755);
        dd2.a(13682856);
        ah.a(dd2, n2 + 77, n3 + 1, byArray, 0, 1);
    }

    protected final void e(dd dd2, int n2, int n3, int n4, int n5) {
        if (n5 < 2) {
            return;
        }
        n5 = 60 / n5;
        dd2.a(0);
        dd2.a(n2, n3, 4, 60);
        dd2.a(0x7F7F7F);
        dd2.d(n2, n3, 4, 60);
        dd2.a(n2, n3 + n4 * n5, 4, n5);
        o.c(dd2, n2 + 2, n3 - 4, 66);
    }
}

