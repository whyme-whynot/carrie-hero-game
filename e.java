/*
 * Decompiled with CFR 0.152.
 */
final class e
extends dp {
    public e(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2);
        this.b = rpg.e.a(ak.a, 21);
    }

    protected final void a() {
        if (((ar)this).b == 6) {
            this.z();
            return;
        }
        switch (((ar)this).b) {
            case 3: {
                switch (this.a) {
                    case 1: {
                        this.h = (byte)7;
                        break;
                    }
                    case 4: {
                        this.h = (byte)3;
                        break;
                    }
                    case 5: {
                        this.h = (byte)4;
                        break;
                    }
                    case 6: {
                        this.h = (byte)5;
                        break;
                    }
                    case 7: {
                        this.h = (byte)6;
                    }
                }
                break;
            }
            case 4: {
                this.h = (byte)2;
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
        switch (this.a) {
            case 1: {
                bl2 = n2 == 4;
                break;
            }
            case 4: 
            case 5: {
                bl2 = n2 == 2 || n2 == 5 || n2 == 7;
                break;
            }
            case 6: {
                bl2 = n2 == 15;
                break;
            }
            case 7: {
                bl2 = n2 >= 3 && n2 % 2 == 0;
            }
        }
        return bl2;
    }

    protected final boolean a_() {
        int n2 = (this.b + 1) % this.b.length;
        byte by2 = this.b[n2];
        boolean bl2 = false;
        switch (by2) {
            case 10: {
                bl2 = true;
                this.b = n2;
                this.a = by2;
                this.p = (byte)3;
                break;
            }
            case 11: {
                bl2 = true;
                this.b = n2;
                this.a = by2;
                this.p = (byte)100;
                break;
            }
            case 1: {
                if (this.a((er)this.a) < 3) {
                    this.b = n2;
                    this.a = by2;
                    break;
                }
                bl2 = true;
                this.b = n2;
                this.a = by2;
                this.a((byte)3);
                break;
            }
            case 6: 
            case 7: {
                bl2 = true;
                this.b = n2;
                this.a = by2;
                this.a((byte)3);
            }
        }
        return bl2;
    }

    protected final void b() {
        switch (this.a) {
            case 1: {
                this.a(this.a.s, this.a.t, false);
                return;
            }
            case 4: 
            case 5: {
                boolean bl2;
                this.a.g = 0;
                if (((ar)this).d == 2) {
                    bl2 = this.l();
                } else {
                    boolean bl3 = bl2 = this.m();
                }
                if (!bl2) break;
                if (this.a == 4) {
                    if (!this.a.h()) {
                        this.a.g(50);
                    }
                    if (!this.a.h()) {
                        this.a.c(60, 30);
                    }
                    this.a.a(new af(((cq)this).a, 9));
                    return;
                }
                if (this.a != 5) break;
                this.h(this.a.g);
                this.a.a(new af(((cq)this).a, 8));
                return;
            }
            case 6: {
                for (int i2 = 0; i2 < 15; ++i2) {
                    int n2;
                    int n3 = this.s + (Math.abs(ar.a.nextInt()) & 0xFF) % 7 + -3;
                    if (g.a(n3, n2 = this.t + (Math.abs(ar.a.nextInt()) & 0xFF) % 7 + -3)) continue;
                    new v(13, (short)(n3 << 4), (short)(n2 << 4), ((cq)this).a, 10, true, this, this.a(), ((ar)this).d, 3);
                }
                return;
            }
            case 7: {
                new v(13, ((er)this.a).h, ((er)this.a).i, ((cq)this).a, 11, true, this, this.a(), ((ar)this).d, 3);
            }
        }
    }

    protected final void a(int n2, int n3) {
        switch (((ar)this).b) {
            case 6: {
                rpg.e.a.a((byte)0, (byte)1, ((ar)this).d, n2, n3);
                return;
            }
        }
        ((cq)this).a.a(this.h, this.h == 5 ? (byte)1 : ((ar)this).c, ((ar)this).d, n2, n3);
    }
}

