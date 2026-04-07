/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

abstract class m
extends b {
    m(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, by3, by4);
    }

    protected final int a(dd dd2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return this.a(dd2, false, true, true, false, false);
    }

    /*
     * WARNING - void declaration
     */
    protected final int a(dd dd2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        void var2_4;
        int n2;
        int n3;
        int n4;
        int n5;
        void var3_7;
        void var6_17;
        void var5_14;
        void var4_10;
        void var3_5;
        this.a(dd2, bl2, (boolean)var3_5, (boolean)var4_10, (boolean)var5_14);
        int n6 = this.b + 13;
        int n7 = n6 + 1;
        if (var6_17 != false) {
            var3_7 += 13;
        }
        m.a(dd2, ed.b, rpg.a.c, (int)var3_7, o.a[ed.b], 15723216, true, true);
        dd2.a(0);
        int n8 = this.a + 12;
        int n9 = 4;
        if (var6_17 != false) {
            n5 = rpg.a.c;
            n4 = 1;
        }
        int n10 = n6;
        if (var6_17 != false) {
            n3 = n6 + 28;
        }
        ah.a(dd2, n5, n6, rpg.e.d.a(0), 1, n4);
        if (var6_17 == false) {
            n2 = this.a + 160 - 30 + 7;
        }
        ah.a(dd2, n2, n3, rpg.e.d.a(1 + ed.b), 1, 1);
        dd2.a(15723216);
        dd2.e(this.a, (int)(var2_4 += 13), this.a + 160 - 1, (int)var2_4);
        if (var6_17 != false) {
            dd2.e(this.a, (int)(var2_4 + 13), this.a + 160 - 1, (int)(var2_4 + 13));
        }
        return (int)(var2_4 + true);
    }

    protected static void a(dd dd2, byte by2, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        int n6 = n2 - 15 - 1;
        if (bl2) {
            dd2.a(n5);
            dd2.d(n6 + 1, n3 - 1, 27, 13);
            dd2.d(n6, n3, 29, 11);
        }
        dd2.a(n4);
        o.c(dd2, n6 + 1, n3, 28, 12);
        dd2.a(bl3 ? rpg.e.d[by2] : rpg.e.h, n2, n3 + 1, 17);
    }

    public m(o o2, byte by2) {
        super(o2, by2);
    }

    protected int a(dd dd2, int n2, int n3, boolean bl2) {
        return this.a(dd2, n2, 150, bl2, 0);
    }

    protected int a(dd dd2, int n2, int n3, boolean bl2, int n4) {
        int n5;
        int n6;
        int n7 = this.b - (n4 > 0 ? (byte)1 : 0);
        int n8 = this.b + 3;
        int n9 = rpg.a.c - (n3 >> 1);
        int n10 = rpg.a.c + (bl2 ? 5 : 0);
        int n11 = n8 = n8 + 9 + 4;
        for (n6 = 0; n6 < n7; ++n6) {
            n5 = this.a;
            if (n4 > 0 && this.a > n4) {
                --n5;
            }
            dd2.a(n6 != n5 ? 7027456 : 0x810000);
            o.c(dd2, n9, n11, n3, 14);
            dd2.a(n6 != n5 ? 3550755 : 0x660000);
            dd2.a(n9 + 1, n11 + 1, n3 - 2, 12);
            n11 += 15;
        }
        for (n6 = n7; n6 < 10; ++n6) {
            n4 = 14;
            int n12 = n3;
            int n13 = n11;
            n5 = n9;
            dd dd3 = dd2;
            dd3.a(15723216);
            dd3.e(n5 + 1, n13, n5 + n12 - 2, n13);
            dd3.e(n5 + 1, n13 + 14 - 1, n5 + n12 - 2, n13 + 14 - 1);
            dd3.e(n5, n13 + 1, n5, n13 + 14 - 2);
            dd3.e(n5 + n12 - 1, n13 + 1, n5 + n12 - 1, n13 + 14 - 2);
            n11 += 15;
        }
        if (n2 >= 0) {
            n11 = n8 + 1;
            for (n6 = 0; n6 < n7; ++n6) {
                if (n6 != this.a) {
                    if (bl2 && (n6 == 0 && ey.f || n6 == 3 && !bh.h || n6 == 6 && !bh.e)) {
                        dd2.a(0x666666);
                    } else {
                        dd2.a(12630160);
                    }
                    ah.a(dd2, n10, n11, bh.a.a(n2 + n6), 0, 1);
                    if (bl2) {
                        ah.a(dd2, n9 + 5, n11, ("" + (n6 == 9 ? 0 : n6 + 1) + ".").getBytes(), 0, 4);
                    }
                }
                if (bl2) {
                    if (n6 == 1 && ed.a.a > 0) {
                        if (this.d < 0) {
                            this.d = 10;
                        }
                        if (this.d) {
                            dd2.a(rpg.e.c[0], n10 + 50, n11 + 2, 20);
                        }
                    } else if ((n6 == 5 || n6 == 6 && bh.e) && ed.a.b > 0) {
                        if (this.d < 0) {
                            this.d = 10;
                        }
                        if (this.d) {
                            dd2.a(rpg.e.c[1], n10 + 50, n11 + 2, 20);
                        }
                    }
                }
                n11 += 15;
            }
            dd2.a(0xFFFFFF);
            n11 = n8 + 1 + 15 * this.a;
            ah.a(dd2, n10, n11, bh.a.a(n2 + this.a), 0, 1);
            if (bl2) {
                ah.a(dd2, n9 + 5, n11, ("" + (this.a == 9 ? 0 : this.a + 1) + ".").getBytes(), 0, 4);
            }
        }
        return n8;
    }
}

