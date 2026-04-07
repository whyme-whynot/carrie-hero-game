/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class et
extends bz {
    private ba a;
    private int e;
    private int f = 0;
    private int g;
    private boolean e = false;
    private byte g = 0;
    private bt a;
    private long a = 0L;
    private byte[] b;
    private cx b = new cx("/t/nb");

    public et(o o2) {
        super(null);
        this.a = ed.a();
        this.b = this.b.a(0);
        this.g = ed.a((byte)20).a((byte)20, (byte)0);
        ce.c = true;
    }

    protected final boolean a(ba ba2) {
        if (ba2 != null) {
            return ba2.b();
        }
        return false;
    }

    private static int a(ba ba2) {
        ba2 = (bx)ba2;
        for (int i2 = 0; i2 < ((bx)ba2).c.length && ((bx)ba2).c[i2] != -3; ++i2) {
            if (((bx)ba2).c[i2] != -2) continue;
            return (i2 + 1) * (i2 + 1);
        }
        return -1;
    }

    private static int b(ba ba2) {
        ba2 = (bx)ba2;
        for (int i2 = 0; i2 < ((bx)ba2).c.length && ((bx)ba2).c[i2] != -3; ++i2) {
            if (((bx)ba2).c[i2] != -2) continue;
            return (i2 + 1) * 100 * (((bx)ba2).e + 1);
        }
        return -1;
    }

    final void a(byte by2, byte by3) {
        this.c();
        this.d();
        if (by2 == -1 && by3 == -1) {
            ((bz)this).f = (byte)15;
            ((bz)this).a = ((bz)this).a.a(5);
            return;
        }
        if (by2 == -2 && by3 == -2) {
            if (this.e > ed.e) {
                if (ey.f) {
                    ((bz)this).f = (byte)15;
                    ((bz)this).a = ((bz)this).a.a(5);
                    return;
                }
                ((o)this).b = new ci(this);
                ((ci)((o)this).b).g();
                cs.a(61, "No money");
                cs.a(62, "Confirm yes");
                return;
            }
            if (this.f > this.g) {
                ((bz)this).f = (byte)15;
                ((bz)this).a = this.b.a(4);
                return;
            }
            bx bx2 = (bx)this.a;
            by3 = 0;
            for (int i2 = 0; i2 < bx2.c.length; ++i2) {
                if (bx2.c[i2] != -2) continue;
                by3 = 1;
            }
            if (by3 != 0) {
                this.a = 15L;
                ((bz)this).a = this.b.a(5);
                return;
            }
            ((bz)this).f = (byte)15;
            ((bz)this).a = ((bz)this).a.a(8);
        }
    }

    final boolean a(int n2, int n3) {
        if (((o)this).b != null && ((o)this).b instanceof ci && this.b(n2, n3)) {
            return true;
        }
        if (this.a > 0L) {
            return true;
        }
        if (((bz)this).f > 0) {
            ((bz)this).a = null;
            this.a = 0L;
            ((bz)this).f = 0;
            this.d();
            return true;
        }
        this.d();
        if (this.e) {
            if (o.g(n2, n3)) {
                this.e = false;
                return true;
            }
            if (o.f(n2, n3)) {
                this.a = this.a.a(((o)this).a);
                if (!this.a(this.a)) {
                    this.a = null;
                    return true;
                }
                if (this.a != null) {
                    this.e = et.b(this.a);
                    this.f = et.a(this.a);
                }
                this.e = false;
                return true;
            }
            this.d(n2, n3);
            this.e(n2, n3);
        } else {
            if (n3 == 50 || n2 == 1) {
                this.g = (byte)((this.g + 1) % 2);
            } else if (n3 == 56 || n2 == 6) {
                this.g = (byte)((this.g + 1) % 2);
            }
            if (o.f(n2, n3)) {
                if (this.g == 0) {
                    this.e = true;
                } else if (this.a == null) {
                    ((bz)this).f = (byte)15;
                    ((bz)this).a = this.b.a(6);
                } else if (this.e > ed.e) {
                    if (ey.f) {
                        ((bz)this).f = (byte)15;
                        ((bz)this).a = ((bz)this).a.a(5);
                    } else {
                        ((o)this).b = new ci(this);
                        ((ci)((o)this).b).g();
                        cs.a(61, "No money");
                        cs.a(62, "Confirm yes");
                    }
                } else if (this.f > this.g) {
                    ((bz)this).f = (byte)15;
                    ((bz)this).a = this.b.a(4);
                } else {
                    bx bx2 = (bx)this.a;
                    n3 = 0;
                    for (int i2 = 0; i2 < bx2.c.length; ++i2) {
                        if (bx2.c[i2] != -2) continue;
                        n3 = 1;
                    }
                    if (n3 != 0) {
                        this.a = 15L;
                        ((bz)this).a = this.b.a(5);
                    } else {
                        ((bz)this).f = (byte)15;
                        ((bz)this).a = ((bz)this).a.a(8);
                    }
                }
            } else if (o.g(n2, n3)) {
                eb.e();
                ce.c = true;
            }
        }
        return true;
    }

    public final void d() {
        super.d();
        rpg.a.a = true;
    }

    protected final void a(dd dd2) {
        int n2;
        ed.a.c();
        this.a(dd2, false, true, this.b, false);
        o.a(dd2, 3);
        if (this.e) {
            this.a(dd2, (byte)0, false, 1, true);
            int n3 = ((o)this).b + 80;
            o.a(dd2, ((o)this).a, n3, 16);
            this.a(dd2, this.a);
            n2 = ((o)this).b + 174 - 11;
            this.b(dd2);
            ba ba2 = this.a.a(((o)this).a);
            if (ba2 != null) {
                this.a(dd2, ((o)this).a, n3 + 2, ba2);
            }
            dd2.b(((o)this).a, ((o)this).b, 160, 174);
            dd2.a(3550755);
            this.b(dd2, ((o)this).a + 111, n2 + 2, ed.e);
        } else {
            o.c(dd2, ((o)this).a + 73, ((o)this).b + 15, 14, 14, 0);
            if (this.a != null) {
                this.a.a(dd2, ((o)this).a + 73, ((o)this).b + 15);
            }
            if (this.g == 0) {
                bz.b(dd2, ((o)this).a + 73, ((o)this).b + 15);
            }
            o.a(dd2, ((o)this).a, ((o)this).b + 31, 16);
            this.a(dd2, ((o)this).a, ((o)this).b + 31 + 2, this.a);
            this.a(dd2, ((o)this).a, ((o)this).b + 31 + 2 + 80, this.b.a(1), this.g, this.f);
            this.a(dd2, ((o)this).a, ((o)this).b + 31 + 2 + 80 + 15, this.b.a(2), ed.e, this.e);
            this.a(dd2, ((o)this).a + 3, ((o)this).b + 174 - 16, 154, this.b.a(3), this.g == 1);
        }
        if (this.a > 0L || ((bz)this).f > 0) {
            if (this.a == 1L) {
                int n4;
                block10: {
                    ba ba3 = this.a;
                    ba3 = (bx)ba3;
                    for (n2 = 0; n2 < ((bx)ba3).c.length && ((bx)ba3).c[n2] != -3; ++n2) {
                        if (((bx)ba3).c[n2] != -2) continue;
                        ((bx)ba3).c[n2] = -1;
                        n4 = 0;
                        break block10;
                    }
                    n4 = 5;
                }
                int n5 = n4;
                ((bz)this).a = ((bz)this).a.a(n5 + 3);
                ed.a((byte)20).b((byte)20, (byte)0, this.f);
                this.g = ed.a((byte)20).a((byte)20, (byte)0);
                ed.e -= this.e;
                this.e = et.b(this.a);
                this.f = et.a(this.a);
                this.a = 0L;
                ((bz)this).f = (byte)15;
            } else if (this.a > 0L) {
                --this.a;
            }
            bz.a(dd2, ((o)this).a, ((o)this).b, ((bz)this).a, 1);
            this.d();
        }
    }

    private void a(dd dd2, int n2, int n3, byte[] byArray, int n4, int n5) {
        o.c(dd2, n2 + 3, n3, 80, 14, 3550755);
        dd2.a(15723216);
        ah.a(dd2, n2 + 3 + 2, n3, byArray, 0);
        if (n5 > 0) {
            dd2.a(n4 < n5 ? 0xFF0000 : 15723216);
            o.b(dd2, n4, n2 + 3 + 80 - 3, n3 + 2, 8, 0);
        } else {
            ah.a(dd2, n2 + 3 + 80 - 3, n3 + 2, ((bz)this).a.a(2), 0, 8);
        }
        o.c(dd2, n2 + 3 + 80 + 2, n3, 72, 14, 3550755);
        dd2.a(15723216);
        if (n5 > 0) {
            o.b(dd2, n5, n2 + 3 + 80 + 2 + 72 - 3, n3 + 2, 8, 0);
            return;
        }
        ah.a(dd2, n2 + 3 + 80 + 2 + 72 - 3, n3 + 2, ((bz)this).a.a(2), 0, 8);
    }
}

