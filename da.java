/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class da
extends cq {
    public static byte a = 0;
    public static short b;
    private int b = 0;

    public da(short s2, short s3, t t2) {
        super(s2, s3, b, a, t2, true);
        this.a((byte)8);
        this.b = 50;
    }

    protected final void c() {
        --this.b;
        if (this.b == 0) {
            this.i = 0;
            this.a((byte)6);
        }
        super.c();
    }

    protected final void a() {
        switch (((ar)this).b) {
            case 8: {
                this.h = (byte)10;
                break;
            }
            case 3: {
                this.h = (byte)11;
                break;
            }
            case 6: {
                this.h = (byte)13;
                break;
            }
            default: {
                this.h = (byte)12;
            }
        }
        this.g = ((cq)this).a.a(this.h);
    }

    protected final void a(int n2, int n3) {
        ((cq)this).a.a(this.h, this.h == 12 ? ((ar)this).c : (byte)1, ((ar)this).d, n2, n3);
    }

    protected final void d() {
        if (((ar)this).d == 1) {
            this.a(ev.f, this.a(), true);
        }
        if (this.j()) {
            this.a((byte)1);
        }
    }

    public final void g() {
        this.a((byte)7);
        ed.a.d(this);
    }
}

