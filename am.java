/*
 * Decompiled with CFR 0.152.
 */
final class am
extends cq {
    private boolean b = false;

    protected am(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[by2].a, false);
        if (this.c == bm.b) {
            ++bm.f;
        }
    }

    protected final void b() {
        boolean bl2 = false;
        boolean bl3 = false;
        for (byte by2 = 1; by2 <= 8; by2 = (byte)(by2 + 1)) {
            er er2 = this.a(by2, null);
            if (er2 == null) continue;
            if (er2 instanceof ek && !bl2) {
                bl2 = true;
                this.b((ar)er2, (int)this.f, by2);
            }
            if (!(er2 instanceof h) || bl3) continue;
            bl3 = true;
            this.b((ar)er2, (int)this.f, by2);
        }
    }

    protected final void e() {
        this.b = true;
        this.a(null, this.i);
        this.a();
    }

    protected final void a(byte by2) {
        if (by2 == 6) {
            if (this.c == bm.b) {
                --bm.f;
            }
            by2 = (byte)7;
        }
        super.a(by2);
    }

    protected final void o() {
        if (!this.b) {
            super.o();
        }
    }

    protected final void i() {
        this.b = false;
        super.i();
    }

    protected final void n() {
        if (!this.b) {
            super.n();
        }
    }
}

