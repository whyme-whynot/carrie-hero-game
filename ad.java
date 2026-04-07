/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class ad
extends cb {
    private final byte[] c = new byte[]{2, 4, 2};

    public ad(o o2) {
        super(o2, cb.g, (byte)4, cb.f);
        this.i = 0;
        byte by2 = ed.b;
        for (byte by3 = 0; by3 < by2; by3 = (byte)(by3 + 1)) {
            this.i = (byte)(this.i + (ek.g(by3) ? 4 : 2));
        }
        this.i = (byte)(this.i / 4);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ad ad2 = this;
            if (ad2.h) {
                ad2.a.a();
                ad2.a.i();
                ad2.h = false;
            }
            ((o)this).a.a = (byte)5;
            ((o)this).a.c();
            return true;
        }
        if (this.e) {
            if ((n2 == 1 || n3 == 50) && this.e == 1) {
                this.e = false;
                this.f = true;
            } else if (!this.a(n2, n3, (byte)3)) {
                return true;
            }
            return true;
        }
        if (this.f) {
            if (n2 == 1 || n2 == 8 || n3 == 50 || n3 == 53) {
                ((o)this).a = (byte)(cb.a[this.e] - 2);
                this.f = false;
            } else {
                this.b(n2, n3, (byte)5);
            }
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.e == 2) {
                ad ad3 = this;
                n3 = ad3.a(((o)ad3).a, false);
                byte by2 = ed.a.a(n3);
                if (ad3.i && by2 < ad3.j) {
                    ad3.a(bh.a.a(24, 25));
                } else {
                    ad3.a(n3, by2, true, true);
                }
                return true;
            }
            if (this.e == 0) {
                return this.a(false, this.c[this.e]);
            }
            ad ad4 = this;
            n3 = ((o)ad4).a < ad4.c[ad4.e] ? 1 : 0;
            byte by3 = (byte)(n3 != 0 ? ((o)ad4).a : ((o)ad4).a - ad4.c[ad4.e]);
            byte by4 = ad4.a(by3, n3 != 0);
            n3 = by4;
            if (by4 >= 0 && (by3 = ad4.a.b(n3)) >= 0) {
                if (((o)ad4).a < ad4.c[ad4.e]) {
                    if (ad4.i && by3 < ad4.j) {
                        ad4.a(bh.a.a(24, 28, 25));
                    } else {
                        ad4.a(bh.a.a(28, 25));
                    }
                } else if (ad4.i && by3 < ad4.j) {
                    if (by3 == 0) {
                        ad4.a(bh.a.a(24, 25));
                    } else {
                        ad4.a(bh.a.a(new int[]{24, 33, 34, 35, 36, 25}));
                    }
                } else if (by3 == 0) {
                    ad4.a(n3, by3, false, true);
                } else {
                    ad4.a(bh.a.a(new int[]{33, 34, 35, 36, 25}));
                }
            }
            return true;
        }
        if (this.a(n2, n3, (int)cb.a[this.e], this.e == 1)) {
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
            if (this.e == 2) {
                by2 = this.a(((o)this).a, false);
                if (by3 == 0) {
                    this.c(by2);
                    return;
                }
                this.a(by2, this.a.a(by2), true, true);
                return;
            }
            by2 = ((o)this).a < this.c[this.e] ? (byte)1 : 0;
            byte by4 = ((o)this).a;
            if (by2 == 0) {
                by4 = (byte)(by4 - this.c[this.e]);
            }
            by2 = this.a(by4, by2 != 0);
            if (this.e == 0) {
                by4 = ed.a.a(by2);
                this.a(by3, by2, by4, this.c[this.e], true);
                return;
            }
            by4 = this.a.b(by2);
            this.b(by3, by2, by4, this.c[this.e], true);
        }
    }

    protected final void c(byte by2) {
        this.i();
        if (this.e != 1) {
            ed.a.a(ed.b, by2);
            return;
        }
        ed.a.a((int)by2);
    }

    protected final void a(dd dd2) {
        int n2 = ((o)this).b + 13;
        int n3 = n2 + 16;
        this.a(dd2, n2, n3, this.c[this.e]);
        if (this.e == 0) {
            for (n2 = 0; n2 < 2; ++n2) {
                if (ed.b[n2] <= 0) continue;
                o.b(dd2, 1 + (n2 << 1), ((o)this).a + 1 + n2 * 80, n3 + 10, 4, 0);
            }
        }
        if (this.e == 2) {
            for (n2 = 1; n2 < 4; ++n2) {
                for (int i2 = 0; i2 < cb.f; ++i2) {
                    int n4 = n3 + 10 + n2 * 29;
                    int n5 = ((o)this).a + 2 + i2 * 80;
                    dd dd3 = dd2;
                    ad ad2 = this;
                    cb.a(dd3, n5, n4, (byte)76, (byte)14, ad2.h, (byte)3, 15723216);
                }
            }
        }
        if (this.e == 1) {
            this.a(dd2, (byte)5);
        }
    }

    final boolean a(byte by2) {
        if (this.e == 0) {
            return ed.a(by2, true);
        }
        return this.a.f(by2);
    }

    final byte a(byte by2) {
        if (this.e == 1) {
            return this.a.b(by2);
        }
        return this.a.a(by2);
    }

    /*
     * WARNING - void declaration
     */
    final byte a(byte by2, boolean bl2) {
        void var2_8;
        if (bl2 && this.e != 2) {
            return this.b[by2];
        }
        byte by3 = by2;
        switch (this.e) {
            case 0: {
                byte by4 = (byte)(by2 + 4);
                break;
            }
            case 1: {
                int n2 = cb.a[this.e] - this.c[this.e];
                byte by5 = (byte)(by2 + this.i * n2);
                break;
            }
            case 2: {
                byte by6 = (byte)(by2 + 10);
            }
        }
        return (byte)var2_8;
    }

    protected final byte b(byte by2) {
        if (this.e != 1) {
            by2 = (byte)(by2 - 4);
        }
        return by2;
    }

    protected final void a() {
        ((o)this).b = cb.g = cb.a[this.e];
        this.d = (byte)4;
        this.b = this.e == 0 ? ed.b : this.a.a;
        this.a = this.e == 1 ? bh.c : bh.b;
        this.g = false;
    }

    final void g() {
        bh.b = new cx("/t/s" + ed.b);
        bh.c = new cx("/t/ps");
    }

    protected final void b(byte by2, byte by3) {
        this.a.a((int)by2, by3);
        this.h = true;
    }

    protected final void h() {
        this.a.l((int)((o)this).a);
        this.h = true;
    }

    protected final void a(dd dd2, byte by2, int n2, int n3) {
        ce.a(by2 + 4, n2, n3);
    }
}

