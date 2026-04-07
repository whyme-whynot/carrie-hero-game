/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;
import rpg.e;

abstract class dp
extends ak {
    protected boolean j = false;
    protected byte o = (byte)-1;
    protected byte p = (byte)100;

    public dp(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[by2].a);
        this.b = false;
        this.c = rpg.e.a(ak.a, 18);
        this.u();
    }

    protected final void f() {
        ((cq)this).a = this.a;
    }

    protected final void k() {
        if (((l)this).a <= 0 && !this.g) {
            this.f();
            int n2 = this.a((er)this.a);
            if (n2 < this.o) {
                this.a = (byte)2;
                this.a((byte)3);
                return;
            }
            if (n2 > this.p) {
                this.a = 1;
                this.a((byte)3);
                return;
            }
            if (!this.a_() && !this.a((er)((cq)this).a, this.i) && this.a((er)((cq)this).a)) {
                dp dp2 = this;
                this.b = (dp2.b + 1) % dp2.b.length;
                dp2.a = dp2.b[dp2.b];
                this.a((byte)3);
            }
        }
    }

    protected abstract boolean a_();

    protected void a(int n2, int n3) {
        switch (((ar)this).b) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                ((cq)this).a.a(this.h, ((ar)this).c, ((ar)this).d, n2, n3);
                return;
            }
            case 6: {
                rpg.e.a.a(this.h, (byte)1, ((ar)this).d, n2, n3);
                return;
            }
            case 100: {
                ((cq)this).a.a(this.h, (byte)1, ((ar)this).d, n2, n3);
            }
        }
    }

    protected final void a(byte by2, byte by3, boolean bl2) {
        g g2 = ed.a;
        byte by4 = bl2 ? (byte)0 : ((ar)this.a).c;
        int n2 = 0;
        do {
            byte by5;
            byte by6;
            if (g2.a(this, (int)(by6 = (byte)(by2 + rpg.d.U[by4])), (int)(by5 = (byte)(by3 + rpg.d.V[by4])))) {
                this.v();
                this.a((short)(by6 << 4), (short)(by5 << 4));
                this.E();
                this.u();
                this.c(rpg.d.aa[bl2 ? ((ar)this).c : ((ar)this.a).c]);
                return;
            }
            if ((by4 = (byte)(by4 + 1)) <= 4) continue;
            by4 = 1;
        } while (n2++ < 5);
    }

    protected final boolean l() {
        byte[] byArray = new byte[]{rpg.d.U[((ar)this).c], rpg.d.V[((ar)this).c], (byte)(rpg.d.U[((ar)this).c] << 1), (byte)(rpg.d.V[((ar)this).c] << 1), (byte)(rpg.d.U[((ar)this).c] * 3), (byte)(rpg.d.V[((ar)this).c] * 3)};
        return this.a(byArray, this.a(), this.j);
    }

    protected final boolean m() {
        byte[] byArray = new byte[]{rpg.d.U[((ar)this).c], rpg.d.V[((ar)this).c], rpg.d.U[rpg.d.X[((ar)this).c]], rpg.d.V[rpg.d.X[((ar)this).c]], rpg.d.U[rpg.d.W[((ar)this).c]], rpg.d.V[rpg.d.W[((ar)this).c]]};
        return this.a(byArray, this.a(), this.j);
    }

    protected final boolean b() {
        return super.b() || ((ar)this).b == 100;
    }

    final void b(byte by2, int n2) {
        if (!this.b()) {
            super.b(by2, n2);
        }
    }

    final void a(byte by2, byte by3, int n2) {
        if (!this.b()) {
            super.a(by2, by3, n2);
        }
    }

    final boolean a(byte by2, int n2) {
        if (!this.b()) {
            return super.a(by2, n2);
        }
        return true;
    }

    final boolean a(byte by2) {
        if (!this.b()) {
            return super.a(by2);
        }
        return true;
    }

    protected final void z() {
        this.h = 0;
        this.g = ((cq)this).a.a(this.h);
    }
}

