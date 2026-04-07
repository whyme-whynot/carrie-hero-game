/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class co
extends bz {
    private byte g = 0;
    private byte[] b;
    private byte h = 1;
    private byte i = 0;
    private byte j = 0;
    private static bt[] a = new bt[2];
    private boolean e;
    private ba a = null;
    private cx b = new cx("/t/ni");

    public co(o o2) {
        super(o2);
        this.a();
        co.a[1] = ed.a((byte)0);
        this.e = false;
    }

    private void a() {
        this.g = 0;
        this.d();
        ((o)this).b = new cf(this, this.b.a(0), this.b.a(1, 2));
    }

    public final void d() {
        super.d();
        rpg.a.a = true;
    }

    private void g() {
        this.b = this.b.a(3 + this.h);
    }

    private static void a(byte by2, int n2) {
        for (int i2 = 0; i2 <= n2; ++i2) {
            a[0].a(ba.a(by2, (byte)i2), 1);
        }
    }

    private void h() {
        co.a[0] = null;
        co.a[0] = new bt(28);
        switch (this.h) {
            case 0: {
                this.j = (byte)5;
                if (this.i > this.j) {
                    this.i = (byte)(this.j - 1);
                }
                if (this.i == 0) {
                    co.a((byte)0, 13);
                    co.a((byte)1, 13);
                    return;
                }
                if (this.i == 1) {
                    co.a((byte)2, 13);
                    co.a((byte)3, 13);
                    return;
                }
                if (this.i == 2) {
                    co.a((byte)4, 13);
                    return;
                }
                if (this.i == 3) {
                    co.a((byte)5, 13);
                    return;
                }
                co.a((byte)6, 13);
                return;
            }
            case 1: {
                this.j = (byte)5;
                if (this.i > this.j) {
                    this.i = (byte)(this.j - 1);
                }
                if (this.i == 0) {
                    co.a((byte)10, 13);
                    return;
                }
                if (this.i == 1) {
                    co.a((byte)12, 13);
                    co.a((byte)13, 13);
                    return;
                }
                if (this.i == 2) {
                    co.a((byte)8, 13);
                    co.a((byte)9, 13);
                    return;
                }
                if (this.i == 3) {
                    co.a((byte)14, 13);
                    co.a((byte)15, 13);
                    return;
                }
                co.a((byte)7, 13);
                return;
            }
            case 2: {
                this.j = (byte)3;
                if (this.i > this.j) {
                    this.i = (byte)(this.j - 1);
                }
                if (this.i == 0) {
                    co.a((byte)20, 8);
                    return;
                }
                if (this.i == 1) {
                    co.a((byte)16, 11);
                    return;
                }
                co.a((byte)17, 15);
                return;
            }
            case 3: {
                this.j = (byte)3;
                if (this.i > this.j) {
                    this.i = (byte)(this.j - 1);
                }
                if (this.i == 0) {
                    co.a[1] = ed.a((byte)0);
                    return;
                }
                if (this.i == 1) {
                    co.a[1] = ed.a((byte)18);
                    return;
                }
                co.a[1] = ed.a((byte)19);
            }
        }
    }

    private void a(ba ba2, byte by2) {
        ba2 = ba.a(ba2.a, ba2.b);
        if (ed.a(ba2.a).a(ba2, (int)by2) <= 0) {
            this.f = (byte)15;
            ((bz)this).a = ((bz)this).a.a(6);
            return;
        }
        this.f = (byte)15;
        ((bz)this).a = this.b.a(21);
        ed.e(0 - ba2.a * by2);
    }

    final void a(byte by2, byte by3) {
        this.c();
        this.d();
        if (by2 == -1 && by3 == -1) {
            this.f = (byte)15;
            ((bz)this).a = this.b.a(20);
            return;
        }
        if (by2 == -2 && by3 == -2) {
            by3 = 0;
        }
        if (this.g == 0) {
            this.g = 1;
            this.e = false;
            this.i = 0;
            ((o)this).a = 0;
            this.h = by3 == 0 ? (byte)0 : (byte)3;
            this.g();
            this.h();
            return;
        }
        if (this.g == 2) {
            if (by3 == 0) {
                if (this.h < 3) {
                    if (ed.e < this.a.a) {
                        if (ey.f) {
                            this.f = (byte)15;
                            ((bz)this).a = this.b.a(20);
                        } else {
                            ((o)this).b = new ci(this);
                            ((ci)((o)this).b).g();
                        }
                        cs.a(61, "No money");
                        cs.a(62, "Confirm yes");
                    } else if (this.a.a == 20) {
                        ((o)this).b = new dg(this, 99, 1, this.a.a, true, ((bz)this).a.a(7));
                        this.g = (byte)3;
                    } else {
                        this.a(this.a, (byte)1);
                    }
                } else {
                    if (this.a.c > 1) {
                        ((o)this).b = new dg(this, this.a.c, 1, this.a.a / 10, false, ((bz)this).a.a(7));
                        this.g = (byte)3;
                    } else {
                        ed.a(this.a.a).b(this.a.a, this.a.b, 1);
                        ed.e(this.a.a / 10);
                        this.f = (byte)15;
                        ((bz)this).a = this.b.a(22);
                    }
                    if (this.a.a == 20) {
                        ce.d = true;
                    }
                }
                this.d();
            }
            return;
        }
        if (this.g == 3) {
            if (by3 > 0) {
                if (this.h < 3) {
                    this.a(this.a, by3);
                } else {
                    ed.a(this.a.a).b(this.a.a, this.a.b, by3);
                    while (by3 > 0) {
                        ed.e(this.a.a / 10);
                        by3 = (byte)(by3 - 1);
                    }
                    this.f = (byte)15;
                    ((bz)this).a = this.b.a(22);
                }
                ce.d = true;
                this.d();
            }
            return;
        }
        eb.e();
        this.d();
    }

    final boolean a(int n2, int n3) {
        if (this.f > 0) {
            this.f = 0;
            ((bz)this).a = null;
            ce.c = true;
            return true;
        }
        if (o.g(n2, n3)) {
            ce.c = true;
            if (this.g == 0) {
                if (((o)this).a != null) {
                    ((o)this).a.c();
                    return true;
                }
                eb.e();
                this.d();
                return true;
            }
            if (this.g == 2 || this.g == 3) {
                if (((o)this).b != null && ((o)this).b instanceof ci && this.b(n2, n3)) {
                    return true;
                }
                this.g = 1;
                this.c();
                return true;
            }
        }
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            this.a();
            this.d();
            return true;
        }
        if (n3 == 49) {
            if (this.h < 3) {
                this.h = (byte)((this.h + 3 - 1) % 3);
            }
            this.h();
            this.g();
            return true;
        }
        if (n3 == 51) {
            if (this.h < 3) {
                this.h = (byte)((this.h + 1) % 3);
            }
            this.h();
            this.g();
            return true;
        }
        if (this.e) {
            if (o.i(n2, n3)) {
                this.e = false;
            } else if (n2 == 1 || n3 == 50) {
                this.i = (byte)((this.i + this.j - 1) % this.j);
                this.h();
            } else if (n2 == 6 || n3 == 56) {
                this.i = (byte)((this.i + 1) % this.j);
                this.h();
            }
        } else {
            if (o.f(n2, n3)) {
                this.a = a[this.h < 3 ? 0 : 1].a(((o)this).a);
                if (this.a == null) {
                    return true;
                }
                if (this.a.c()) {
                    this.f = (byte)15;
                    ((bz)this).a = this.b.a(23);
                    this.d();
                } else {
                    byte[][] byArrayArray = new byte[2][];
                    byte[][] byArrayArray2 = byArrayArray;
                    byArrayArray[0] = rpg.d.o;
                    byArrayArray2[1] = rpg.d.p;
                    byte[] byArray = this.b.a(this.h < 3 ? 18 : 19);
                    if (this.h < 3 && this.a instanceof bx && !em.a(this.a)) {
                        byArray = rpg.g.a(rpg.d.L, byArray);
                    }
                    ((o)this).b = new cf(this, byArray, byArrayArray2);
                    this.g = (byte)2;
                    this.d();
                }
                ce.c = true;
                return true;
            }
            this.e(n2, n3);
            if (((o)this).a % ((o)this).c == 0 && this.j > 1 && o.h(n2, n3)) {
                this.e = true;
                return true;
            }
            this.d(n2, n3);
        }
        return true;
    }

    protected final void a(dd dd2) {
        ed.a.c();
        o.a(dd2, 3);
        if (this.g == 0) {
            return;
        }
        this.a(dd2, false, true, this.b, this.h < 3);
        if (this.h < 3) {
            this.a(dd2, this.j, this.i, this.e);
        } else {
            this.a(dd2, this.i, this.e, (int)this.j, true);
        }
        int n2 = ((o)this).b + 80;
        int n3 = ((o)this).a + 8;
        o.a(dd2, ((o)this).a, n2, 16);
        this.a(dd2, a[this.h < 3 ? 0 : 1]);
        int n4 = ((o)this).b + 174 - 11;
        ba ba2 = a[this.h < 3 ? 0 : 1].a(((o)this).a);
        if (!this.e) {
            this.b(dd2);
        }
        if (ba2 != null) {
            this.a(dd2, ((o)this).a, n2 + 2, ba2);
        }
        dd2.a(3550755);
        dd2.a(n3, n4, 55, 11);
        dd2.a(n3 + 1, n4 - 1, 53, 1);
        if (ba2 != null) {
            this.b(dd2, n3 + 55 - 4, n4 + 2, this.h >= 3 ? ba2.a / 10 : ba2.a);
        }
        dd2.b(((o)this).a, ((o)this).b, 160, 174);
        dd2.a(3550755);
        this.b(dd2, ((o)this).a + 111, n4 + 2, ed.e);
        if (this.f > 0) {
            bz.a(dd2, ((o)this).a, ((o)this).b, ((bz)this).a, 1);
            this.d();
        }
    }
}

