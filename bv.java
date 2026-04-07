/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class bv
extends ea {
    private byte f = 0;
    private bx a = null;
    private bx b;
    private boolean h = false;

    public bv(o o2, byte by2) {
        super(o2, (byte)12, (byte)3, (byte)4);
        this.f = by2;
        this.e = 0;
        this.h = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            byte by2;
            bv bv2 = this;
            ek ek2 = ed.a;
            if (bv2.a != null) {
                ek2.a(bv2.a);
                bv2.a = null;
            }
            if ((by2 = ea.b[bv2.f]) >= 0) {
                bx bx2 = (bx)ed.a().a(by2);
                ek2.a(bv2.f, bx2);
            }
            ek2.i();
            ((o)this).a.a = this.f;
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            n2 = ((o)this).a + this.e * 12;
            bx bx3 = this.a(n2);
            if (bx3 == null) {
                return true;
            }
            ((o)this).b = new ee(this, bh.a.a(39, 25), 1);
            return true;
        }
        if (n3 == 52 || n2 == 2) {
            if (this.e) {
                this.e = (this.e + ((ea)this).f - 1) % ((ea)this).f;
            } else if (((ea)this).f) {
                ((ea)this).f = false;
            } else if (((ea)this).f > 1 && ((o)this).a % 4 == 0) {
                this.e = true;
            } else {
                this.b((byte)3);
                this.h = true;
            }
            return true;
        }
        if (n3 == 54 || n2 == 5) {
            if (this.e) {
                this.e = false;
            } else if (((ea)this).f) {
                this.e = (this.e + 1) % ((ea)this).f;
            } else if (((ea)this).f > 1 && ((o)this).a % 4 == 3) {
                ((ea)this).f = true;
            } else {
                this.b((byte)4);
                this.h = true;
            }
            return true;
        }
        if (this.e(n2, n3)) {
            this.h = true;
            return true;
        }
        return true;
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 6) {
            if (by3 == 0) {
                ((o)this).b = new cd((o)this, bh.a.a(57), '\u0000');
                bv bv2 = this;
                ek ek2 = ed.a;
                ek2.a(bv2.f, bv2.a);
                ek2.i();
                byte by4 = ea.a[bv2.f];
                if (by4 >= 0) {
                    rpg.e.a(rpg.e.a, (int)by4);
                }
                ea.g = true;
                ((o)this).a.c();
                return;
            }
            if (by3 == 1) {
                ((o)this).b = new cz((o)this, this.a);
            }
        }
    }

    protected final void a(dd dd2) {
        if (this.h) {
            int n2 = ((o)this).a + this.e * 12;
            this.b = this.a(n2);
            if (this.b != null) {
                bx bx2 = this.b;
                bv bv2 = this;
                ek ek2 = ed.a;
                bv2.a = bx2;
                ek2.a(bv2.f, bv2.a);
                ek2.i();
                ea.e = new int[7];
                ea.e = ea.a();
            }
            this.h = false;
        }
        this.a(dd2, this.f, this.b, this.b != null, this.f == 5);
    }

    protected final void b(dd dd2) {
        if (this.e) {
            this.e(dd2, o.b[((o)this).e], ((o)this).a + 19 + 56, ((o)this).b + 17 + 21);
            return;
        }
        if (((ea)this).f) {
            this.f(dd2, o.b[((o)this).e], ((o)this).a + 63 + 73 - 11, ((o)this).b + 17 + 21);
            return;
        }
        int n2 = ((o)this).a / ((o)this).c;
        int n3 = ((o)this).a % ((o)this).c;
        n3 = ((o)this).a + 19 + 56 + n3 * 15;
        n2 = ((o)this).b + 17 + n2 * 15;
        this.a(dd2, n3, n2, 13, 13);
    }

    private bx a(int n2) {
        byte[] byArray = ea.a[this.f];
        bx bx2 = null;
        if (byArray != null && n2 < byArray.length) {
            bx2 = (bx)ed.a().a(byArray[n2]);
        }
        return bx2;
    }
}

