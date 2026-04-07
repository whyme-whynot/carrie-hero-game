/*
 * Decompiled with CFR 0.152.
 */
import rpg.RPGHeroEx;
import rpg.a;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class cu
extends b {
    private cw[] a;
    private cx a;
    private byte[] a;
    private byte f = (byte)100;
    private byte g = (byte)2;

    cu(o o2) {
        super(o2, (byte)3);
        this.b = (byte)3;
        this.a = new cw[3];
        for (int i2 = 0; i2 < 3; ++i2) {
            this.a[i2] = cw.a("/mg" + (i2 + 1) + ".png");
        }
        ((o)this).a = 0;
        this.f = (byte)100;
        this.g = (byte)2;
        this.a = new cx("/t/mg");
        this.a = this.a.a(0);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.a = (byte)8;
            ((o)this).a.c();
            this.a = null;
            return true;
        }
        if (o.f(n2, n3)) {
            this.b = new cf((o)this, this.a.a(3), 3, true, true);
            return true;
        }
        if (n2 == 2 || n3 == 52) {
            this.b((byte)3);
            this.a = this.a.a(((o)this).a);
            return true;
        }
        if (n2 == 5 || n3 == 54) {
            this.b((byte)4);
            this.a = this.a.a(((o)this).a);
            return true;
        }
        return true;
    }

    protected final void a(dd dd2) {
        rpg.a.a(dd2, true);
        int n2 = rpg.a.d;
        dd2.a(this.a[((o)this).a], rpg.a.c, n2 -= 50, 3);
        o.a(dd2, rpg.a.c - (this.f >> 1), n2, this.f, 0xFFFFFF, false);
        ah.a(dd2, rpg.a.c - 60, n2 += 80, 120, 1, this.a, 0, 0, this.a.length);
        this.f = (byte)(this.f + this.g);
        if (this.f >= 120 || this.f <= 100) {
            this.g = -this.g;
        }
        if (ce.a() != null) {
            ce.a();
            ce.e();
        }
        o.a(dd2, 3);
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 3 && by3 == 0) {
            RPGHeroEx.a.a("Tj" + (((o)this).a + 1) + "URL");
        }
    }
}

