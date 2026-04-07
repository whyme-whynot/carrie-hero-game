/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class v
extends y
implements ev {
    private t a;
    private int b;
    private byte e;
    private cq a = null;
    private int c;
    private byte f;
    private byte g;
    private int d;
    private int e;

    v(byte by2, short s2, short s3, t t2, byte by3, boolean bl2, cq cq2, int n2, byte by4, byte by5) {
        super(by2, (byte)1, s2, s3, bl2);
        this.a = cq2;
        this.c = n2;
        this.f = by4;
        this.g = by5;
        this.a = t2;
        this.e = by3;
        this.b = 0;
        ((y)this).a = this.a.a(this.e);
        ed.a.a(this);
        switch (((y)this).c) {
            case 4: {
                this.g = (byte)6;
                this.d = (100 - this.h) / this.g;
                this.e = (150 - this.i) / this.g;
                return;
            }
            case 5: {
                this.g = (byte)6;
                this.d = (160 - this.h) / this.g;
                this.e = (150 - this.i) / this.g;
                return;
            }
            case 6: {
                this.g = (byte)3;
                this.d = (230 - this.h) / this.g;
                this.e = (150 - this.i) / this.g;
            }
        }
    }

    final void a() {
        if (((y)this).a > ((y)this).a) {
            ((y)this).a = -1;
        }
        if (this.b++ >= ((y)this).a) {
            ((y)this).a = true;
        }
        block0 : switch (((y)this).c) {
            case 1: {
                ar[] arArray = cq.a();
                for (int i2 = 0; i2 < 2; ++i2) {
                    if (arArray[i2] == null || arArray[i2].h() || arArray[i2].s != this.s || arArray[i2].t != this.t || arArray[i2].h()) continue;
                    arArray[i2].f(50);
                    arArray[i2].c(60, 30);
                }
                if (!((y)this).a) break;
                this.b = 0;
                ((y)this).a = -1;
                switch (this.e) {
                    case 16: {
                        ((y)this).a = false;
                        this.e = (byte)((ar.a.nextInt() & 1) == 0 ? 17 : 18);
                        ((y)this).a = (byte)(Math.abs(ar.a.nextInt() & 0xFF) % 8 + 35);
                        return;
                    }
                    case 19: {
                        ((y)this).a = true;
                        return;
                    }
                }
                ((y)this).a = false;
                this.e = (byte)19;
                ((y)this).a = this.a.a(this.e);
                return;
            }
            case 3: {
                if (this.g > 0) {
                    this.g = (byte)(this.g - 1);
                    ((y)this).a = false;
                    byte by2 = (byte)(this.s + rpg.d.U[this.f]);
                    byte by3 = (byte)(this.t + rpg.d.V[this.f]);
                    if (!g.a(by2, by3) && !ed.a.b((int)by2, (int)by3)) {
                        this.a((short)(by2 << 4), (short)(by3 << 4));
                        this.E();
                        boolean[] blArray = new boolean[]{false, false};
                        ar[] arArray = cq.a();
                        for (int i3 = 0; i3 < 2; ++i3) {
                            for (int i4 = 0; i4 < this.u; ++i4) {
                                if (arArray[i3] == null || blArray[i3] || arArray[i3].t != this.t || arArray[i3].s != this.s + i4) continue;
                                blArray[i3] = true;
                                this.a.b(arArray[i3], this.c, this.f);
                                ((y)this).a = true;
                            }
                        }
                        break;
                    }
                    ((y)this).a = true;
                    return;
                }
                ((y)this).a = true;
                return;
            }
            case 14: {
                if (this.b == 1) {
                    boolean[] blArray = new boolean[]{false, false};
                    ar[] arArray = cq.a();
                    for (int i5 = 0; i5 < 2; ++i5) {
                        for (int i6 = 0; i6 < this.u; ++i6) {
                            if (arArray[i5] == null || blArray[i5] || arArray[i5].t != this.t || arArray[i5].s != this.s + i6) continue;
                            blArray[i5] = true;
                            this.a.b(arArray[i5], this.c, this.f);
                        }
                    }
                    return;
                }
                if (this.b != 2 || this.g <= 1) break;
                this.g = (byte)(this.g - 1);
                byte by4 = (byte)(this.s + rpg.d.U[this.f]);
                byte by5 = (byte)(this.t + rpg.d.V[this.f]);
                if (!g.a(by4, by5) && !ed.a.b((int)by4, (int)by5)) {
                    new v(((y)this).c, (short)(by4 << 4), (short)(by5 << 4), this.a, this.e, ((y)this).b, this.a, this.c, this.f, this.g);
                }
                return;
            }
            case 13: {
                if (this.b != this.g) break;
                boolean[] blArray = new boolean[]{false, false};
                ar[] arArray = cq.a();
                for (int i7 = 0; i7 < 2; ++i7) {
                    for (int i8 = 0; i8 < this.u; ++i8) {
                        if (arArray[i7] == null || blArray[i7] || arArray[i7].s != this.s + i8 || arArray[i7].t != this.t) continue;
                        blArray[i7] = true;
                        this.a.b(arArray[i7], this.c, this.f);
                    }
                }
                return;
            }
            case 9: {
                if (this.b != this.g) break;
                byte by6 = (byte)(this.s - 1);
                byte by7 = (byte)(this.s + 3);
                byte by8 = (byte)(this.t - 3);
                byte by9 = (byte)(this.t + 2);
                ar[] arArray = cq.a();
                for (int i9 = 0; i9 < 2; ++i9) {
                    if (arArray[i9] == null || arArray[i9].s < by6 || arArray[i9].s > by7 || arArray[i9].t < by8 || arArray[i9].t > by9) continue;
                    this.a.b(arArray[i9], this.c, this.f);
                    break block0;
                }
                return;
            }
            case 4: 
            case 5: 
            case 6: {
                if (this.g > 0) {
                    ((y)this).a = false;
                    this.g = (byte)(this.g - 1);
                    this.h = (short)(this.h + this.d);
                    this.i = (short)(this.i + this.e);
                    this.a(this.h, this.i);
                    this.E();
                    return;
                }
                ((y)this).a = true;
                new v(7, this.h, (short)(this.i + 16), this.a, 8, true, this.a, this.c, 1, 10);
                new v(7, this.h, this.i, this.a, 9, true, this.a, this.c, 2, 10);
                return;
            }
            case 7: {
                if (this.g > 0) {
                    this.g = (byte)(this.g - 1);
                    ((y)this).a = false;
                    byte by10 = (byte)(this.t + rpg.d.V[this.f]);
                    if (by10 >= 0 && by10 < g.d) {
                        this.a(this.h, (short)(by10 << 4));
                        this.E();
                        ar[] arArray = cq.a();
                        for (int i10 = 0; i10 < 2; ++i10) {
                            if (arArray[i10] == null || arArray[i10].s < this.s - 2 || arArray[i10].s >= this.s + 2 || arArray[i10].t != this.t) continue;
                            this.a.b(arArray[i10], this.c, this.f);
                            ((y)this).a = true;
                            new v(0, arArray[i10].h, arArray[i10].i, this.a, 10, true, null, 0, 0, 0);
                        }
                        break;
                    }
                    ((y)this).a = true;
                    return;
                }
                ((y)this).a = true;
            }
        }
    }

    final void a(int n2, int n3) {
        switch (((y)this).c) {
            case 2: {
                n3 = n3 + this.i + this.r;
                while (n3 <= rpg.a.b) {
                    this.a.a(this.e, (byte)1, ((y)this).a, n2 + this.h + this.q, n3 += 16);
                }
                break;
            }
            case 8: {
                n3 = n3 + this.i + this.r - 8;
                while (n3 > 0) {
                    this.a.a(this.e, (byte)1, ((y)this).a, n2 + this.h + this.q, n3 -= 16);
                }
                break;
            }
            default: {
                this.a.a(this.e, ((y)this).d, ((y)this).a % ((y)this).a, n2 + this.h + this.q + (this.u - 1 << 3), n3 + this.i + this.r);
            }
        }
    }
}

