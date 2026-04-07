/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class cz
extends q {
    private ba a = null;

    public cz(o o2, ba ba2) {
        super(o2, (byte)0, (byte)0, (byte)0);
        this.a = ba2;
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
        this.a(dd2, false, true, rpg.e.b.a(29), false);
        this.b(dd2, ((o)this).a, this.b + 13 + 1, this.a);
    }
}

