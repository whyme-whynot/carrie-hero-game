/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

final class dg
extends o {
    private int e = 0;
    private byte[] a = null;

    public dg(o o2, byte by2, byte by3, int n2, boolean bl2, byte[] byArray) {
        super(o2, by2, (byte)0, (byte)0);
        byte by4 = ed.e > n2 * 99 ? (byte)99 : (byte)(ed.e / n2);
        this.b = (byte)(this.b < 0 || this.b > 99 ? 99 : (int)this.b);
        byte by5 = by4 = by4 < 0 || by4 > 99 ? (byte)99 : by4;
        if (bl2) {
            this.b = this.b > by4 ? by4 : this.b;
        }
        this.e = n2;
        this.a = byArray;
        ((o)this).a = 1;
    }

    final boolean a(int n2, int n3) {
        if (o.g(n2, n3)) {
            ((o)this).a.a((byte)0, (byte)0);
            return true;
        }
        if (o.f(n2, n3)) {
            ((o)this).a.a((byte)0, ((o)this).a);
        } else if (n2 == 1 || n3 == 50) {
            if (((o)this).a < this.b) {
                ((o)this).a = (byte)(((o)this).a + 10);
            }
            if (((o)this).a > this.b) {
                ((o)this).a = this.b;
            }
        } else if (n2 == 6 || n3 == 56) {
            if (((o)this).a == 1) {
                ((o)this).a = this.b;
            } else if (((o)this).a > 10) {
                ((o)this).a = (byte)(((o)this).a - 10);
            }
        } else if (n2 == 2 || n3 == 52) {
            if (((o)this).a > 1) {
                ((o)this).a = (byte)(((o)this).a - 1);
            }
        } else if ((n2 == 5 || n3 == 54) && ((o)this).a < this.b) {
            ((o)this).a = (byte)(((o)this).a + 1);
        }
        this.d();
        return true;
    }

    protected final void a(dd dd2) {
        int n2 = 56;
        dd dd3 = dd2;
        int n3 = rpg.a.b - 56 >> 1;
        int n4 = rpg.a.a - 100 >> 1;
        dd3.b(n4, n3, 100, 56);
        o.b(dd3, n4, n3, 100, 56);
        dd3.a(0);
        dd3.d(n4, n3, 100, 56);
        dd3.a(15723216);
        dd3.d(n4 + 1, n3 + 1, 98, 54);
        int n5 = n3;
        dd2.a(0);
        if (this.a != null) {
            ah.a(dd2, rpg.a.c, n5 + 5, this.a, 1, 1);
        }
        n3 = rpg.a.c - 21;
        o.c(dd2, n3, n5 += 28, 42, 15, 0);
        o.d(dd2, n3 + 1, n5 + 1, 40, 13, 0xFF0000);
        o.a(dd2, n3 - 5, n5 + 6, 51, 0, false);
        o.c(dd2, rpg.a.c, n5 - 5, 22);
        dd2.a(0xFFFFFF);
        ah.a(dd2, rpg.a.c + 1, n5 + 1, ("" + ((o)this).a).getBytes(), 0, 1);
        if (this.e > 0) {
            this.b(dd2, rpg.a.c + 40, n5 + 19, this.e * ((o)this).a);
        }
    }
}

