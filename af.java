/*
 * Decompiled with CFR 0.152.
 */
final class af
extends bc {
    private t a;
    private byte c = 0;

    af(t t2, byte by2) {
        super((byte)-20);
        this.a = t2;
        this.c = by2;
        ((bc)this).a = this.a.a(by2);
        ((bc)this).c = 1;
    }

    final void a(int n2, int n3) {
        this.a.a(this.c, (byte)1, this.b % ((bc)this).a, n2, n3);
    }

    final void a() {
        ++this.b;
        if (this.b >= ((bc)this).a) {
            ((bc)this).a = true;
        }
    }
}

