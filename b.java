/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

abstract class b
extends o {
    b(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, by3, by4);
    }

    b(o o2, byte by2) {
        this(o2, by2, 1, 1);
    }

    protected final void a(dd dd2, int n2, int n3, int n4, int n5, int n6) {
        int n7 = o.a(n4);
        int n8 = n2;
        if (n6 == 8) {
            n8 = n2 - (n7 + 7 + o.a(n5));
        } else if (n6 == 1) {
            n8 = n2 - (n7 + 7 + o.a(n5) >> 1);
        }
        o.b(dd2, n4, n8, n3, 4, 0);
        dd2.b(n8 + n7, n3, 7, 7);
        dd2.a(rpg.e.x, n8 + n7 - 7, n3, 20);
        o.b(dd2, n5, n8 + n7 + 7, n3, 4, 0);
    }

    protected static void a(dd dd2, int n2, int n3) {
        dd2.a(0xFFFFFF);
        for (int i2 = 0; i2 < 3; ++i2) {
            dd2.e(n2 + (i2 << 2), n3, n2 + (i2 << 2) + 2, n3);
        }
    }

    protected final void a(byte[] byArray) {
        this.b = new cd((o)this, byArray, '\u0000');
    }
}

