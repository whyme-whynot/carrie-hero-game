/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class eg
extends dz {
    private byte f;
    private boolean g;
    private boolean h;
    private byte g = 0;
    private byte h = 1;
    private bt a;
    private ba a = null;

    public eg(o o2, byte by2) {
        super(o2, (byte)28, (byte)4, (byte)7);
        this.f = by2;
        this.g = this.f == 0;
        this.c((byte)0);
        ((o)this).a = 0;
        this.f();
    }

    private final void c(byte by2) {
        this.g = by2;
        ((o)this).a = 0;
        if (this.g) {
            this.h = (byte)3;
            this.a = by2 == 0 ? ed.a() : (by2 == 2 ? ed.b() : ed.c());
        } else {
            this.h = (byte)dz.a.length;
            this.a = dz.a[this.g];
        }
        eg eg2 = this;
        this.d = (byte)(eg2.a.a / 7);
        ((o)eg2).b = (byte)(eg2.d * ((o)eg2).c);
        if (((o)eg2).a > ((o)eg2).b) {
            ((o)eg2).a = (byte)Math.min(((o)eg2).b - 1, 0);
        }
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.c();
            return true;
        }
        if ((n3 == 49 || n3 == 51) && this.f == 0) {
            eg eg2 = this;
            this.g = !eg2.g;
            eg2.c((byte)0);
            return true;
        }
        if (this.h) {
            if (n3 == 50 || n2 == 1) {
                this.g = (byte)((this.g + (this.h - 1)) % this.h);
            } else if (n3 == 56 || n2 == 6) {
                this.g = (byte)((this.g + 1) % this.h);
            } else {
                if (n3 == 54 || n2 == 5) {
                    ((o)this).a = 0;
                    this.h = false;
                    return true;
                }
                return true;
            }
            this.c(this.g);
            return true;
        }
        if (o.f(n2, n3)) {
            this.a = this.a.a(((o)this).a);
            if (this.f == 1) {
                ((dx)((o)this).a).a = this.a;
                ((o)this).a.c();
            } else if (this.a != null) {
                ((o)this).b = this.g ? new ee((o)this, rpg.e.h.a(48, 50, 16)) : new ee((o)this, rpg.e.h.a(49, 50, 16));
            }
            return true;
        }
        if ((n3 == 52 || n2 == 2) && ((o)this).a % ((o)this).c == 0) {
            this.h = true;
            return true;
        }
        if (this.d(n2, n3)) {
            return true;
        }
        return this.e(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 6) {
            if (this.g) {
                switch (by3) {
                    case 0: {
                        if (this.a.c()) {
                            this.a(rpg.e.h.a(52));
                        }
                        if (!dz.a[this.g].a(this.a.a, this.a.b, this.a.c)) {
                            this.a(rpg.e.h.a(55));
                            return;
                        }
                        if (this.a.c()) return;
                        if (dz.a[this.g].a(this.a, (int)this.a.c) <= 0) return;
                        dz.i();
                        this.a.a(((o)this).a);
                        this.a = null;
                        this.a();
                        ((o)this).b = new cd((o)this, rpg.e.a.a(29), 1);
                        return;
                    }
                    case 1: {
                        eg eg2 = this;
                        if (eg2.a.c()) {
                            eg2.a(rpg.e.h.a(52));
                            break;
                        }
                        if (eg2.a.d()) {
                            ((o)eg2).b = new cf((o)eg2, rpg.e.h.a(51), 4, true, true);
                            return;
                        }
                        eg2.a(rpg.e.h.a(56));
                        break;
                    }
                    case 2: {
                        this.a(this.a);
                    }
                }
                return;
            }
            switch (by3) {
                case 0: {
                    bt bt2 = ed.a(this.a.a);
                    if (!bt2.a(this.a.a, this.a.b, this.a.c)) {
                        this.a(rpg.e.h.a(55));
                        return;
                    }
                    if (bt2.a(this.a, (int)this.a.c) <= 0) return;
                    dz.a[this.g].a(((o)this).a);
                    this.a();
                    dz.i();
                    this.a = null;
                    return;
                }
                case 1: {
                    ((o)this).b = new cf((o)this, rpg.e.h.a(51), 4, true, true);
                    return;
                }
                case 2: {
                    this.a(this.a);
                }
            }
            return;
        }
        if (by2 != 4) return;
        if (by3 != 0) return;
        if (this.g) {
            this.a.a(((o)this).a);
            this.a();
            return;
        }
        dz.a[this.g].a(((o)this).a);
        dz.i();
    }

    protected final void a(dd dd2) {
        this.a(dd2, rpg.e.h.a(this.g ? 47 : 0), true, this.f == 0);
        this.a(dd2, this.g, this.h, this.g ? 3 : dz.a.length, this.g);
        this.a(dd2, this.a, this.g ? this.g : (byte)0, this.h, ((o)this).c, this.d, this.g ? ed.e : dz.f);
    }

    protected final void a(dd dd2, byte by2, int n2, int n3, boolean bl2) {
        dd2.a(0xFFFFFF);
        byte[] byArray = rpg.g.a(rpg.d.s, (" " + by2).getBytes());
        byArray = rpg.g.a(byArray, rpg.d.l);
        ah.a(dd2, n2, n3, byArray, 1);
    }

    protected final void b(dd dd2) {
        if (!this.h) {
            this.e(dd2);
        }
    }
}

