/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class bm
extends dp {
    public static short b = (short)-1;
    public static byte g;
    public static int f;

    public bm(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2);
        ((ak)this).b = rpg.e.a(ak.a, 20);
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
                        this.h = (byte)8;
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
                        this.h = (byte)6;
                        break;
                    }
                    case 7: {
                        this.h = (byte)5;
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
        ((cq)this).g = ((cq)this).a.a(this.h);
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
                bl2 = n2 == 5 || n2 == 7 || n2 == 10;
                break;
            }
            case 6: {
                bl2 = n2 == 5;
                break;
            }
            case 7: {
                bl2 = n2 == 14;
            }
        }
        return bl2;
    }

    protected final boolean a_() {
        int n2 = (((ak)this).b + 1) % ((ak)this).b.length;
        byte by2 = ((ak)this).b[n2];
        boolean bl2 = false;
        switch (by2) {
            case 10: {
                bl2 = true;
                ((ak)this).b = n2;
                this.a = by2;
                this.p = (byte)3;
                break;
            }
            case 11: {
                bl2 = true;
                ((ak)this).b = n2;
                this.a = by2;
                this.p = (byte)100;
                break;
            }
            case 1: {
                if (this.a((er)this.a) < 3) {
                    ((ak)this).b = n2;
                    this.a = by2;
                    break;
                }
                bl2 = true;
                ((ak)this).b = n2;
                this.a = by2;
                this.a((byte)3);
                break;
            }
            case 6: {
                ((ak)this).b = n2;
                this.a = by2;
                if (f > 0) break;
                bl2 = true;
                this.a((byte)3);
                break;
            }
            case 7: {
                bl2 = true;
                ((ak)this).b = n2;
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
                if (((ar)this).d == 5) {
                    bl2 = this.l();
                } else {
                    boolean bl3 = bl2 = this.m();
                }
                if (this.a != 5 || !bl2) break;
                this.h(this.a.g);
                this.a.a(new af(((cq)this).a, 10));
                return;
            }
            case 6: {
                for (int i2 = 0; i2 < 5; ++i2) {
                    new am(((er)this).h, ((er)this).i, b, g);
                }
                return;
            }
            case 7: {
                for (int i3 = 0; i3 < 15; ++i3) {
                    int n2;
                    int n3 = this.s + (Math.abs(ar.a.nextInt()) & 0xFF) % 9 + -4;
                    if (g.a(n3, n2 = this.t + (Math.abs(ar.a.nextInt()) & 0xFF) % 9 + -4)) continue;
                    new v(13, (short)(n3 << 4), (short)(n2 << 4), ((cq)this).a, 9, true, this, this.a(), ((ar)this).d, 3);
                }
                break;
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

    static {
        f = 0;
    }
}

