/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

final class en
extends bc {
    private int d;
    private boolean c = false;
    private int e;
    private int f;
    private byte[] a;
    private int g;

    en(boolean bl2, int n2, byte[] byArray, int n3, int n4) {
        super((byte)-10);
        this.c = bl2;
        this.d = n2;
        this.a = byArray;
        this.b = false;
        if (bl2) {
            this.e = n3 + 8;
            this.f = 0;
            this.g = ce.h;
        } else {
            this.e = 0;
            this.f = n4 - 8 + 2;
            this.g = ce.g;
        }
        ((bc)this).a = byArray.length;
    }

    final void a(int n2, int n3) {
        n2 += this.e;
        n3 += this.f;
        dd dd2 = rpg.a.a;
        dd2.a(this.d);
        byte by2 = this.a[this.b];
        if (this.c) {
            dd2.a(n2 - (by2 >> 1), 0, (int)by2, this.g);
            return;
        }
        dd2.a(0, n3 - (by2 >> 1), this.g, (int)by2);
    }
}

