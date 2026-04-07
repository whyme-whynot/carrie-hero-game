/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class x
extends ak {
    private byte[] ab = rpg.e.a(ak.a, 0);
    private byte[] ac = rpg.e.a(ak.a, 1);
    private int f;
    private int j;
    private boolean j = false;

    public x(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[by2].a);
        this.b = rpg.e.a(ak.a, 2);
        this.c = rpg.e.a(ak.a, 3);
        this.d = rpg.e.a(ak.a, 4);
        this.a(this.ac);
        this.b = 2;
        this.a = this.b[this.b];
        this.j = false;
        this.h = 0;
        ((l)this).a = this.c[this.a];
        this.j = this.f = this.i * 10 / 100;
    }

    protected final void l() {
        if (((ar)this).b != 30) {
            super.l();
            return;
        }
        if (this.j()) {
            this.a((byte)1);
        }
    }

    protected final int c() {
        if (this.l()) {
            return this.i;
        }
        return this.j;
    }

    private boolean l() {
        return this.j <= 0;
    }

    protected final int d() {
        if (this.l()) {
            return this.h;
        }
        return this.f;
    }

    /*
     * Enabled aggressive block sorting
     */
    protected final void k() {
        if (((l)this).a <= 0 && !this.g) {
            this.z();
            this.a((byte)3);
            return;
        }
        int n2 = this.a((er)this.a);
        int n3 = this.b(this.a);
        int n4 = n2;
        if (this.a.s > this.s) {
            n4 = 0 - n2;
        }
        int n5 = n3;
        if (this.a.t > this.t) {
            n5 = 0 - n3;
        }
        byte by2 = 0;
        byte by3 = 0;
        if (n5 != 0) {
            byte by4 = by2 = n5 > 0 ? (byte)1 : 2;
        }
        if (n4 != 0) {
            byte by5 = by3 = n4 > 0 ? (byte)3 : 4;
        }
        if (n2 < n3) {
            this.c(by2);
            return;
        }
        this.c(by3);
    }

    protected final void a(int n2, int n3) {
        ((cq)this).a.a(this.h, this.h == 1 || this.h == 2 ? ((ar)this).c : (byte)1, ((ar)this).d, n2, n3);
    }

    private final void z() {
        do {
            byte by2 = this.a;
            this.b = (this.b + 1) % this.b.length;
            this.a = this.b[this.b];
            if (by2 == 2 && this.l()) {
                this.b = 1;
                this.a = this.b[this.b];
                this.j = true;
                return;
            }
            if (!this.l() || this.a != 0) continue;
            this.b = 0;
            this.a = this.b[this.b];
            this.j = true;
            return;
        } while (this.a == 2 && !this.l());
    }

    protected final boolean a(int n2) {
        return n2 == this.d[this.a];
    }

    protected final void b() {
        switch (this.a) {
            case 0: {
                this.a(this.ab, this.a(), true);
                return;
            }
            case 1: {
                for (int i2 = 0; i2 < 6; ++i2) {
                    int n2 = this.a.s + (Math.abs(ar.a.nextInt()) & 0xFF) % 4 - 2;
                    int n3 = this.a.t + (Math.abs(ar.a.nextInt()) & 0xFF) % 4 - 2;
                    if (n2 < 0 || n2 >= g.c || n3 < 0 || n3 >= g.d) continue;
                    new v(1, (short)(n2 << 4), (short)(n3 << 4), ((cq)this).a, 16, false, this, 0, 0, 0);
                }
                break;
            }
        }
    }

    protected final void e() {
        if (this.a == 1) {
            new da(((er)this.a).h, ((er)this.a).i, ((cq)this).a);
            new da(((er)this.a).h, ((er)this.a).i, ((cq)this).a);
        }
        this.a((int)this.c[this.a]);
    }

    /*
     * Unable to fully structure code
     */
    protected final void a() {
        switch (this.b) {
            case 0: 
            case 1: 
            case 2: {
                if (this.j > 0) {
                    this.h = this.j != false ? 1 : 0;
                    break;
                }
                v0 = this;
                v1 = 2;
                ** GOTO lbl37
            }
            case 3: {
                switch (this.a) {
                    case 0: {
                        this.h = (byte)(this.j != false ? 6 : 5);
                        this.j = this.j == false;
                        break;
                    }
                    case 1: {
                        this.h = (byte)(this.j > 0 ? 3 : 4);
                        break;
                    }
                    case 2: {
                        this.h = (byte)20;
                        this.j = this.f;
                    }
                }
                break;
            }
            case 4: {
                if (this.j > 0) {
                    this.h = (byte)(this.j != false ? 8 : 7);
                    break;
                }
                v0 = this;
                v1 = 9;
                ** GOTO lbl37
            }
            case 6: 
            case 7: {
                break;
            }
            case 8: {
                break;
            }
            case 30: {
                v0 = this;
                v1 = this.j != false ? 15 : 14;
lbl37:
                // 3 sources

                v0.h = (byte)v1;
            }
        }
        this.g = this.a.a(this.h);
    }

    protected final void a(ar ar2, int n2) {
        if (this.j > 0) {
            this.j -= n2;
            if (this.j <= 0) {
                this.j = 0;
                this.a((byte)30);
                return;
            }
        } else {
            this.i -= n2;
            if (this.i <= 0) {
                this.i = 0;
            }
        }
    }

    protected final void m() {
        ed.a.d(this);
        this.b(this.ac);
    }
}

