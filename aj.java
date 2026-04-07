/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

final class aj
extends ey {
    private byte[] a = null;
    private int j = 1;
    private boolean e = false;
    private cw b = null;
    private cw c = null;

    private aj(o o2, byte[] byArray, byte[][] byArray2, boolean n2) {
        super(o2, byArray2.length, byArray2.length, 1, (byte)6);
        this.a = byArray;
        this.i = byArray2.length;
        for (n2 = 0; n2 < this.i; ++n2) {
            int n3 = ah.a(byArray2[n2]);
            if (n3 <= this.g) continue;
            this.g = n3;
        }
        this.g = !this.e && this.g < 155 ? 160 : (this.g += 5);
        this.j = 1;
        int n4 = ah.a(byArray);
        if (n4 > this.g) {
            this.g = n4;
        }
        this.g += 11;
        if (this.g > 160) {
            this.g = 160;
            this.j = ah.a(byArray, this.g - 10);
        }
        this.h = this.i + this.j << 4;
        if (!this.e) {
            this.h -= 16;
        }
        this.f = rpg.a.d - (this.h >> 1);
        ((ey)this).e = rpg.a.c - (this.g >> 1);
        try {
            this.b = cw.a("/sks/yes.png");
            this.c = cw.a("/sks/no.png");
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private aj(o o2, byte[] byArray, byte by2) {
        this(o2, byArray, rpg.e.b.a(2, 3), false);
        this.f = by2;
        if (this.f == 4) {
            ((o)this).a = 1;
        }
    }

    aj(o o2, byte[] byArray, byte by2, boolean bl2) {
        this(o2, byArray, by2);
    }

    final boolean a(int n2, int n3) {
        if (this.f == 1) {
            return false;
        }
        if (n2 == -6) {
            ((o)this).a.a(this.f, (byte)0);
        } else if (n2 == -7) {
            ((o)this).a.c();
        }
        return true;
    }

    protected final void a(dd dd2) {
        int n2 = dd2.a();
        int n3 = dd2.b();
        int n4 = dd2.c();
        int n5 = dd2.d();
        dd2.b(0, 0, rpg.a.a, rpg.a.b);
        dd2.a(0);
        dd2.a(0, 0, rpg.a.a, rpg.a.b);
        if (rpg.e.k != null) {
            int n6 = rpg.e.k.a();
            for (int i2 = 0; i2 < rpg.a.a; i2 += n6) {
                dd2.a(rpg.e.k, i2, 0, 20);
                dd2.a(rpg.e.k, i2, rpg.a.b, 36);
            }
            if (this.b != null) {
                dd2.a(this.b, 0, rpg.a.b, 36);
            }
            if (this.c != null) {
                dd2.a(this.c, rpg.a.a, rpg.a.b, 40);
            }
        }
        dd2.a(0xFFFFFF);
        if (this.j == 1) {
            ah.a(dd2, rpg.a.c + 1, this.f + 5 + 1, this.a, 0, 1);
        } else {
            ah.a(dd2, 20, this.f + 5 + 1 + 30, rpg.a.a - 40, 0, this.a);
        }
        dd2.b(n2, n3, n4, n5);
    }
}

