/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;
import rpg.g;

abstract class q
extends b {
    public static final int[] c = new int[]{0xFFFFFF, 0xFFFF00, 16722152, 65280};

    public q(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, by3, by4);
    }

    public q(o o2, byte by2) {
        this(o2, by2, 1, 1);
    }

    private void a(dd dd2, int n2, int n3, byte by2, byte by3) {
        dd2.b(this.a, this.b, 160, 174);
        if (by3 == -3) {
            dd2.a(15723216);
            for (by2 = 0; by2 < 2; by2 = (byte)(by2 + 1)) {
                dd2.e(n2 + 1, n3 + by2 * 13, n2 + 77 - 2, n3 + by2 * 13);
                dd2.e(n2 + by2 * 76, n3 + 1, n2 + by2 * 76, n3 + 14 - 2);
            }
            return;
        }
        dd2.a(6379080);
        o.c(dd2, n2, n3, 77, 14);
        if (by3 == -2) {
            return;
        }
        if (by3 == -1) {
            b.a(dd2, n2 + 25, n3 + 6);
        } else {
            dd2.a(0xFFFFFF);
            ah.a(dd2, n2 + 38, n3 + 1, q.a(by3), 1, 1);
        }
        q.a(dd2, n2 + 1, n3 + 3, by3, false);
    }

    protected static byte[] a(byte by2) {
        return rpg.e.g.a(by2 + 35);
    }

    private static void a(dd dd2, int n2, int n3, byte by2, boolean bl2) {
        dd2.b(n2, n3, 6, 6);
        if (by2 >= 0) {
            dd2.a(rpg.e.t, n2 - by2 * 6, n3, 20);
        } else if (bl2) {
            if (by2 == -1) {
                dd2.a(0);
                dd2.a(n2 + 1, n3 + 1, 4, 4);
            }
            dd2.a(0xAAA27A);
            dd2.d(n2, n3, 5, 5);
        } else {
            dd2.a(0);
            o.c(dd2, n2, n3, 6, 6);
        }
        rpg.a.a(dd2);
    }

    private static void b(dd dd2, int n2, int n3, ba ba2, boolean bl2) {
        if (bl2) {
            dd2.a(c[((bx)ba2).e]);
        } else {
            dd2.a(0xFFFFFF);
        }
        if (ba2.a != null) {
            ah.a(dd2, n2, n3, ba2.a, 0);
        }
    }

    private final void a(dd dd2, byte by2, int n2, int n3, int n4) {
        byte by3 = by2;
        ah.a(dd2, n2, n3, rpg.e.g.a(by3), 0, n4);
    }

    protected void a(dd dd2, byte by2, int n2, int n3, boolean bl2) {
        dd2.a(ed.a.a() < by2 ? 0xFF0000 : 0xFFFFFF);
        byte[] byArray = g.a(rpg.d.s, ("" + by2).getBytes());
        byArray = g.a(byArray, rpg.d.k);
        ah.a(dd2, n2, n3, byArray, 1);
    }

    private void a(dd dd2, int n2, int n3, bx bx2) {
        int n4 = bx2.a();
        dd2.a(7368792);
        o.c(dd2, n2, n3, 45, 8);
        for (int i2 = 0; i2 < n4; ++i2) {
            q.a(dd2, n2 + 2 + i2 * 7, n3 + 1, bx2.c[i2], true);
        }
        rpg.a.a(dd2);
    }

    protected final void a(dd dd2, int n2, int n3, ba ba2) {
        this.a(dd2, n2, n3, ba2, false);
    }

    protected final void a(dd dd2, int n2, int n3, ba ba2, boolean bl2) {
        this.a(dd2, n2, n3, ba2, bl2, false);
    }

    protected final void a(dd object, int n2, int n3, ba ba2, boolean bl2, boolean n4) {
        bx bx2;
        int n5;
        if (n4 != 0) {
            o.a((dd)object, this.a, n3 - 2, 32);
        }
        if (ba2 == null) {
            ((dd)object).a(0x7F7F7F);
            int n6 = 24;
            ah.a((dd)object, n2 + 9, n3, rpg.e.g.a(n6), 0);
            return;
        }
        ((dd)object).b(this.a, this.b, 160, 174);
        byte by2 = ba2.a;
        int n7 = ba2 instanceof bx;
        q.b((dd)object, n2 + 9, n3, ba2, n7 != 0);
        if (bl2) {
            ((dd)object).a(14597755);
            this.a((dd)object, by2, n2 + 160 - 9, n3, 8);
        } else if (n4 != 0) {
            ((dd)object).a(14597755);
            this.a((dd)object, by2, n2 + 160 - 9, n3, 8);
            bx bx3 = (bx)ba2;
            if (bx3.a() > 0) {
                n7 = n2 + 9;
                n5 = n3 + 16;
                this.a((dd)object, n7, n5, bx3);
            }
        } else if (n7 != 0 && (bx2 = (bx)ba2).a() > 0) {
            n7 = n2 + 160 - 46;
            n5 = n3 + 2;
            this.a((dd)object, n7, n5, bx2);
        }
        if (!bl2 && n4 == 0) {
            ba ba3 = ba2;
            int n8 = n3 + 16 + 6;
            n3 = n2;
            dd dd2 = object;
            object = this;
            n4 = ba3.a;
            by2 = ba3 instanceof bx;
            bx bx4 = null;
            dd2.a(0);
            if (by2 != 0) {
                bx4 = (bx)ba3;
            }
            n5 = n3 + 2;
            int n9 = n5 + 77 + 2;
            int n10 = n9 + 38;
            super.f(dd2, n3, n8, n8, 32);
            if (by2 == 0 || em.a(ba3)) {
                dd2.a(0xFFFFFF);
            } else {
                dd2.a(0xFF0000);
            }
            super.a(dd2, (byte)n4, n10, n8 + 1, 1);
            int n11 = n8 + 17;
            dd2.a(0);
            if (by2 != 0) {
                super.f(dd2, n3, n8, n11, by2 != 0 ? 33 : 34);
                ((q)object).a(dd2, bx4.d, n9 + 8, n11 + 1, false);
                boolean bl3 = bx4.d > 0;
                super.f(dd2, n3, n8, n11 += 17, bl3 ? 52 : 51);
                object = bl3 ? new String("" + bx4.d) : (n4 == 11 ? (bx4.c > 0 ? new String("" + bx4.c) : new String("---")) : new String("" + bx4.b + "-" + bx4.c + "/" + bx4.h + "%"));
                dd2.a(0xFFFFFF);
                ah.a(dd2, n10, n11 + 1, ((String)object).getBytes(), 1, 1);
                return;
            }
            o.c(dd2, n5, n11, 156, 36);
            dd2.a(0xFFFFFF);
            if (!(ba3 instanceof es) && ba3.b != null) {
                ah.a(dd2, n5 + 2, n11 + 2, 152, 0, ba3.b);
            }
        }
    }

    private final void f(dd dd2, int n2, int n3, int n4, int n5) {
        int n6 = n5;
        byte[] byArray = rpg.e.g.a(n6);
        n3 = n4;
        dd dd3 = dd2;
        n5 = n2 + 2;
        int n7 = n5 + 77 + 2;
        dd3.a(0);
        o.c(dd3, n5, n3, 77, 14);
        o.c(dd3, n7, n3, 77, 14);
        dd3.e(n2, n3 + 14 + 1, n2 + 160 - 1, n3 + 14 + 1);
        dd3.a(14597755);
        if (byArray != null) {
            ah.a(dd3, n5 + 38 + 1, n3 + 1, byArray, 0, 1);
        }
    }

    public final void b(dd dd2, int n2, int n3, ba ba2) {
        byte by2 = ba2.a;
        boolean bl2 = ba2 instanceof bx;
        bx bx2 = null;
        int n4 = n2 + 20;
        dd2.a(0);
        dd2.a(n2, n3, 160, 16);
        ba2.a(dd2, n2 + 1, n3 + 1, true, true);
        q.b(dd2, n4, n3 + 3, ba2, bl2);
        if (bl2) {
            bx2 = (bx)ba2;
            n4 = 28 + bx2.e;
            ah.a(dd2, n2 + 160 - 3, n3 + 3, rpg.e.g.a(n4), 0, 8);
        }
        n4 = n2 + 2;
        int n5 = n4 + 77 + 2;
        int n6 = n5 + 38;
        int n7 = n3 + 16 + 1;
        this.f(dd2, n2, n3, n7, 32);
        dd2.a(0xFFFFFF);
        this.a(dd2, by2, n6, n7 + 1, 1);
        n7 += 17;
        dd2.a(0);
        if (bl2) {
            this.f(dd2, n2, n3, n7, bl2 ? 33 : 34);
            this.a(dd2, bx2.d, n5 + 8, n7 + 1, false);
            int n8 = bx2.d > 0 ? 1 : 0;
            this.f(dd2, n2, n3, n7 += 17, n8 != 0 ? 52 : 51);
            String string = n8 != 0 ? new String("" + bx2.d) : (by2 == 11 ? (bx2.c > 0 ? new String("" + bx2.c) : new String("---")) : new String("" + bx2.b + "-" + bx2.c + "/" + bx2.h + "%"));
            dd2.a(0xFFFFFF);
            ah.a(dd2, n6, n7 + 1, string.getBytes(), 1, 1);
            n7 += 17;
            for (n8 = 0; n8 < 6; ++n8) {
                int n9 = n8 >> 1;
                n3 = n8 % 2;
                this.a(dd2, n4 + n3 * 79, n7 + n9 * 15, (byte)77, bx2.c[n8]);
            }
            return;
        }
        o.c(dd2, n4, n7, 155, 119);
        dd2.a(0xFFFFFF);
        if (ba2.b != null) {
            ah.a(dd2, n4 + 2, n7 + 2, 151, 0, ba2.b);
        }
    }

    protected final void a(ba ba2) {
        this.b = new cz((o)this, ba2);
    }

    protected void b(dd dd2) {
        this.e(dd2);
    }

    protected final void e(dd dd2) {
        int n2 = this.a / ((o)this).c;
        int n3 = this.a % ((o)this).c;
        n3 = this.a + 40 + n3 * 15;
        n2 = this.b + 17 + n2 * 15;
        int n4 = n3;
        n3 = n2;
        n2 = n4;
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

    protected final void a(dd dd2, bt bt2, byte by2, boolean bl2, byte n2, byte n3, int n4) {
        int n5;
        int n6;
        int n7 = this.b + 80;
        o.a(dd2, this.a, n7, 16);
        int n8 = this.a + 40;
        int n9 = this.b + 17;
        int n10 = n2 * 14 + n2;
        int n11 = n3 * 14 + n3;
        dd2.a(15723216);
        o.c(dd2, n8 - 1, n9 - 1, n10 + 1, n11 + 1);
        for (n6 = 0; n6 < n3; ++n6) {
            for (n5 = 0; n5 < n2; ++n5) {
                n11 = n8 + n5 * 15;
                int n12 = n9 + n6 * 15;
                ba ba2 = bt2.a(n6 * n2 + n5);
                if (ba2 != null) {
                    ba2.a(dd2, n11, n12);
                    if (ba2.c > 1) {
                        o.b(dd2, ba2.c, n11 + 14 - 1, n12 + 14 - 7, 8, 0);
                    }
                    if (!ba2.c()) continue;
                    dd2.a(0xFF0000);
                    dd2.d(n11, n12, 13, 13);
                    continue;
                }
                dd2.a(0);
                o.c(dd2, n11, n12, 14, 14);
            }
        }
        if (bl2) {
            dd2.a(0xFFFFFF);
            int n13 = by2 + 25;
            ah.a(dd2, this.a + 9, n7 + 2, rpg.e.g.a(n13), 0);
        } else {
            this.b(dd2);
            this.a(dd2, this.a, n7 + 2, bt2.a(this.a));
        }
        dd2.b(this.a, this.b, 160, 174);
        dd2.a(3550755);
        n6 = this.a + 9;
        n5 = this.b + 174 - 14;
        ah.a(dd2, n6, n5, rpg.e.b.a(31), 0);
        this.b(dd2, this.a + 111, n5 + 2, n4);
    }
}

