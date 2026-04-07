/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class dh
extends cq {
    public static byte a;
    public static short b;
    private boolean b;

    public dh(short s2, short s3, boolean bl2) {
        super(s2, s3, b, a, ((cq)be.a).a, true);
        this.c((byte)1);
        this.a((byte)8);
        this.b = bl2;
    }

    protected final void a() {
        this.h = ((ar)this).b == 8 ? (byte)8 : (((ar)this).b == 6 ? (byte)10 : (byte)9);
        this.g = ((cq)this).a.a(this.h);
    }

    public final void l() {
        switch (((ar)this).b) {
            case 8: {
                if (!this.j()) break;
                this.a((byte)1);
                return;
            }
            case 6: {
                if (!this.j()) break;
                this.a((byte)7);
                return;
            }
            default: {
                if (!this.b || ((l)this).a != 0) break;
                ar[] arArray = cq.a();
                for (int i2 = 0; i2 < 2; ++i2) {
                    if (arArray[i2] == null || this.a((er)arArray[i2]) > this.i) continue;
                    this.b(arArray[i2], (int)this.a(), (byte)0);
                    ((l)this).a = this.j;
                }
            }
        }
    }

    protected final void a(int n2, int n3) {
        ((cq)this).a.a(this.h, ((ar)this).c, ((ar)this).d, n2, n3);
    }

    public final void c(int n2) {
    }

    public final void g() {
        this.m();
    }

    final void b(byte by2, int n2) {
    }

    final void a(byte by2, byte by3, int n2) {
    }

    final boolean a(byte by2, int n2) {
        return true;
    }

    final boolean a(byte by2) {
        return true;
    }

    protected final int a(int n2) {
        super.a(n2);
        return n2;
    }
}

