/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class s
extends b {
    private boolean e;
    private byte f;
    private byte[] a;
    private byte[] b;
    private short[] a;
    private int e;
    private boolean f;

    s(o o2, boolean bl2) {
        super(o2, (byte)7);
        this.e = bl2;
        ((o)this).a = 0;
        this.f = 0;
        this.e = this.e || rpg.a.a < 176 ? 140 : (rpg.a.a < 240 ? 120 : 140);
        this.c(this.f);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.f(n2, n3) || o.g(n2, n3)) {
            if (n2 == -7) {
                ((o)this).a.a = (byte)(this.e ? 2 : 5);
                ((o)this).a.c();
                o.c = false;
            }
            return true;
        }
        if (n2 == 2 || n3 == 52) {
            this.f = (byte)((this.f + 7 - 1) % 7);
            this.f = true;
            return true;
        }
        if (n2 == 5 || n3 == 54) {
            this.f = (byte)((this.f + 1) % 7);
            this.f = true;
            return true;
        }
        return this.c(n2, n3);
    }

    private void c(byte by2) {
        this.f = false;
        this.a = rpg.e.e.a(by2);
        this.b = rpg.e.e.a(by2 + 7);
        short[] sArray = new short[20];
        int n2 = 0;
        for (int i2 = 0; i2 < this.b.length; i2 += ah.a(this.b, i2, this.e, 5)) {
            sArray[n2++] = (short)i2;
        }
        this.a = new short[n2];
        System.arraycopy(sArray, 0, this.a, 0, this.a.length);
        ((o)this).b = (byte)this.a.length;
        ((o)this).a = 0;
    }

    protected final void a(dd dd2) {
        short s2;
        int n2;
        if (this.f) {
            this.c(this.f);
        }
        int n3 = rpg.a.d;
        if (this.e) {
            this.a(dd2, false, false, true, false);
            if (this.f == 9) {
                dd2.a(4217367);
            } else {
                dd2.a(0);
            }
            n2 = ((o)this).b + 14;
            o.c(dd2, ((o)this).a + 2, n2, 156, 14);
            dd2.e(((o)this).a, n2 += 15, ((o)this).a + 160 - 1, n2);
            o.c(dd2, ((o)this).a + 2, n2 += 2, 156, 134);
            n3 -= 43;
        } else {
            rpg.a.a(dd2, true);
            n3 -= 36;
            if (this.f == 9) {
                dd2.a(4217367);
                o.c(dd2, rpg.a.a - this.e - 8 >> 1, n3 + 27 - 2, this.e + 8, 94);
            }
        }
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.f.b, rpg.e.b.a(8), 0, 1);
        ah.a(dd2, rpg.a.c, rpg.f.b + 15, this.a, 0, 1);
        o.a(dd2, rpg.a.c - 75, rpg.f.b + 20, 150, 0xFFFFFF, false);
        dd2.a(0xCCCCCC);
        n2 = this.a[((o)this).a];
        short s3 = s2 = ((o)this).a == ((o)this).b - 1 ? (short)this.b.length : this.a[((o)this).a + 1];
        if (this.b[0] == 33) {
            if (n2 == 0) {
                n2 = 1;
            }
            ah.a = false;
        }
        int n4 = rpg.a.a - this.e >> 1;
        ah.a(dd2, n4, n3 + 27, this.e, 1, this.b, n2, 0, s2 - n2);
        ah.a = true;
        this.a(dd2, ((o)this).a + 160 - 10, n3 + 17, ((o)this).a + 1, ((o)this).b, 8);
        this.e(dd2, n4 + this.e + 2, n3 + 25, ((o)this).a, ((o)this).b);
        o.a(dd2, 2);
    }
}

