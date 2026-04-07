/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class bl
extends cd {
    private byte[] a = new byte[9];
    private int j = 0;

    public bl(dx dx2, byte[] byArray) {
        super((o)dx2, byArray, '\u0000');
        this.c = 1;
        this.d = (byte)10;
        this.b = (byte)10;
        this.a(this.i + 3);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            bl bl2 = this;
            n3 = 0;
            for (int i2 = bl2.a.length - 1; i2 >= 0; --i2) {
                n3 = n3 * 10 + bl2.a[i2];
            }
            int n4 = n3;
            if (n4 > dz.f) {
                this.b = new cd((o)this, rpg.e.h.a(25), '\u0000');
            } else {
                ((dx)((o)this).a).e = n4;
                ((o)this).a.c();
            }
            return true;
        }
        if (n3 == 52 || n2 == 2) {
            ++this.j;
            if (this.j > 8) {
                this.j = 0;
            }
            ((o)this).a = this.a[this.j];
            return true;
        }
        if (n3 == 54 || n2 == 5) {
            --this.j;
            if (this.j < 0) {
                this.j = 8;
            }
            ((o)this).a = this.a[this.j];
            return true;
        }
        return this.e(n2, n3);
    }

    protected final boolean e(int n2, int n3) {
        if (n3 == 50 || n2 == 1) {
            this.a((byte)4);
            this.a[this.j] = ((o)this).a;
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            this.a((byte)3);
            this.a[this.j] = ((o)this).a;
            return true;
        }
        return false;
    }

    protected final void a(dd dd2) {
        super.a(dd2);
        int n2 = this.f + 25;
        int n3 = ((ey)this).e + 20;
        o.a(dd2, this.a, n3, n2 + 16, 8);
        o.a(dd2, n3 - 8, n2 + 19, 86, 3550755, false);
        o.c(dd2, n3 + 2 + (8 - this.j << 3), n2 + 12, 12);
        ah.a(dd2, ((ey)this).e + 10, n2 + 33, rpg.e.b.a(31), 0);
        this.b(dd2, ((ey)this).e + 105, n2 + 34, dz.f);
    }
}

