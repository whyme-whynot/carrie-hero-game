/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

final class ew
extends b {
    private byte f;
    private byte g;
    private byte[] a;
    private byte[] b;
    private byte h;
    private byte i;

    public ew(o o2, byte by2, byte by3, byte by4, byte by5) {
        super(o2, (byte)0);
        this.f = by3;
        this.g = by2;
        this.h = by4;
        this.i = by5;
        switch (by3) {
            case 0: 
            case 2: {
                this.a = bh.b.a(this.g << 1);
                this.b = bh.b.a((this.g << 1) + 1);
                return;
            }
            case 1: {
                this.a = bh.c.a(this.g << 1);
                this.b = bh.c.a((this.g << 1) + 1);
            }
        }
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3) || o.f(n2, n3)) {
            ((o)this).a.c();
        }
        return true;
    }

    protected final void a(dd dd2) {
        int n2;
        this.a(dd2, false, true, rpg.e.b.a(30), false);
        dd2.a(0);
        int n3 = ((o)this).b + 12;
        dd2.a(((o)this).a, n3, 160, 16);
        int n4 = ((o)this).a + 2;
        int n5 = ((o)this).a + 2 + 70 + 2;
        int n6 = n3 + 16 + 1;
        int n7 = n6 + 14 + 3;
        int n8 = n7 + 14 + 3;
        for (n2 = 0; n2 < 2; ++n2) {
            o.c(dd2, n4, n6 + n2 * 17, 70, 14);
            o.c(dd2, n5, n6 + n2 * 17, 84, 14);
            dd2.e(((o)this).a, n7 - 2 + n2 * 17, ((o)this).a + 160, n7 - 2 + n2 * 17);
        }
        o.c(dd2, ((o)this).a + 2, n8, 156, 102);
        dd2.a(14597755);
        for (n2 = 0; n2 < 2; ++n2) {
            ah.a(dd2, ((o)this).a + 2 + 35, n6 + n2 * 17 + 1, bh.a.a(n2 + 26), 0, 1);
        }
        dd2.a(0xFFFFFF);
        ah.a(dd2, rpg.a.c, n3 + 1, this.a, 0, 1);
        ah.a(dd2, n5 + 42, n6 + 1, rpg.e.d.a(7 + this.f), 0, 1);
        ah.a(dd2, ((o)this).a + 2 + 10, n8 + 4, 136, 0, this.b);
        n3 = (44 - this.i + 1) / this.i;
        for (n4 = 0; n4 < this.i; ++n4) {
            dd2.a(this.h > n4 ? 16755968 : 3550755);
            dd2.a(n5 + 15 + n4 * (n3 + 1), n7 + 4, n3, 4);
        }
    }
}

