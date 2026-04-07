/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class cr
extends cb {
    private static final byte[] c = new byte[]{4, 6};
    private p a;

    public cr(o o2) {
        super(o2, cb.g, (byte)4, cb.f);
        this.e = 0;
        this.a = ((cb)this).a.a();
        this.i = 0;
        this.j = (byte)5;
        this.h = (byte)(this.h + 1);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            if (this.h) {
                this.h = false;
                ((cb)this).a.i();
            }
            ((o)this).a.a = (byte)6;
            ((o)this).a.c();
            return true;
        }
        if (this.e) {
            if (n2 == 1 || n3 == 50) {
                this.e = false;
                this.f = true;
            } else if (!this.a(n2, n3, (byte)2)) {
                return true;
            }
            return true;
        }
        if (this.f) {
            if (n2 == 1 || n2 == 8 || n3 == 50 || n3 == 53) {
                ((o)this).a = c[this.i];
                this.f = false;
                return true;
            }
            return this.b(n2, n3, (byte)2);
        }
        if (o.f(n2, n3)) {
            if (this.e == 0) {
                return this.a(true, (byte)2);
            }
            cr cr2 = this;
            n3 = ((o)cr2).a < 2 ? 1 : 0;
            byte by2 = (byte)(n3 != 0 ? ((o)cr2).a : ((o)cr2).a - 2);
            byte by3 = cr2.a(by2, n3 != 0);
            n3 = by3;
            if (by3 >= 0 && (by2 = cr2.a.b(n3)) >= 0) {
                if (((o)cr2).a < 2) {
                    if (cr2.i && by2 < cr2.j) {
                        cr2.a(bh.a.a(24, 28, 25));
                    } else {
                        cr2.a(bh.a.a(28, 25));
                    }
                } else if (cr2.i && by2 < cr2.j) {
                    if (by2 == 0) {
                        cr2.a(bh.a.a(24, 25));
                    } else {
                        cr2.a(bh.a.a(new int[]{24, 33, 34, 25}));
                    }
                } else if (by2 == 0) {
                    cr2.a(n3, by2, false, false);
                } else {
                    cr2.a(bh.a.a(new int[]{33, 34, 25}));
                }
            }
            return true;
        }
        if (this.a(n2, n3, c[this.i] + 2, true)) {
            return true;
        }
        if (this.d(n2, n3)) {
            return true;
        }
        return true;
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 6) {
            by2 = ((o)this).a < 2 ? (byte)1 : 0;
            byte by4 = ((o)this).a;
            if (by2 == 0) {
                by4 = (byte)(by4 - 2);
            }
            by2 = this.a(by4, by2 != 0);
            by4 = this.a(by2);
            if (this.e == 0) {
                this.a(by3, by2, by4, (byte)2, false);
                return;
            }
            this.b(by3, by2, by4, (byte)2, false);
        }
    }

    protected final void a(dd dd2) {
        int n2 = ((o)this).b + 13;
        int n3 = n2 + 16;
        this.a(dd2, n2, n3, (byte)2);
        if (this.e == 0) {
            for (n2 = 0; n2 < 2; ++n2) {
                if (ed.b[n2 + 2] < 0) continue;
                o.b(dd2, 7 + (n2 << 1), ((o)this).a + 1 + n2 * 80, n3 + 10, 4, 0);
            }
        }
        n2 = ((o)this).a + 65;
        n3 = ((o)this).b + 174 - 14 - 1;
        dd2.a(0);
        o.c(dd2, n2, n3, 35, 14);
        dd2.a(16755968);
        ah.a(dd2, n2 + 3, n3, rpg.g.a(rpg.d.s, ("" + (this.i + 1)).getBytes()), 0);
        this.a(dd2, (byte)2);
    }

    final byte a(byte by2, boolean bl2) {
        if (!bl2) {
            if (by2 < c[this.i]) {
                return (byte)(by2 + this.i * c[0]);
            }
            return -2;
        }
        if (this.e == 0) {
            return this.b[by2 + 2];
        }
        return this.b[by2];
    }

    final byte a(byte by2) {
        if (this.e == 1) {
            return this.a.b(by2);
        }
        return this.a.a(by2);
    }

    final boolean a(byte by2) {
        if (by2 < 0) {
            return false;
        }
        if (this.e == 0) {
            return ed.a(by2, false);
        }
        return this.a.c(by2);
    }

    final void a() {
        this.b = this.e == 0 ? ed.b : this.a.a;
        ((cb)this).a = this.e == 1 ? bh.c : bh.b;
        this.g = false;
    }

    final void g() {
        bh.b = new cx("/t/sa");
        bh.c = new cx("/t/sp");
    }

    protected final void c(byte by2) {
        this.i();
        by2 = this.e == 0 ? (byte)(this.a.a(by2) ? 1 : 0) : (byte)(this.a.b(by2) ? 1 : 0);
        if (by2 != 0) {
            this.a(bh.a.a(58));
        }
    }

    protected final void b(byte by2, byte by3) {
        this.a.a((int)by2, by3);
        this.h = true;
    }

    protected final void h() {
        this.a.a((int)((o)this).a);
        this.h = true;
    }

    protected final void a(dd dd2, byte by2, int n2, int n3) {
        dd2.a(rpg.e.g[by2], n2, n3, 20);
    }
}

