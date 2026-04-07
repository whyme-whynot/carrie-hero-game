/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class bo
extends r {
    private static cx a;
    private static cw b;
    private static cw c;
    private int e;
    private int f = rpg.a.c;
    private int g = rpg.a.d + 1;
    private int h = 5;
    private boolean e = 0;

    public bo(o o2) {
        super(o2, (byte)6, (byte)1, (byte)1);
        ((o)this).b = true;
        a = new cx("/t/j");
        b = cw.a("/gunsword.png");
        c = cw.a("/wizard.png");
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.a = ed.j;
            a = null;
            b = null;
            c = null;
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.a(((o)this).a)) {
                ed.b = ((o)this).a;
                ed.a(0);
                b = null;
                c = null;
            } else {
                ((o)this).b = new cd((o)this, a.a(4), '\u0000');
            }
            return true;
        }
        if (this.d(n2, n3)) {
            this.h = 0;
            this.e = 0;
            this.e = o.i(n2, n3);
        }
        return true;
    }

    protected final void a(dd dd2) {
        rpg.a.a(dd2, true);
        ed.b = ((o)this).a;
        this.a(dd2, (byte)(((o)this).a + 6));
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.f.b, rpg.e.i.a(4), 0, 1);
        if (((o)this).b != null && ((o)this).b) {
            this.b(dd2);
        }
        o.a(dd2, 3);
    }

    protected final void b(dd dd2) {
        dd2.b(((o)this).a, this.g - 33, 160, 44);
        dd2.a(0);
        dd2.a(((o)this).a, this.g - 33, 160, 44);
        int n2 = (((o)this).a + ((o)this).b - 1) % ((o)this).b;
        int n3 = (((o)this).a + 1) % ((o)this).b;
        if (this.h == 5) {
            rpg.e.a.a((byte)8, (byte)1, 0, this.f, this.g);
            bo.a(this.f - 35, this.g - 5, n3);
            bo.a(this.f + 35, this.g - 5, n2);
            if (((o)this).a >= 4) {
                int n4 = this.g;
                int n5 = this.f;
                int n6 = this.e;
                n3 = ((o)this).a;
                bo bo2 = this;
                if (n3 == 4) {
                    if (!ed.g) {
                        bo.a(n5, n4, n3);
                    } else if (b != null) {
                        int n7 = rpg.a.a.a();
                        n3 = rpg.a.a.b();
                        int n8 = rpg.a.a.c();
                        int n9 = rpg.a.a.d();
                        rpg.a.a.c(n5 - 28, n4 - 26, 42, 42);
                        int n10 = 0;
                        int n11 = 0;
                        if (n6 < 3) {
                            n10 = n6 == 0 ? 0 : (n6 == 1 ? 42 : 84);
                        } else if (n6 < 6) {
                            n11 = 42;
                            n10 = n6 == 3 ? 0 : (n6 == 4 ? 42 : 84);
                        } else if (n6 < 8) {
                            n11 = 84;
                            n10 = n6 == 6 ? 0 : 42;
                        } else {
                            n6 = 0;
                        }
                        rpg.a.a.a(b, n5 - 28 - n10, n4 - 26 - n11, 0);
                        rpg.a.a.b(n7, n3, n8, n9);
                    }
                } else if (n3 == 5) {
                    if (!ed.h) {
                        bo.a(n5, n4, n3);
                    } else if (c != null) {
                        int n12 = rpg.a.a.a();
                        n3 = rpg.a.a.b();
                        int n13 = rpg.a.a.c();
                        int n14 = rpg.a.a.d();
                        rpg.a.a.c(n5 - 17, n4 - 22, 27, 27);
                        int n15 = 0;
                        int n16 = 0;
                        if (n6 < 3) {
                            n15 = n6 == 0 ? 0 : (n6 == 1 ? 27 : 54);
                        } else if (n6 < 6) {
                            n16 = 27;
                            n15 = n6 == 3 ? 0 : (n6 == 4 ? 27 : 54);
                        } else if (n6 < 8) {
                            n16 = 54;
                            n15 = n6 == 6 ? 0 : 27;
                        } else {
                            n6 = 0;
                        }
                        rpg.a.a.a(c, n5 - 17 - n15, n4 - 22 - n16, 0);
                        rpg.a.a.b(n12, n3, n13, n14);
                    }
                }
                this.e = n6 + 1;
            } else {
                this.e = rpg.e.a.a(((o)this).a, (byte)1, this.e, this.f, this.g) + 1;
            }
        } else if (this.e) {
            int n17 = (n2 + ((o)this).b - 1) % ((o)this).b;
            bo.a(this.f - 70 + 7 * this.h, this.g - 5, n3);
            bo.a(this.f + 7 * this.h, this.g - this.h, n2);
            bo.a(this.f + 35 + 7 * this.h, this.g - 5, n17);
            bo.a(this.f - 35 + 7 * this.h, this.g - 5 + this.h, (int)((o)this).a);
        } else {
            int n18 = (n3 + 1) % ((o)this).b;
            bo.a(this.f - 35 - 7 * this.h, this.g - 5, n18);
            bo.a(this.f - 7 * this.h, this.g - this.h, n3);
            bo.a(this.f + 70 - 7 * this.h, this.g - 5, n2);
            bo.a(this.f + 35 - 7 * this.h, this.g - 5 + this.h, (int)((o)this).a);
        }
        if (this.h < 5) {
            ++this.h;
        }
    }

    private static void a(int n2, int n3, int n4) {
        if (n4 >= 6) {
            return;
        }
        if (n4 >= 4) {
            if (n4 == 4) {
                if (b != null) {
                    n4 = rpg.a.a.a();
                    int n5 = rpg.a.a.b();
                    int n6 = rpg.a.a.c();
                    int n7 = rpg.a.a.d();
                    rpg.a.a.c(n2 - 28, n3 - 26, 42, 42);
                    rpg.a.a.a(b, n2 - 112, n3 - 110, 0);
                    rpg.a.a.b(n4, n5, n6, n7);
                    return;
                }
            } else if (n4 == 5 && c != null) {
                n4 = rpg.a.a.a();
                int n8 = rpg.a.a.b();
                int n9 = rpg.a.a.c();
                int n10 = rpg.a.a.d();
                rpg.a.a.c(n2 - 17, n3 - 22, 27, 27);
                rpg.a.a.a(c, n2 - 71, n3 - 76, 0);
                rpg.a.a.b(n4, n8, n9, n10);
                return;
            }
        } else {
            rpg.e.a.a((byte)(n4 + 4), (byte)1, 0, n2, n3);
        }
    }

    static {
        b = null;
        c = null;
    }
}

