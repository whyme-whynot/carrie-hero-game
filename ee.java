/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

final class ee
extends ey {
    private int j = 0;
    private byte[][] a = null;

    public ee(o o2, byte[][] byArray, int n2) {
        super(o2, byArray.length, byArray.length, 1, (byte)6);
        this.a = byArray;
        this.i = byArray.length;
        for (int i2 = 0; i2 < this.i; ++i2) {
            int n3 = ah.a(byArray[i2]);
            if (n3 <= this.j) continue;
            this.j = n3;
        }
        this.j += 5;
        this.h = this.i * 14 + 4;
        this.f = rpg.a.d - (this.h >> 1);
        this.e = rpg.a.c;
        if (n2 == 4) {
            this.e -= this.j + 3;
            return;
        }
        if (n2 == 8) {
            this.e += 3;
            return;
        }
        this.e -= this.j >> 1;
    }

    public ee(o o2, byte[][] byArray) {
        this(o2, byArray, 1);
    }

    final boolean a(int n2, int n3) {
        if (this.c(n2, n3)) {
            ((o)this).a = true;
            return true;
        }
        if (o.f(n2, n3)) {
            ((o)this).a.a(this.f, ((o)this).a);
        } else if (o.g(n2, n3)) {
            ((o)this).a.c();
        }
        return true;
    }

    protected final void a(dd dd2) {
        ey.f(dd2, this.e, this.f, this.j, this.h);
        dd2.a(3550755);
        dd2.a(this.e + 2, this.f + 2 + ((o)this).a * 14, this.j - 4, 14);
        int n2 = this.e + (this.j >> 1);
        for (int i2 = 0; i2 < this.i; ++i2) {
            dd2.a(i2 == ((o)this).a ? 0xFFFFFF : 0);
            ah.a(dd2, n2 + 1, this.f + 2 + i2 * 14, this.a[i2], 0, 1);
        }
    }
}

