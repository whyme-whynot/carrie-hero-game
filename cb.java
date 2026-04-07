/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class cb
extends b {
    protected static final byte[] a = new byte[]{8, 8, 2};
    protected static byte f = (byte)2;
    protected static byte g = (byte)(4 * f);
    protected byte h;
    protected int e;
    protected boolean e = 0;
    protected boolean f = false;
    protected boolean g;
    protected byte i;
    protected cx a;
    protected boolean h = (byte)25;
    protected boolean i;
    protected byte[] b;
    protected byte j;
    protected ek a = ed.a;

    abstract void g();

    abstract void a();

    abstract byte a(byte var1, boolean var2);

    abstract byte a(byte var1);

    abstract boolean a(byte var1);

    protected abstract void c(byte var1);

    protected abstract void b(byte var1, byte var2);

    protected abstract void h();

    protected abstract void a(dd var1, byte var2, int var3, int var4);

    public cb(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, (byte)4, by4);
        this.i = this.a.b > 0;
        this.g = true;
        ((o)this).b = true;
        this.h = false;
        this.j = (byte)3;
        this.g();
    }

    protected final boolean a(int n2, int n3, byte by2) {
        if (o.h(n2, n3)) {
            this.e = (this.e + by2 - 1) % by2;
            this.g = true;
        } else if (o.i(n2, n3)) {
            this.e = (this.e + 1) % by2;
            this.g = true;
        } else if (n2 == 6 || n2 == 8 || n3 == 56 || n3 == 53) {
            ((o)this).a = 0;
            this.e = false;
        } else {
            return false;
        }
        return true;
    }

    protected final boolean b(int n2, int n3, byte by2) {
        if (o.h(n2, n3)) {
            this.i = (byte)((this.i + by2 - 1) % by2);
        } else if (o.i(n2, n3)) {
            this.i = (byte)((this.i + 1) % by2);
        } else if (n2 == 6 || n3 == 56) {
            this.f = false;
            this.e = true;
        } else {
            return false;
        }
        return true;
    }

    protected final void a(dd dd2, int n2, int n3, byte by2) {
        int n4;
        int n5;
        if (this.g) {
            this.a();
        }
        by2 = (byte)(by2 >> 1);
        this.a(dd2, false, true, true, false);
        int n6 = rpg.a.c - 48;
        dd2.a(0);
        dd2.a(n6, n2, 96, 16);
        if (!this.e) {
            o.a(dd2, n6 - 4, n2 + 7, 104, 0, false);
        }
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, n2 + 1, bh.a.a(20 + this.e), 0, 1);
        dd2.a(15723216);
        dd2.e(((o)this).a, n3 + 1, ((o)this).a + 160 - 1, n3 + 1);
        dd2.e(((o)this).a, n3 + 120, ((o)this).a + 160 - 1, n3 + 120);
        for (n6 = 0; n6 < by2; ++n6) {
            for (n5 = 0; n5 < f; ++n5) {
                n2 = (byte)(n5 + n6 * f);
                n2 = this.a((byte)n2, true);
                this.a(dd2, ((o)this).a + 2 + n5 * 80, n3 + 10 + n6 * 29, (byte)n2, true);
            }
        }
        if (this.e != 2) {
            n6 = n3 + 1 + by2 * 30;
            dd2.a(3550755);
            dd2.a(((o)this).a, n6, 160, 30 * (4 - by2) - 1);
            n5 = 4 - by2;
            for (n6 = 0; n6 < n5; ++n6) {
                for (n4 = 0; n4 < f; ++n4) {
                    n2 = (byte)(n4 + n6 * f);
                    n2 = this.a((byte)n2, false);
                    this.a(dd2, ((o)this).a + 2 + n4 * 80, n3 + 10 + (n6 + by2) * 29, (byte)n2, this.a((byte)n2));
                }
            }
        }
        if (this.i) {
            n6 = ((o)this).a + 160 - 30 - 1;
            n4 = ((o)this).b + 174 - 10 - 1;
            dd2.a(3550755);
            dd2.a(n6, n4, 30, 10);
            dd2.a(rpg.e.c[1], n6 + 4, n4 + 1, 20);
            o.b(dd2, this.a.b, n6 + 30 - 4, n4 + 1, 8, 0);
        }
    }

    protected final void b(dd dd2) {
        int n2 = ((o)this).b + 13;
        if (this.e) {
            int n3 = rpg.a.c - 48;
            o.a(dd2, n3 - 4, n2 + 5, 104, this.e ? o.b[((o)this).e] : 0, false);
            dd2.d(n3 + 1, n2 + 1, 93, 13);
            return;
        }
        if (this.f) {
            int n4 = ((o)this).a + 1;
            int n5 = ((o)this).b + 174 - 14 - 2;
            dd2.a(o.b[((o)this).e]);
            dd2.d(n4, n5, 60, 14);
            return;
        }
        int n6 = ((o)this).a / f;
        int n7 = ((o)this).a % f;
        int n8 = n7 == 0 ? 0 : 4;
        n7 = ((o)this).a + 2 + (n7 * 76 + n8);
        n2 = n2 + 16 + 10 + n6 * 29;
        cb.a(dd2, n7, n2, (byte)76, (byte)14, (byte)(this.h + 2), (byte)4, o.b[((o)this).e]);
    }

    protected static void a(dd dd2, int n2, int n3, byte by2, byte by3, byte by4, byte by5, int n4) {
        by2 = (byte)(n2 + (76 - by4 >> 1));
        by3 = (byte)(n3 + 14 - 1);
        dd2.a(n4);
        n4 = by4 - 1;
        dd2.e(n2, n3, n2 + 75, n3);
        dd2.e(by2, by3 + by5, by2 + n4, by3 + by5);
        for (int i2 = 0; i2 < 2; ++i2) {
            dd2.e(n2 + i2 * 75, n3, n2 + i2 * 75, by3);
            dd2.e(by2 + i2 * n4, by3, by2 + i2 * n4, by3 + by5 - 1);
        }
        dd2.e(n2, by3, by2, by3);
        dd2.e(by2 + by4, by3, n2 + 75, by3);
    }

    private void a(dd dd2, int n2, int n3, byte by2, boolean by3) {
        byte by4;
        int n4 = n2 + (76 - this.h >> 1);
        int n5 = n3 + 14;
        if (by2 == -2) {
            cb.a(dd2, n2, n3, (byte)76, (byte)14, this.h, (byte)3, 0);
            return;
        }
        dd2.a(0);
        dd2.a(n2, n3, 76, 14);
        dd2.a(n4, n5, (int)this.h, 3);
        if (by2 < 0) {
            return;
        }
        byte by5 = this.a(by2);
        if (by5 > 0) {
            by4 = this.j == 3 ? (byte)7 : 4;
            dd2.a(by3 != 0 ? 16755968 : 9531436);
            for (by3 = 0; by3 < by5; by3 = (byte)(by3 + 1)) {
                dd2.a(n4 + 1 + by3 * (by4 + 1), n5, (int)by4, 2);
            }
        } else {
            if (by5 == -1) {
                dd2.a(rpg.e.h, n2 + 38, n3 + 1, 17);
                return;
            }
            if (by5 < -1) {
                return;
            }
        }
        dd2.a(by5 > 0 ? 0xFFFFFF : 0x7F7F7F);
        by4 = this.b(by2);
        by2 = (byte)(n2 + 38);
        if (this.e == 0) {
            this.a(dd2, by4, n2 + 1, n3 + 1);
            rpg.a.a(dd2);
            by2 = (byte)(by2 + 7);
        }
        ah.a(dd2, (int)by2, n3, this.a.a(by4 << 1), 1, 1);
    }

    protected final void a(dd dd2, byte by2) {
        int n2 = ((o)this).a + 1;
        int n3 = ((o)this).b + 174 - 14 - 1;
        dd2.a(3550755);
        dd2.a(n2, n3, 60, 14);
        dd2.a(14597755);
        ah.a(dd2, n2 + 29, n3, rpg.e.b.a(4), 0);
        this.a(dd2, n2 + 8, n3 + 1, this.i + 1, by2, 4);
        o.a(dd2, n2 + 2, n3 + 4, 56, 0xFFFFFF, false);
    }

    protected final void a(byte[][] byArray) {
        int n2 = this.e == 2 ? (((o)this).a % 2 == 1 ? 8 : 4) : (((o)this).a % 2 == 0 ? 8 : 4);
        ((o)this).b = new ee(this, byArray, n2);
    }

    protected final void a(byte by2, byte by3, boolean bl2, boolean bl3) {
        if (bl2) {
            by2 = (byte)(by2 - 4);
        }
        ((o)this).b = new ew(this, by2, (byte)this.e, by3, bl3 ? (byte)3 : 5);
    }

    protected byte b(byte by2) {
        return by2;
    }

    protected final boolean a(int n2, int n3, int n4, boolean bl2) {
        if (n3 == 50 || n2 == 1) {
            if (((o)this).a == 0 || ((o)this).a == 1) {
                this.e = true;
            } else {
                ((o)this).a = (byte)(((o)this).a - 2);
            }
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            if (((o)this).a >= n4 - 2) {
                if (bl2) {
                    this.f = true;
                } else {
                    this.e = true;
                }
            } else {
                ((o)this).a = (byte)(((o)this).a + f);
            }
            return true;
        }
        return false;
    }

    protected final boolean a(boolean bl2, byte by2) {
        int n2;
        byte by3 = ((o)this).a < by2 ? (byte)1 : 0;
        byte by4 = (byte)(by3 != 0 ? ((o)this).a : ((o)this).a - by2);
        if ((by3 = this.a(by4, by3 != 0)) < 0) {
            return true;
        }
        by4 = this.a(by3);
        if (by4 < 0) {
            return true;
        }
        int n3 = n2 = bl2 ? 2 : 0;
        if (((o)this).a < by2) {
            if (this.i && by4 < this.j) {
                this.a(bh.a.a(24, 28, 25));
            } else {
                this.a(bh.a.a(28, 25));
            }
        } else if (this.i && by4 < this.j) {
            if (by4 == 0) {
                this.a(bh.a.a(24, 25));
            } else {
                this.a(bh.a.a(24, n2 + 29, n2 + 30, 25));
            }
        } else if (by4 == 0) {
            this.a(by3, by4, !bl2, !bl2);
        } else {
            this.a(bh.a.a(n2 + 29, n2 + 30, 25));
        }
        return true;
    }

    protected final void a(byte by2, byte by3, byte by4, byte by5, boolean bl2) {
        if (((o)this).a < by5) {
            if (this.i && by4 < this.j) {
                if (by2 == 0) {
                    this.c(by3);
                    return;
                }
                if (by4 > 0 && by2 == 1) {
                    ed.a(((o)this).a, bl2);
                    return;
                }
                this.a(by3, by4, bl2, bl2);
                return;
            }
            if (by2 == 0) {
                ed.a(((o)this).a, bl2);
                return;
            }
            this.a(by3, by4, bl2, bl2);
            return;
        }
        if (this.i && by4 < this.j) {
            if (by2 == 0) {
                this.c(by3);
                return;
            }
            if (by4 > 0 && (by2 == 1 || by2 == 2)) {
                ed.d(by2 - 1 + (bl2 ? 0 : 2), by3);
                return;
            }
            this.a(by3, by4, bl2, bl2);
            return;
        }
        if (by2 == 0 || by2 == 1) {
            ed.d(by2 + (bl2 ? 0 : 2), by3);
            return;
        }
        this.a(by3, by4, bl2, bl2);
    }

    protected final void b(byte by2, byte by3, byte by4, byte by5, boolean bl2) {
        if (((o)this).a < by5) {
            if (this.i && by4 < this.j) {
                if (by2 == 0) {
                    this.c(by3);
                    return;
                }
                if (by2 == 1) {
                    this.h();
                    return;
                }
                this.a(by3, by4, false, bl2);
                return;
            }
            if (by2 == 0) {
                this.h();
                return;
            }
            this.a(by3, by4, false, bl2);
            return;
        }
        if (this.i && by4 < this.j) {
            if (by2 == 0) {
                this.c(by3);
                return;
            }
            if (by4 > 0 && by2 > 0 && by2 <= by5) {
                this.b((byte)(by2 - 1), by3);
                return;
            }
            this.a(by3, by4, false, bl2);
            return;
        }
        if (by2 >= 0 && by2 <= by5 - 1) {
            this.b(by2, by3);
            return;
        }
        this.a(by3, by4, false, bl2);
    }

    protected final void i() {
        this.a.b = (short)(this.a.b - 1);
        this.i = this.a.b > 0;
        this.h = true;
    }
}

