/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

final class bg
extends dz {
    public bg(o o2) {
        super(o2, (byte)2);
        ((o)this).a = 0;
        this.f();
        dz.h();
        ed.m();
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            switch (((o)this).a) {
                case 0: {
                    ((o)this).b = new w(this);
                    break;
                }
                case 1: {
                    ((o)this).b = new eg(this, 0);
                }
            }
            return true;
        }
        return this.c(n2, n3);
    }

    protected final void a(dd dd2) {
        rpg.a.a(dd2, true);
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.a.d - 64, rpg.e.b.a(9), 0, 1);
        for (byte by2 = 0; by2 < 2; by2 = (byte)(by2 + 1)) {
            int n2 = ((o)this).b + 25 + by2 * 17;
            o.a(dd2, ((o)this).a, n2, 160, 15, ((o)this).a == by2 ? 0x660000 : 3550755, ((o)this).a == by2 ? 0xBD0000 : 7027456);
            dd2.a(((o)this).a == by2 ? 0xFFFFFF : 12630160);
            ah.a(dd2, rpg.a.c, n2, rpg.e.h.a(by2 + 18), 0, 1);
        }
        o.a(dd2, 3);
    }
}

