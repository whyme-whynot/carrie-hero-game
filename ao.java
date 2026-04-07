/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;
import rpg.g;

final class ao
extends b {
    private byte f;
    private byte[] a;
    private byte[] b;
    private byte[] c;
    private byte[] d;
    private boolean e;

    public ao(o o2) {
        super(o2, (byte)0);
        int n2;
        ((o)this).b = 0;
        ((o)this).a = 0;
        byte by2 = 0;
        this.a = new byte[63];
        for (n2 = 0; n2 < 35; n2 = (int)((byte)(n2 + 1))) {
            if (ed.a(n2 + 1) != 1) continue;
            this.a[by2] = n2;
            by2 = (byte)(by2 + 1);
        }
        this.f = by2;
        for (n2 = 0; n2 < 28; n2 = (int)((byte)(n2 + 1))) {
            if (ed.a(n2 + 51) != 1) continue;
            this.a[by2] = n2;
            by2 = (byte)(by2 + 1);
        }
        ((o)this).b = by2;
        this.e = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3) || o.f(n2, n3)) {
            ((o)this).a.a = (byte)7;
            ((o)this).a.c();
        } else if (this.d(n2, n3)) {
            this.e = true;
        }
        return true;
    }

    protected final void a(dd dd2) {
        int n2;
        int n3;
        byte by2 = ((o)this).a;
        ao ao2 = this;
        if (ao2.e) {
            if (((o)ao2).b <= 0) {
                ao2.c = bh.a.a(62);
            } else {
                n3 = ao2.a[by2];
                if (n3 >= 0) {
                    cx cx2 = by2 < ao2.f ? rpg.e.j : rpg.e.k;
                    n2 = n3 << 1;
                    ao2.b = cx2.a(n2);
                    ao2.c = cx2.a(n2 + 1);
                    ao2.d = bh.a.a(by2 < ao2.f ? 63 : 64);
                    if (by2 >= ao2.f) {
                        switch (n3) {
                            case 1: {
                                ao2.a((byte)20, (byte)0, 10, rpg.d.g);
                                break;
                            }
                            case 5: {
                                ao2.a((byte)19, (byte)16, 10, rpg.d.h);
                                break;
                            }
                            case 15: {
                                ao2.a((byte)16, (byte)0, 10, rpg.d.i);
                                ao2.a((byte)16, (byte)5, 10, rpg.d.j);
                            }
                        }
                    }
                }
            }
        }
        this.a(dd2, false, true, true, false);
        int n4 = 32 + ((o)this).a;
        int n5 = n2 = ((o)this).b + 13 + 1;
        n3 = n4;
        dd dd3 = dd2;
        ao ao3 = this;
        dd3.a(0);
        dd3.a(n3, n5, 96, 11);
        dd3.a(0xFF0000);
        dd3.d(n3 + 1, n5 + 1, 93, 8);
        o.a(dd3, n3 - 4, n5 + 5, 104, 0, false);
        ao3.a(dd3, n3 + 48, n5 + 2, ((o)ao3).b <= 0 ? 0 : ((o)ao3).a + 1, ((o)ao3).b, 1);
        int n6 = 5 + ((o)this).a;
        int n7 = n2 + 11 + 2;
        o.c(dd2, n6, n7, 150, 14);
        n3 = n7 + 14 + 3;
        o.c(dd2, n6, n3, 150, 120);
        dd2.a(15723216);
        dd2.e(((o)this).a, n2 + 11, ((o)this).a + 160 - 1, n2 + 11);
        dd2.e(((o)this).a, n3 - 2, ((o)this).a + 160 - 1, n3 - 2);
        if (this.b != null) {
            dd2.a(0xFFFFFF);
            ah.a(dd2, n6 + 6, n7 + 1, this.b, 1, 4);
            dd2.a(((o)this).a < this.f ? 14597755 : 0xCCCCCC);
            ah.a(dd2, n6 + 150 - 6 + 2, n7 + 1, this.d, 1, 8);
        } else {
            b.a(dd2, rpg.a.c - 6, n7 + 6);
        }
        if (this.c != null) {
            dd2.a(0xCCCCCC);
            ah.a(dd2, n6 + 6 - 2, n3 + 6, 146, 1, this.c);
        }
    }

    private final void a(byte by2, byte by3, int n2, byte[] byArray) {
        bt bt2 = ed.a(by2);
        int n3 = bt2.a(by2, by3);
        by2 = (byte)n3;
        if (n3 > 10) {
            by2 = (byte)10;
        }
        byte[] byArray2 = g.a(";&".getBytes(), byArray);
        byArray2 = g.a(byArray2, ("(" + by2 + "/" + 10 + ")").getBytes());
        this.c = g.a(this.c, byArray2);
    }
}

