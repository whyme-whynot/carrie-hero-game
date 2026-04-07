/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

final class w
extends dz {
    private byte f = 0;
    private boolean g = true;
    private byte[] c = new byte[9];
    private int e = 0;

    public w(o o2) {
        super(o2, (byte)2, (byte)2, (byte)1);
        ((o)this).a = 0;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            if (this.g) {
                ((o)this).a.c();
            } else {
                this.d = (byte)2;
                ((o)this).b = (byte)2;
                ((o)this).a = this.f;
                this.g = true;
            }
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.g) {
                this.f = ((o)this).a;
                ((o)this).a = this.c[this.e];
                this.d = (byte)10;
                ((o)this).b = (byte)10;
                this.g = false;
            } else {
                w w2 = this;
                n3 = 0;
                for (int i2 = w2.c.length - 1; i2 >= 0; --i2) {
                    n3 = n3 * 10 + w2.c[i2];
                }
                int n4 = n3;
                if (n4 != 0) {
                    if (this.f == 0) {
                        n3 = n4 <= ed.e ? 1 : 0;
                    } else {
                        n3 = n4 <= dz.f ? 1 : 0;
                        n4 = 0 - n4;
                    }
                    if (n3 == 0) {
                        this.a(rpg.e.h.a(25));
                    } else {
                        ed.e -= n4;
                        ed.l();
                        dz.f += n4;
                        dz.i();
                    }
                }
            }
            return true;
        }
        if (!this.g) {
            if (n3 == 52 || n2 == 2) {
                ++this.e;
                if (this.e > 8) {
                    this.e = 0;
                }
                ((o)this).a = this.c[this.e];
                return true;
            }
            if (n3 == 54 || n2 == 5) {
                --this.e;
                if (this.e < 0) {
                    this.e = 8;
                }
                ((o)this).a = this.c[this.e];
                return true;
            }
        }
        return this.e(n2, n3);
    }

    protected final boolean e(int n2, int n3) {
        if (this.g) {
            return super.e(n2, n3);
        }
        if (n3 == 50 || n2 == 1) {
            this.a((byte)4);
            this.c[this.e] = ((o)this).a;
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            this.a((byte)3);
            this.c[this.e] = ((o)this).a;
            return true;
        }
        return false;
    }

    protected final void a(dd dd2) {
        int n2;
        this.a(dd2, rpg.e.h.a(0), true, false);
        int n3 = 0;
        for (n2 = 0; n2 < 2; n2 = (int)((byte)(n2 + 1))) {
            boolean bl2 = this.g ? ((o)this).a == n2 : this.f == n2;
            n3 = ((o)this).b + 25 + n2 * 24;
            o.a(dd2, ((o)this).a + 3, n3, 154, 18, bl2 ? 0x660000 : 3550755, bl2 ? 0xBD0000 : 7027456);
            dd2.a(bl2 ? 0xFFFFFF : 12630160);
            ah.a(dd2, rpg.a.c, n3, rpg.e.h.a(n2 + 20), 0, 1);
        }
        o.a(dd2, this.c, ((o)this).a + 14, n3 + 25, 7);
        if (!this.g) {
            o.a(dd2, ((o)this).a + 8, n3 + 21 + 7, 123, 3550755, false);
            n2 = ((o)this).a + 16 + (8 - this.e) * 7;
            o.c(dd2, n2, n3 + 15 + 6, 12);
        }
        dd2.a(0xFF0000);
        o.c(dd2, ((o)this).a + 78 + 18, n3 + 15 + 7, 27, 14);
        dd2.a(0xFFFFFF);
        if (this.g) {
            if (((o)this).a == 0) {
                ah.a(dd2, ((o)this).a + 80 + 18, n3 + 15 + 7, rpg.e.h.a(48), 0);
            } else {
                ah.a(dd2, ((o)this).a + 80 + 18, n3 + 15 + 7, rpg.e.h.a(49), 0);
            }
        } else if (this.f == 0) {
            ah.a(dd2, ((o)this).a + 80 + 18, n3 + 15 + 7, rpg.e.h.a(48), 0);
        } else {
            ah.a(dd2, ((o)this).a + 80 + 18, n3 + 15 + 7, rpg.e.h.a(49), 0);
        }
        dd2.a(15723216);
        dd2.e(((o)this).a, n3 + 30 + 10, ((o)this).a + 160 - 1, n3 + 30 + 10);
        dd2.a(3550755);
        o.c(dd2, ((o)this).a + 3, n3 + 33 + 10, 154, 73);
        n2 = this.g ? (((o)this).a == 0 ? 1 : 0) : (this.f == 0 ? 1 : 0);
        dd2.a(n2 != 0 ? 9032496 : 12630160);
        ah.a(dd2, rpg.a.c, n3 + 34 + 10 + 5, rpg.e.h.a(23), 0, 1);
        o.d(dd2, dz.f, ((o)this).a + 28 + 20, n3 + 47 + 10 + 10, 7);
        dd2.a(n2 != 0 ? 12630160 : 9032496);
        ah.a(dd2, rpg.a.c, n3 + 63 + 10 + 15, rpg.e.h.a(24), 0, 1);
        o.d(dd2, ed.e, ((o)this).a + 28 + 20, n3 + 76 + 10 + 20, 7);
        dd2.a(0);
        o.c(dd2, rpg.a.c - 6, n3 + 55 + 23, 9, 6);
        dd2.a(9032496);
        if (n2 != 0) {
            dd2.e(rpg.a.c - 2, n3 + 57 + 23, rpg.a.c - 2, n3 + 57 + 23);
            dd2.e(rpg.a.c - 3, n3 + 58 + 23, rpg.a.c - 1, n3 + 58 + 23);
            dd2.e(rpg.a.c - 4, n3 + 59 + 23, rpg.a.c, n3 + 59 + 23);
            return;
        }
        dd2.e(rpg.a.c - 4, n3 + 57 + 23, rpg.a.c, n3 + 57 + 23);
        dd2.e(rpg.a.c - 3, n3 + 58 + 23, rpg.a.c - 1, n3 + 58 + 23);
        dd2.e(rpg.a.c - 2, n3 + 59 + 23, rpg.a.c - 2, n3 + 59 + 23);
    }
}

