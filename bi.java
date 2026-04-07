/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;
import rpg.f;
import rpg.g;

public final class bi
extends r {
    private cx a;
    private byte f;

    public bi() {
        super(null, (byte)6, (byte)1, (byte)1);
        this.b = true;
        if (ed.b == ((o)this).a) {
            this.a(5, 54);
            while (!this.a(((o)this).a)) {
                this.a(5, 54);
            }
        }
        this.a = new cx("/t/j");
        this.f = 0;
        this.b = new cf(this, this.a.a(3), this.a.a(10, 11));
        ce.a();
        ce.e();
    }

    private void a() {
        this.a = null;
        eb.e();
        ce.c = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b != null && this.b instanceof ci && this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3) && this.f <= 1 || this.f >= 7) {
            this.a();
            return true;
        }
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.a(((o)this).a)) {
                byte[] byArray = g.a(rpg.e.d.a(ed.b + 1), this.a.a(5));
                byte[] byArray2 = g.a(rpg.e.d.a(((o)this).a + 1), this.a.a(6));
                byArray = g.a(byArray, byArray2);
                int n4 = ed.a.a() * ed.l * 100;
                byte[] byArray3 = g.a(rpg.d.m, ("" + n4).getBytes());
                byArray3 = g.a(byArray3, rpg.d.n);
                this.b = new cf((o)this, g.a(byArray, byArray3), 3, true);
            } else {
                this.b = new cd((o)this, this.a.a(4), '\u0000');
            }
        } else if (o.h(n2, n3)) {
            ((o)this).a = (byte)((((o)this).a - 1 + this.b) % this.b);
            if (ed.b == ((o)this).a) {
                this.a(n2, n3);
            }
        } else if (o.i(n2, n3)) {
            ((o)this).a = (byte)((((o)this).a + 1) % this.b);
            if (ed.b == ((o)this).a) {
                this.a(n2, n3);
            }
        } else {
            return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == -1 && by3 == -1) {
            this.b = new cd((o)this, this.a.a(9), '\u0000');
            this.f = (byte)8;
            ce.c = true;
            return;
        }
        if (by2 == -2 && by3 == -2) {
            by2 = (byte)3;
            by3 = 0;
        }
        if (by2 == 3) {
            if (this.f == 0) {
                if (by3 != 0) {
                    this.a();
                    return;
                }
                if (ed.e >= 2000) {
                    ed.e -= 2000;
                    ed.a.o();
                    ed.a.p();
                    this.a();
                    return;
                }
                if (ey.f) {
                    this.b = new cd((o)this, this.a.a(9), '\u0000');
                    this.f = (byte)8;
                    return;
                }
                this.b = new ci(this);
                ((ci)this.b).g();
                cs.a(61, "No money");
                cs.a(62, "Confirm yes");
                return;
            }
            if (this.f != 1) {
                if (this.f != 6) return;
                this.a();
                if (by3 != 0) return;
                ed.a((byte)6, (byte)1);
                return;
            }
            if (by3 != 0) return;
            by2 = (byte)(ed.a.a() * ed.l * 100);
            if (ed.e < by2) {
                if (ey.f) {
                    this.b = new cd((o)this, this.a.a(9), '\u0000');
                    this.f = (byte)7;
                    return;
                }
                this.b = new ci(this);
                ((ci)this.b).g();
                cs.a(61, "No money");
                cs.a(62, "Confirm yes");
                return;
            }
            ed.e -= by2;
            if (ed.l < 99) {
                ed.l = (byte)(ed.l + 1);
            }
            bi bi2 = this;
            this.b = new cd((o)bi2, bi2.a.a(7));
            bi2.f = (byte)2;
            return;
        }
        if (this.f != 0) return;
        if (by3 == 0) {
            this.f = 1;
            return;
        }
        this.b = new cf((o)this, this.a.a(12), 3, true);
    }

    protected final void a(dd object) {
        if (this.f == 8 || this.b != null && this.b instanceof ci) {
            ce.a().d();
        }
        o.a((dd)object, 3);
        if (this.f == 0 || this.f == 8) {
            return;
        }
        int n2 = this.a((dd)object, ((o)this).a);
        int n3 = n2 + 2;
        ((dd)object).a(0);
        ((dd)object).a(((o)this).a, n2, 160, 65);
        ((dd)object).a(6379080);
        o.c((dd)object, ((o)this).a - 1, n3, 80, 47);
        o.c((dd)object, ((o)this).a - 1 + 80 + 2, n3, 80, 47);
        n2 = n2 + 47 + 4;
        ((dd)object).a(((o)this).a, n2, 160, 18);
        int n4 = rpg.a.c - 40;
        m.a((dd)object, ed.b, n4, n3 + 26, o.a[ed.b], 0, true, true);
        int n5 = rpg.a.c + 40;
        m.a((dd)object, ((o)this).a, n5, n3 + 26, o.a[((o)this).a], 0, true, this.a(((o)this).a));
        int n6 = ((o)this).a;
        int n7 = 2;
        while (n7 > 0) {
            if ((n6 = (n6 - 1 + 6) % 6) == ed.b) continue;
            --n7;
        }
        for (n7 = 0; n7 < 5; ++n7) {
            m.a((dd)object, (byte)n6, ((o)this).a + 4 + 15 + n7 * 31, n2 + 3, n6 != ((o)this).a ? 3550755 : o.a[n6], 0xFF0000, n6 == ((o)this).a, this.a((byte)n6));
            n6 = (n6 + 1) % this.b;
            if (n6 != ed.b) continue;
            n6 = (n6 + 1) % this.b;
        }
        ((dd)object).a(14597755);
        ah.a((dd)object, rpg.a.c, rpg.f.b, this.a.a(0), 0, 1);
        ah.a((dd)object, n4, n3 + 5, this.a.a(1), 0, 1);
        ah.a((dd)object, n5, n3 + 5, this.a.a(2), 0, 1);
        ((dd)object).a(rpg.e.m, rpg.a.c, n3 + 18, 17);
        object = this;
        ek ek2 = ed.a;
        switch (((bi)object).f) {
            case 2: {
                break;
            }
            case 3: {
                n3 = ed.a() ? 1 : 0;
                ek2.e(((o)object).a);
                if (ed.a() == n3) break;
                ek2.a(ek2.a((byte)0));
                ek2.a(ek2.a((byte)4));
                ek2.a(ek2.a((byte)6));
                break;
            }
            case 4: {
                ek2.a(ek2.a((byte)3));
                ek2.a(ek2.a((byte)5));
                rpg.e.a = rpg.e.a().a();
                break;
            }
            case 5: {
                ((o)object).c();
                ((o)object).b = new cf((o)object, ((bi)object).a.a(8), 3, true);
                break;
            }
            default: {
                return;
            }
        }
        ((bi)object).f = (byte)(((bi)object).f + 1);
        ((o)object).d();
    }
}

