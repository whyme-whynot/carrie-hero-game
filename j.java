/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class j
extends b {
    private byte[] a;
    private byte[] b;
    private short[] a;
    private int e = 160;

    j(o o2) {
        super(o2, (byte)1);
        o2 = this;
        this.a = rpg.e.f.a(0);
        ((j)o2).b = rpg.e.f.a(1);
        short[] sArray = new short[20];
        int n2 = 0;
        for (int i2 = 0; i2 < ((j)o2).b.length; i2 += ah.a(((j)o2).b, i2, ((j)o2).e, 8)) {
            sArray[n2++] = (short)i2;
        }
        ((j)o2).a = new short[n2];
        System.arraycopy(sArray, 0, ((j)o2).a, 0, ((j)o2).a.length);
        o2.b = (byte)((j)o2).a.length;
        o2.a = 0;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.f(n2, n3) || o.g(n2, n3)) {
            if (n2 == -7) {
                ((o)this).a.a = (byte)6;
                ((o)this).a.c();
            }
            return true;
        }
        return this.c(n2, n3);
    }

    protected final void a(dd dd2) {
        int n2 = rpg.a.d;
        rpg.a.a(dd2, true);
        n2 -= 36;
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, f.b, this.a, 0, 1);
        dd2.a(0xCCCCCC);
        short s2 = this.a[((o)this).a];
        short s3 = ((o)this).a == ((o)this).b - 1 ? (short)this.b.length : this.a[((o)this).a + 1];
        int n3 = rpg.a.a - this.e >> 1;
        ah.a(dd2, n3 + 5, n2, this.e, 1, this.b, (int)s2, 0, s3 - s2);
        if (((o)this).b > 1) {
            this.a(dd2, ((o)this).a + 160 - 10, n2 - 10, ((o)this).a + 1, ((o)this).b, 8);
        }
        this.e(dd2, n3 + this.e + 2, n2 - 2, ((o)this).a, ((o)this).b);
        o.a(dd2, 2);
    }
}

