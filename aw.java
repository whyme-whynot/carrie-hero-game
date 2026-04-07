/*
 * Decompiled with CFR 0.152.
 */
final class aw
extends dp {
    public static aw a = null;

    public aw(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2);
        this.p = (byte)3;
        this.b = new byte[]{0};
        this.c[0] = 10;
        if (((cq)this).c == 111 || ((cq)this).c == 113) {
            a = this;
            this.j = true;
        }
        this.c[0] = 10;
    }

    protected final boolean a(int n2) {
        boolean bl2 = false;
        switch (((ak)this).a) {
            case 0: {
                bl2 = n2 == 4 || n2 == 7;
                break;
            }
            case 1: {
                bl2 = n2 == 4;
            }
        }
        return bl2;
    }

    protected final boolean a_() {
        return false;
    }

    protected final void b() {
        switch (((ak)this).a) {
            case 0: {
                if (((ar)this).d == 4) {
                    this.l();
                    return;
                }
                this.m();
                return;
            }
            case 1: {
                this.a(((ak)this).a.s, ((ak)this).a.t, false);
            }
        }
    }

    protected final void a() {
        if (((ar)this).b == 6) {
            this.z();
            return;
        }
        switch (((ar)this).b) {
            case 3: {
                switch (((ak)this).a) {
                    case 0: {
                        this.h = (byte)2;
                        break;
                    }
                    case 1: {
                        this.h = (byte)4;
                    }
                }
                break;
            }
            case 4: {
                this.h = (byte)3;
                break;
            }
            case 100: {
                this.h = (byte)5;
                break;
            }
            case 2: {
                this.h = 1;
                break;
            }
            default: {
                this.h = 0;
            }
        }
        this.g = ((cq)this).a.a(this.h);
    }

    protected final void y() {
        if (this.j()) {
            if (dq.a == null || dq.a.b()) {
                if (dq.a != null) {
                    dq.a.g();
                    dq.a = null;
                }
                a = null;
                this.g();
                return;
            }
            this.a((byte)100);
        }
    }
}

