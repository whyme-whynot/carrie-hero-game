/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class cf
extends ey {
    private int j = 0;
    private byte[] a;
    private byte[][] a = null;
    private int k;
    private int l = 1;
    private boolean e = true;
    private boolean g = false;
    private boolean h = true;

    cf(o o2, byte[] byArray, byte[][] byArray2, boolean n2) {
        super(o2, byArray2.length, byArray2.length, 1, (byte)6);
        this.h = n2;
        this.a = byArray;
        this.a = byArray2;
        this.i = byArray2.length;
        for (n2 = 0; n2 < this.i; ++n2) {
            int n3 = ah.a(byArray2[n2]);
            if (n3 <= ((ey)this).g) continue;
            ((ey)this).g = n3;
        }
        ((ey)this).g = !this.h && ((ey)this).g < 155 ? 160 : (((ey)this).g += 5);
        this.l = 1;
        int n4 = ((ey)this).g;
        int n5 = ah.a(byArray);
        if (n5 > ((ey)this).g) {
            ((ey)this).g = n5;
        }
        ((ey)this).g += 11;
        if (((ey)this).g > 160) {
            ((ey)this).g = 160;
            this.l = ah.a(byArray, ((ey)this).g - 10);
        }
        ((ey)this).h = (this.i + this.l << 4) + 10 + 3;
        if (!this.h) {
            ((ey)this).h -= 16;
        }
        this.f = rpg.a.d - (((ey)this).h >> 1);
        ((ey)this).e = rpg.a.c - (((ey)this).g >> 1);
        this.k = 4;
        this.j = rpg.a.c - (n4 >> 1);
        this.g = false;
    }

    cf(o o2, byte[] byArray, byte[][] byArray2) {
        this(o2, byArray, byArray2, true);
    }

    cf(o o2, byte[] byArray, byte by2, boolean bl2) {
        this(o2, byArray, rpg.e.b.a(2, 3), false);
        this.f = by2;
        this.k = 1;
        this.j = rpg.a.c + 1;
        this.e = bl2;
        if (this.f == 4) {
            ((o)this).a = 1;
        }
        if (by2 == 3) {
            this.g = true;
        }
    }

    cf(o o2, byte[] byArray, byte by2, boolean bl2, boolean bl3) {
        this(o2, byArray, by2, bl2);
        this.g = true;
    }

    final boolean a(int n2, int n3) {
        if (this.h) {
            if (this.c(n2, n3)) {
                ((o)this).a = true;
                return true;
            }
        } else if (this.d(n2, n3)) {
            ((o)this).a = true;
            return true;
        }
        if (o.f(n2, n3)) {
            ((o)this).a.a(this.f, ((o)this).a);
        } else if (this.g && o.g(n2, n3)) {
            ((o)this).a.a(this.f, (byte)1);
        }
        return true;
    }

    protected final void a(dd dd2) {
        int n2;
        int n3;
        if (this.e) {
            ey.f(dd2, ((ey)this).e, this.f, ((ey)this).g, ((ey)this).h);
            dd2.a(15723216);
            dd2.d(((ey)this).e, this.f, ((ey)this).g - 1, ((ey)this).h - 1);
            dd2.a(3550755);
        } else {
            int n4 = ((ey)this).h;
            int n5 = ((ey)this).g;
            n3 = this.f;
            n2 = ((ey)this).e;
            dd dd3 = dd2;
            dd3.b(n2 - 1, n3 - 1, n5 + 2, n4 + 2);
            dd3.a(3550755);
            dd3.a(n2 - 1, n3 - 1, n5 + 2, n4 + 2);
            dd3.a(7027456);
            dd3.d(n2, n3, n5 - 1, n4 - 1);
            dd2.a(0x660000);
        }
        if (this.h) {
            dd2.a(((ey)this).e + 2, this.f + 5 + (((o)this).a + this.l << 4) + 3, ((ey)this).g - 4, 16);
        }
        if (!this.e) {
            dd2.a(0xFFFFFF);
        }
        if (this.l == 1) {
            ah.a(dd2, rpg.a.c + 1, this.f + 5 + 1, this.a, 0, 1);
        } else {
            ah.a(dd2, ((ey)this).e + 5, this.f + 5 + 1, ((ey)this).g - 10, 0, this.a);
        }
        if (this.h) {
            for (int i2 = 0; i2 < this.i; ++i2) {
                dd2.a(i2 == ((o)this).a ? 0xFFFFFF : (this.e ? 0 : 12630160));
                ah.a(dd2, this.j, this.f + 5 + 1 + (i2 + this.l << 4) + 3, this.a[i2], 0, this.k);
            }
            return;
        }
        n2 = this.f + 5 + 1 + (this.l << 4) + 3;
        for (n3 = 0; n3 < this.i; ++n3) {
            int n6 = rpg.a.c - 30 + n3 * 60;
            if (n3 == ((o)this).a) {
                dd2.a(0x660000);
                dd2.a(n6 - 26, n2 - 1, 52, 15);
            }
            dd2.a(n3 == ((o)this).a ? 0xFFFFFF : (this.e ? 0 : 12630160));
            ah.a(dd2, n6, n2, this.a[n3], 0, 1);
        }
    }
}

