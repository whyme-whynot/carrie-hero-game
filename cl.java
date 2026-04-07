/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class cl
extends y {
    private final byte[] a;
    private final byte[] b;
    private ek a = new byte[]{18, 19, 18};
    private byte e;
    private byte f;
    private int b = new byte[]{3, 3, 7};

    cl(ek ek2, byte by2, byte by3, int n2) {
        super(by2, ((ar)ek2).c, (byte)(ek2.s + rpg.d.U[((ar)ek2).c]), (byte)(ek2.t + rpg.d.V[((ar)ek2).c]), true);
        this.a = ek2;
        this.f = this.b[by2];
        this.b = n2;
        this.e = by3;
        ((y)this).a = rpg.e.a.a(this.a[by2]);
    }

    final void a() {
        if (this.f > 0) {
            this.c(this.s, this.t);
            if (this.c == 2) {
                this.c(this.s + rpg.d.Z[this.d], this.t + rpg.d.Z[this.d]);
                this.c(this.s + rpg.d.Y[this.d], this.t + rpg.d.Y[this.d]);
            }
            byte by2 = (byte)(this.s + rpg.d.U[this.d]);
            byte by3 = (byte)(this.t + rpg.d.V[this.d]);
            if (by2 >= 0 && by2 < g.c && by3 >= 0 && by3 < g.d) {
                if (!ed.a.b((int)by2, (int)by3)) {
                    this.a((short)(by2 << 4), (short)((by3 << 4) + 1));
                    this.E();
                } else {
                    this.f = 0;
                }
                this.f = (byte)(this.f - 1);
            } else {
                ((y)this).a = true;
            }
            ed.a.c(2, this.f);
            return;
        }
        ((y)this).a = true;
    }

    final void a(int n2, int n3) {
        n2 = n2 + this.h + this.q;
        n3 = n3 + this.i + this.r - (((y)this).b ? y.a : y.b);
        rpg.e.a.a(this.a[this.c], this.d, ((y)this).a, n2, n3);
    }

    private void c(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= g.c || n3 >= g.d) {
            return;
        }
        er er2 = ed.a.a[n3][n2];
        if (er2 != null && er2 instanceof cq && !(er2 instanceof h)) {
            ((cq)er2).a(this.a, this.e, this.b, false, this.d, (byte)2, false, true, false);
        }
    }
}

