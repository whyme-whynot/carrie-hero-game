/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class eu
extends er {
    private byte a;
    private int a = -1;

    eu(byte by2, short s2, short s3) {
        super(s2, s3, (byte)0, (byte)0);
        this.a = by2;
        this.a = ed.a.a(s2 - 8 >> 4, s3 - 16 >> 4);
        if (this.a != -1 && this.a < 0) {
            this.a += 256;
        }
    }

    public final void b(int n2, int n3) {
        if (g.b || !this.m) {
            return;
        }
        if ((n3 = n3 + this.i + this.r) + 16 < 0) {
            return;
        }
        n2 = n2 + this.h + this.q;
        eu eu2 = this;
        boolean bl2 = eu2.a >= 19 && eu2.a <= 21 || eu2.a == 9 ? ed.a((byte)19).a((byte)19, (byte)eu2.a) > 0 : eu2.a > 0 && ed.a(eu2.a);
        if (bl2) {
            g.a(n2, n3);
            return;
        }
        ed.a.a(this.a, n2, n3);
    }
}

