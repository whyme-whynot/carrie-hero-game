/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class h
extends cq {
    private ek a = null;
    private short b = (short)-1;

    public static final void a(ek ar2, short s2) {
        if (ed.a != null) {
            ar2 = ed.a;
            ((cq)ed.a).a = null;
            ((cq)ar2).h(((cq)ar2).h);
            ((h)ar2).a((byte)8);
            ((h)ar2).b = s2;
            return;
        }
        new h((ek)ar2, s2);
    }

    private h(ek ek2, short s2) {
        super(((er)ek2).h, ((er)ek2).i);
        this.a = ek2;
        this.n = this.a.a();
        this.i = this.h = this.a.f((byte)0);
        this.e = this.d = (short)this.a.a;
        this.g = (short)this.a.e((byte)1);
        this.c = (short)-1;
        this.i = 1;
        this.b = s2;
        ((l)this).a = true;
        ((cq)this).a = null;
        ((cq)this).a = rpg.e.a;
        this.j = (byte)3;
        this.k = (byte)2;
        if (this.a((byte)1, (byte)4)) {
            ed.a.a(this);
            ed.a = this;
        }
    }

    protected final boolean a(byte by2, byte by3) {
        ((l)this).a = 0;
        if (this.a(this.a.s, this.a.t, (byte)1, (byte)4)) {
            this.a((byte)8);
            return true;
        }
        this.a((byte)7);
        return false;
    }

    public final void b(int n2, int n3) {
        n2 = n2 + ((er)this).h + this.q;
        n3 = n3 + ((er)this).i + this.r + 1;
        if (this.l > 0) {
            this.l = (byte)(this.l - 1);
            if (this.l % 2 == 0) {
                n2 += rpg.d.U[this.m] << 1;
                n3 += rpg.d.V[this.m] << 1;
            }
        }
        if (n2 < -16 || n3 < 0 || n2 > ce.g + 16 || n3 > ce.h + 32) {
            ((l)this).a = false;
            return;
        }
        ((l)this).a = true;
        this.a(n2, n3, false);
        ((cq)this).a.a(this.h, this.h == 4 ? (byte)1 : ((ar)this).c, ((ar)this).d, n2, n3);
        this.b(n2, n3, true);
        this.d(n2, n3);
    }

    protected final void a(byte by2) {
        if (by2 != 4) {
            super.a(by2);
        }
    }

    protected final void a() {
        switch (((ar)this).b) {
            case 2: {
                this.h = (byte)2;
                break;
            }
            case 3: {
                this.h = (byte)6;
                break;
            }
            case 6: {
                this.h = (byte)4;
                break;
            }
            case 8: {
                this.h = (byte)16;
                break;
            }
            default: {
                this.h = 0;
            }
        }
        this.g = ((cq)this).a.a(this.h);
    }

    public final void c() {
        this.b = (short)(this.b - 1);
        if (this.b < 0 && ((ar)this).b != 6 && ((ar)this).b != 7) {
            this.a((byte)6);
            return;
        }
        if (!((l)this).a || this.a((er)this.a) > 6 && this.b(this.a) > 6) {
            ((cq)this).a = null;
            this.v();
            if (!this.a((byte)1, (byte)8)) {
                this.b = 0;
                return;
            }
        } else {
            super.c();
        }
    }

    protected final void d() {
        if (this.j()) {
            this.a(0);
        }
    }

    protected final void b() {
        if (((cq)this).a == this.a(((ar)this).c, ((cq)this).a)) {
            this.b(((cq)this).a, (int)this.a(), ((ar)this).c);
        }
    }

    protected final void e() {
        this.a((int)this.j);
    }

    protected final void f() {
        ar ar2 = null;
        Vector vector = this.a((byte)4);
        while (vector.size() > 0) {
            int n2 = (ar.a.nextInt() & 0xFF) % vector.size();
            er er2 = (er)vector.elementAt(n2);
            if (er2 instanceof cq && !(er2 instanceof h)) {
                ar2 = (ar)er2;
                break;
            }
            vector.removeElementAt(n2);
        }
        if (ar2 != null && this.b(ar2)) {
            ((cq)this).a = ar2;
        }
    }

    public final byte a() {
        return this.a.a();
    }

    public final int a() {
        return this.a.a();
    }

    public final int a(byte by2) {
        return this.a.a(by2);
    }

    public final boolean a(ar ar2) {
        return this.a.a(ar2);
    }

    protected final boolean a(int n2) {
        return n2 == 1 || n2 == 4;
    }

    public final void g() {
        this.a = null;
        this.b = (short)-1;
        this.a((byte)7);
        ed.a = null;
        ed.a.d(this);
    }

    protected final void h() {
        if (((cq)this).a == null || this.a((er)((cq)this).a) > 1) {
            byte by2 = ((ar)this).c;
            for (int i2 = 0; i2 < 4; ++i2) {
                er er2 = this.a(by2, null);
                if (er2 != null && er2 instanceof cq) {
                    ((cq)this).a = (ar)er2;
                    this.c(by2);
                    this.a((byte)3);
                    return;
                }
                by2 = rpg.d.Z[by2];
            }
        }
        super.h();
    }

    protected final boolean a(er er2) {
        if (er2 == null) {
            ((cq)this).a = null;
            return false;
        }
        if (er2 instanceof ar && ((ar)er2).b == 7) {
            ((cq)this).a = null;
            return false;
        }
        if (er2 instanceof cq) {
            for (byte by2 = 1; by2 <= 4; by2 = (byte)(by2 + 1)) {
                if (this.a(by2, er2) != er2) continue;
                this.c(by2);
                return true;
            }
        }
        return super.a(er2);
    }

    public final int b() {
        return this.a.b();
    }

    public final short a() {
        int n2;
        int n3 = n2 = ((ar)this).d == 4 ? this.a.a(true) : this.a.a(false);
        if (!this.a.b && this.i) {
            return (short)((n2 << 2) / 5);
        }
        return (short)n2;
    }
}

