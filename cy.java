/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class cy
extends cq {
    public cy(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[by2].a, false);
        ((ar)this).b = 1;
        ((ar)this).d = -1;
        this.g = this.a.a((byte)0);
    }

    public final void a(byte by2) {
        if (by2 == 6 || by2 == 7) {
            super.a(by2);
        }
    }

    public final void c() {
        if (((ar)this).b == 6) {
            ++((ar)this).d;
        }
        this.t();
        if (((ar)this).b == 6) {
            this.y();
        }
    }

    protected final void n() {
    }

    protected final void a(ar ar2, int n2) {
        super.a(ar2, n2);
        ((ar)this).d = this.g - this.g * this.c() / this.d() - 1;
    }

    protected final void a(int n2, int n3) {
        switch (((ar)this).b) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                this.a.a((byte)0, (byte)1, ((ar)this).d, n2, n3);
                return;
            }
            case 6: {
                super.a(n2, n3);
            }
        }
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
}

