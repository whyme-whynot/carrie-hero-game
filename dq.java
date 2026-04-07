/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class dq
extends dp {
    public static dq a = null;
    private byte[] ab = rpg.e.a(ak.a, 19);

    public dq(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2);
        this.o = (byte)3;
        this.b = new byte[]{0};
        if (((cq)this).c == 112 || ((cq)this).c == 114) {
            a = this;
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
                        this.h = (byte)4;
                        break;
                    }
                    case 2: {
                        this.h = (byte)3;
                        break;
                    }
                    case 3: {
                        this.h = (byte)4;
                    }
                }
                break;
            }
            case 4: {
                this.h = (byte)2;
                break;
            }
            case 100: {
                this.h = (byte)9;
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

    protected final boolean a(int n2) {
        boolean bl2 = false;
        switch (((ak)this).a) {
            case 0: {
                bl2 = n2 == 4;
                break;
            }
            case 2: {
                bl2 = n2 == 4;
                break;
            }
            case 3: {
                bl2 = n2 % 3 == 1;
            }
        }
        return bl2;
    }

    protected final void b() {
        switch (((ak)this).a) {
            case 0: {
                new v(3, ((er)this).h, ((er)this).i, ((cq)this).a, 7, false, this, this.a(), ((ar)this).d, this.i);
                return;
            }
            case 2: {
                int by2 = Math.abs(this.ab[0] - this.s);
                int n2 = Math.abs(this.ab[1] - this.s);
                int n3 = Math.abs(this.ab[2] - this.t);
                int n4 = Math.abs(this.ab[3] - this.t);
                byte by3 = by2 > n2 ? this.ab[0] : this.ab[1];
                byte by4 = n3 > n4 ? this.ab[2] : this.ab[3];
                this.a(by3, by4, true);
                return;
            }
            case 3: {
                new v(13, ((er)((ak)this).a).h, ((er)((ak)this).a).i, ((cq)this).a, 5, true, this, this.a(), ((ar)this).d, 3);
            }
        }
    }

    protected final boolean a_() {
        if (((ak)this).a == 2) {
            ((ak)this).a = (byte)3;
            this.a((byte)3);
            return true;
        }
        return false;
    }

    protected final void y() {
        if (this.j()) {
            if (aw.a == null || aw.a.b()) {
                if (aw.a != null) {
                    aw.a.g();
                    aw.a = null;
                }
                a = null;
                this.g();
                return;
            }
            this.a((byte)100);
        }
    }
}

