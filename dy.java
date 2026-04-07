/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class dy
extends m {
    private boolean e;
    private ek a = ed.a;
    private int e = 0;

    public dy(o o2) {
        super(o2, (byte)4, (byte)2, (byte)2);
        this.a.i();
        if (this.a.a > 0) {
            this.e = true;
        }
        this.b = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.a = 1;
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.e) {
                dy dy2 = this;
                if (dy2.e && ((o)dy2).a >= 0 && ((o)dy2).a < 4) {
                    dy2.a.a = (short)(dy2.a.a - 1);
                    if (dy2.a.a <= 0) {
                        dy2.e = false;
                    }
                    dy2.a.h(((o)dy2).a);
                    dy2.a.i();
                    return true;
                }
                return false;
            }
            ((o)this).a.a = 1;
            ((o)this).a.c();
            return true;
        }
        if (!this.e) {
            return true;
        }
        if (this.d(n2, n3)) {
            return true;
        }
        this.e(n2, n3);
        return true;
    }

    protected final void a(dd dd2) {
        int n2;
        int n3 = this.a(dd2, false, true, true, false);
        for (n2 = 0; n2 < 2; ++n2) {
            dd2.a(3550755);
            dd2.a(rpg.a.a - 160 >> 1, n3 + n2 * 77, 160, 22);
            dd2.a(15723216);
            dd2.d(rpg.a.a - 160 >> 1, n3 + n2 * 77 - 1, 159, 23);
        }
        n2 = ((o)this).a + 3;
        n3 = this.b + 29;
        dd2.a(rpg.e.l[0], n2, n3, 20);
        o.b(dd2, this.a.a(), n2 + 42, n3 + 5, 8, 1);
        int n4 = this.a.e((byte)2);
        int n5 = this.a.f((byte)2);
        n2 = ((o)this).a + 54;
        dd2.a(rpg.e.l[1], n2, n3, 20);
        this.b(dd2, ((o)this).a + 160 - 3, n3 + 5, n4, n5, 8, 1);
        dy.a(dd2, ((o)this).a + 3, n3 + 17, 14597755, 154, n4, n5, (byte)2);
        n4 = this.a.e((byte)0);
        n5 = this.a.f((byte)0);
        n2 = ((o)this).a + 3;
        n3 = this.b + 107;
        dd2.a(rpg.e.l[2], n2, n3, 20);
        this.b(dd2, rpg.a.c - 3, n3 + 5, n4, n5, 8, 1);
        dy.a(dd2, ((o)this).a + 1, n3 + 18, 16737370, 78, n4, n5, (byte)0);
        n4 = this.a.e((byte)1);
        n5 = this.a.f((byte)1);
        n2 = rpg.a.c + 3;
        dd2.a(rpg.e.l[3], n2, n3, 20);
        this.b(dd2, ((o)this).a + 160 - 3, n3 + 5, n4, n5, 8, 1);
        dy.a(dd2, rpg.a.c + 1, n3 + 18, 6707967, 78, n4, n5, (byte)1);
        n4 = ((o)this).a + 1;
        n3 = this.b + 132;
        dd2.a(rpg.e.l[4], n4, n3, 20);
        if (ed.b()) {
            this.b(dd2, n4 + 43 + 1, n3 + 5, this.a.b(false), this.a.b(true), 4, 1);
        } else {
            o.b(dd2, this.a.b(false), n4 + 43, n3 + 5, 4, 1);
        }
        n2 = ((o)this).a + 81;
        dd2.a(rpg.e.l[5], n2 + 10, n3, 20);
        o.b(dd2, this.a.a, n2 + 43 + 10, n3 + 5, 4, 1);
        n3 = this.b + 152;
        dd2.a(rpg.e.l[6], n4, n3, 20);
        dy.f(dd2, this.a.b((byte)2), ((o)this).a + 43, n3 + 5, 1);
        n2 = ((o)this).a + 81;
        dd2.a(rpg.e.l[7], n2 + 10, n3, 20);
        dy.f(dd2, this.a.b((byte)0), n2 + 43 + 10, n3 + 5, 1);
        n2 = ((o)this).a + 45;
        n3 = this.b + 59;
        this.a(dd2, n2, n3, (byte)0);
        this.a(dd2, n2 + 53, n3, (byte)1);
        this.a(dd2, n2, n3 += 18, (byte)2);
        this.a(dd2, n2 + 53, n3, (byte)3);
    }

    private void a(dd dd2, int n2, int n3, byte by2) {
        int n4 = (by2 + 3) % 4;
        dd2.b(n2, n3, 26, 14);
        dd2.a(rpg.e.w, n2 - n4 * 26, n3, 20);
        o.b(dd2, this.a.a(by2), n2 + 46, n3 + 3, 8, 1);
    }

    private void b(dd dd2, int n2, int n3, int n4, int n5, int n6, int n7) {
        n7 = dy.a(n4, 1);
        int n8 = n2;
        if (n6 == 8) {
            n8 = n2 - (n7 + 7 + dy.a(n5, 1));
        } else if (n6 == 1) {
            n8 = n2 - (n7 + 7 + dy.a(n5, 1) >> 1);
        }
        o.b(dd2, n4, n8, n3, 4, 1);
        dd2.b(n8 + n7, n3, 7, 7);
        dd2.a(rpg.e.x, n8 + n7 - 7, n3, 20);
        o.b(dd2, n5, n8 + n7 + 7, n3, 4, 1);
    }

    private static int a(int n2, int n3) {
        cw cw2 = n3 == 0 ? rpg.e.s : rpg.e.h[n3 - 1];
        int n4 = cw2.a() / 10 - 1;
        int n5 = 0;
        do {
            n5 += n4;
        } while ((n2 /= 10) != 0);
        return n5;
    }

    private static void f(dd dd2, int n2, int n3, int n4, int n5) {
        o.b(dd2, n2, n3 + 8, n4, 8, 1);
        dd2.b(n3 + 10, n4, 7, 7);
        dd2.a(rpg.e.x, n3 + 10, n4, 20);
        dd2.b(0, 0, rpg.a.a, rpg.a.b);
    }

    private static void a(dd dd2, int n2, int n3, int n4, int n5, int n6, int n7, byte by2) {
        dd2.a(0);
        dd2.a(n2, n3, n5, 3);
        n5 = (n5 - 2 - 6) * n6 / n7;
        if (n5 > 0) {
            dd2.a(n4);
            dd2.e(n2 + 1, n3 + 1, n2 + 1 + n5, n3 + 1);
        }
        dd2.a(rpg.e.m[by2], n2 + 1 + n5, n3, 20);
    }

    protected final void b(dd dd2) {
        int n2;
        int n3;
        if (this.e) {
            n3 = ((o)this).a / 2;
            n2 = ((o)this).a % 2;
            this.a(dd2, ((o)this).a + 45 + n2 * 53 + 30, this.b + 59 + n3 * 18 + 1, 18, 11);
        }
        dd2.b(((o)this).a + 25 - 24, this.b + 80 - 26, 40, 38);
        o.b(dd2, ((o)this).a, this.b + 13, 160, 161);
        n3 = ((o)this).a + 25;
        n2 = this.b + 80;
        dd2.a(rpg.e.e[0], n3, n2 + 6, 33);
        this.e = rpg.e.a.a(this.a.a, (byte)2, this.e, n3, n2) + 1;
        if (this.e) {
            dd2.a(3550755);
            dd2.a(n3 -= 13, n2, 26, 12);
            dd2.a(15723216);
            dd2.d(n3, n2, 26, 12);
            dd2.a(rpg.e.c[0], n3 + 2, n2 + 2, 20);
            o.b(dd2, this.a.a, n3 + 26 - 2, n2 + 3, 8, 0);
        }
    }
}

