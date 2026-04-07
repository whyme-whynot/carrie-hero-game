/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dv
extends bz {
    private byte g = 0;
    private byte h = 0;
    private boolean e = false;
    private byte i = 0;
    private bt a;
    private ba a;
    private bx a;
    private es a;
    private byte j = 0;
    private int[] d = new int[3];
    private ba[] a = new ba[3];
    private ba[] b;
    private byte[] b;
    private cx b = null;
    private boolean f = false;

    public dv(o o2, boolean bl2) {
        super(o2);
        int n2;
        this.f = true;
        try {
            this.b = new cx("/t/ne");
        }
        catch (Exception exception) {}
        this.g = 1;
        this.d();
        this.h = (byte)2;
        this.i = 0;
        this.a = null;
        this.a = null;
        for (n2 = 0; n2 < 6; ++n2) {
            this.b[n2] = null;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            this.a[n2] = null;
        }
        this.a = this.h == 1 ? ed.a() : ed.c();
        this.b = this.b.a(0 + this.h);
        this.e = false;
        this.d();
    }

    public dv(o o2) {
        super(null);
        try {
            this.b = new cx("/t/ne");
        }
        catch (Exception exception) {}
        this.g = 0;
        ((o)this).b = new cf(this, this.b.a(0), this.b.a(1, 2));
        this.d();
    }

    public final void d() {
        super.d();
        rpg.a.a = true;
    }

    protected final boolean a(ba ba2) {
        if (this.h == 1) {
            if (ba2 != null) {
                if (this.i == 0) {
                    return ba2.b();
                }
                if (ba2.a == 17) {
                    return true;
                }
            }
        } else if (this.h == 2 && ba2 != null && ba2.a == 18) {
            return true;
        }
        return false;
    }

    private byte a(boolean n2) {
        if (n2 != 0) {
            if (this.i <= 0) {
                return 7;
            }
            if (this.a == null) {
                if (this.i >= 7) {
                    return 0;
                }
                return 7;
            }
            if (this.i == 1) {
                return 0;
            }
            for (n2 = (int)((byte)(this.i - 2)); n2 >= 0; n2 = (int)((byte)(n2 - 1))) {
                if (this.a.c[n2] != -1) continue;
                return (byte)(n2 + 1);
            }
            return 0;
        }
        if (this.i >= 7) {
            return 0;
        }
        if (this.a == null) {
            if (this.i == 0) {
                return 7;
            }
            return 0;
        }
        for (n2 = this.i; n2 < 6; n2 = (int)((byte)(n2 + 1))) {
            if (this.a.c[n2] != -1) continue;
            return (byte)(n2 + 1);
        }
        return 7;
    }

    final void a(byte by2, byte by3) {
        if (this.g == 0) {
            this.c();
            this.g = 1;
            this.d();
            this.h = (byte)(by3 + 1);
            this.i = 0;
            this.a = null;
            this.a = null;
            for (by2 = 0; by2 < 6; by2 = (byte)(by2 + 1)) {
                this.b[by2] = null;
            }
            for (by2 = 0; by2 < 3; by2 = (byte)(by2 + 1)) {
                this.a[by2] = null;
            }
            this.a = this.h == 1 ? ed.a() : ed.c();
            this.b = this.b.a(0 + this.h);
            this.e = false;
            return;
        }
        if (by2 == -1 && by3 == -1 && ((o)this).b instanceof ci) {
            this.c();
            this.d();
            return;
        }
        this.c();
        eb.e();
        this.d();
    }

    /*
     * Enabled aggressive block sorting
     */
    final boolean a(int n2, int n3) {
        block55: {
            block54: {
                if (this.j > 0) {
                    return true;
                }
                if (((bz)this).f > 0) {
                    return true;
                }
                if (o.g(n2, n3)) {
                    if (this.g == 0) {
                        eb.e();
                        this.d();
                        return true;
                    }
                    if (this.g == 1) {
                        if (this.e) {
                            this.e = false;
                            this.d();
                        } else {
                            if (((o)this).b != null && ((o)this).b instanceof ci && this.b(n2, n3)) {
                                return true;
                            }
                            if (this.f) {
                                ((o)this).a.c();
                            }
                            this.g = 0;
                            ((o)this).b = new cf(this, this.b.a(0), this.b.a(1, 2));
                            this.d();
                            this.a = null;
                        }
                        ce.c = true;
                        return true;
                    }
                }
                if (this.b(n2, n3)) {
                    return true;
                }
                if (this.e) {
                    if (o.g(n2, n3)) {
                        this.e = false;
                        return true;
                    }
                    if (!o.f(n2, n3)) {
                        this.d(n2, n3);
                        this.e(n2, n3);
                        return true;
                    }
                    this.a = this.a.a(((o)this).a);
                    if (!this.a(this.a)) {
                        this.a = null;
                        return true;
                    }
                    this.e = false;
                    if (this.h == 2) {
                        if (!(this.a instanceof es)) {
                            ((bz)this).f = (byte)15;
                            ((bz)this).a = this.b.a(8);
                            return true;
                        }
                        this.a = (es)this.a;
                        this.a[0] = null;
                        this.a[1] = null;
                        this.a[2] = null;
                        if (this.a.d[0] != -1) {
                            this.a[0] = ba.a(this.a.d[0], this.a.d[1]);
                            this.d[0] = ed.a(this.a.d[0]).a(this.a.d[0], this.a.d[1]);
                        }
                        if (this.a.d[2] != -1) {
                            this.a[1] = ba.a(this.a.d[2], this.a.d[3]);
                            this.d[1] = ed.a(this.a.d[2]).a(this.a.d[2], this.a.d[3]);
                        }
                        if (this.a.d[4] == -1) return true;
                        this.a[2] = ba.a(this.a.d[4], this.a.d[5]);
                        this.d[2] = ed.a(this.a.d[4]).a(this.a.d[4], this.a.d[5]);
                        return true;
                    }
                    if (this.h != 1) return true;
                    if (this.a instanceof bx) {
                        this.a = (bx)this.a;
                        n2 = 0;
                        while (n2 < 6) {
                            this.b[n2] = null;
                            ++n2;
                        }
                        return true;
                    }
                    if (this.a.a != 17) {
                        ((bz)this).f = (byte)15;
                        ((bz)this).a = this.b.a(9);
                        return true;
                    }
                    n2 = 0;
                    n3 = ed.a((byte)17).a((byte)17, this.a.b);
                    this.b[this.i - 1] = this.a;
                    int n4 = 0;
                    while (true) {
                        if (n4 >= 6) {
                            if (n3 >= n2) return true;
                            this.b[this.i - 1] = null;
                            ((bz)this).f = (byte)15;
                            ((bz)this).a = this.b.a(11);
                            return true;
                        }
                        if (this.b[n4] != null && this.b[n4].a == 17 && this.b[n4].b == this.a.b) {
                            ++n2;
                        }
                        ++n4;
                    }
                }
                if (this.h != 1) break block54;
                if (n3 == 50 || n2 == 1) {
                    this.i = this.a(true);
                    break block55;
                } else if (n3 == 56 || n2 == 6) {
                    this.i = this.a(false);
                }
                break block55;
            }
            if (n3 == 50 || n2 == 1) {
                this.i = (byte)((this.i + 1) % 2);
            } else if (n3 == 56 || n2 == 6) {
                this.i = (byte)((this.i + 1) % 2);
            }
        }
        if (!o.f(n2, n3)) return true;
        if (this.i == 0) {
            this.e = true;
            this.a = this.h == 1 ? ed.a() : ed.c();
            return true;
        }
        if (this.h == 2) {
            if (this.a == null) {
                ((bz)this).f = (byte)15;
                ((bz)this).a = rpg.d.N;
                return true;
            }
            if (this.f) {
                dv dv2 = this;
                ba ba2 = ba.a(dv2.a.c[0], dv2.a.c[1]);
                if (!ed.a(ba2.a).a(ba2.a, ba2.b, 1)) {
                    ci ci2 = (ci)((o)dv2).a;
                    ci2.a(((bz)dv2).a.a(6), 0, ba2);
                    return true;
                }
                ci ci3 = (ci)((o)dv2).a;
                ci3.a(((bz)dv2).a.a(3), 1, ba2);
                return true;
            }
            if (this.d[0] != 0 && this.d[1] != 0 && this.d[2] != 0) {
                this.j = (byte)15;
                ((bz)this).a = this.b.a(5 + (this.h - 1));
                return true;
            }
            if (!ey.f) {
                ((o)this).b = new ci(this);
                ba ba3 = ba.a(this.a.c[0], this.a.c[1]);
                ((ci)((o)this).b).a(((bz)this).a.a(3), ba3);
                return true;
            }
        } else {
            if (this.h != 1) return true;
            if (this.i > 0 && this.i < 7) {
                this.e = true;
                this.a = ed.a((byte)17);
                return true;
            }
            if (this.i != 7) return true;
            if (this.a == null) return false;
            if (this.a.c == null) {
                return false;
            }
            n3 = 0;
            for (n2 = 0; n2 < 6; ++n2) {
                if (this.a.c[n2] != -1) continue;
                ++n3;
            }
            if (n3 == 0) {
                ((bz)this).f = (byte)15;
                ((bz)this).a = this.b.a(10);
                return true;
            }
            byte[] byArray = new byte[16];
            byte[] byArray2 = new byte[16];
            boolean bl2 = false;
            boolean bl3 = false;
            for (n2 = 0; n2 < 16; ++n2) {
                byArray[n2] = 0;
                byArray2[n2] = 0;
            }
            for (n2 = 0; n2 < 6; ++n2) {
                if (this.a.c[n2] >= 0) {
                    byte by2 = this.a.c[n2];
                    byArray[by2] = (byte)(byArray[by2] + 1);
                    continue;
                }
                if (this.b[n2] == null) continue;
                byte by3 = this.b[n2].b;
                byArray2[by3] = (byte)(byArray2[by3] + 1);
                bl3 = true;
            }
            for (n2 = 0; n2 < 6; ++n2) {
                if (byArray2[n2] <= 1) continue;
                bl2 = true;
            }
            for (n2 = 0; n2 < 16; ++n2) {
                if (byArray2[n2] <= 0 || byArray[n2] <= 0) continue;
                bl2 = true;
            }
            if (!bl3) {
                return false;
            }
            if (bl2) {
                ((bz)this).f = (byte)15;
                ((bz)this).a = this.b.a(14);
                return true;
            }
            boolean bl4 = true;
            for (n2 = 0; n2 < 6; ++n2) {
                if (this.b[n2] == null || ed.a(this.b[n2].a).a(this.b[n2].a, this.b[n2].b) > 0) continue;
                bl4 = false;
            }
            if (bl4) {
                n2 = 0;
                while (true) {
                    if (n2 >= 6) {
                        ed.a.i();
                        ((bz)this).f = (byte)15;
                        ((bz)this).a = ((bz)this).a.a(3);
                        return true;
                    }
                    if (this.b[n2] != null) {
                        this.a.c[n2] = this.b[n2].b;
                        ed.a(this.b[n2].a).b(this.b[n2].a, this.b[n2].b, 1);
                    }
                    this.b[n2] = null;
                    ++n2;
                }
            }
        }
        ((bz)this).f = (byte)15;
        ((bz)this).a = this.b.a(7);
        return true;
    }

    protected final void a(dd dd2) {
        ed.a.c();
        o.a(dd2, 3);
        if (this.g == 0) {
            return;
        }
        if (this.h != 0) {
            int n2;
            byte by2;
            this.a(dd2, false, true, this.b, false);
            if (this.e) {
                this.a(dd2, (byte)0, false, 1, true);
                int n3 = ((o)this).b + 80;
                o.a(dd2, ((o)this).a, n3, 16);
                this.a(dd2, this.a);
                int n4 = ((o)this).b + 174 - 11;
                this.b(dd2);
                ba ba2 = this.a.a(((o)this).a);
                this.a(dd2, ((o)this).a, n3 + 2, ba2);
                dd2.b(((o)this).a, ((o)this).b, 160, 174);
                dd2.a(3550755);
                this.b(dd2, ((o)this).a + 111, n4 + 2, ed.e);
            } else {
                int n5;
                Object object;
                Object object2 = object = this.h == 1 ? this.a : this.a;
                if (this.e) {
                    object = this.a;
                }
                o.c(dd2, ((o)this).a + 73, ((o)this).b + 15, 14, 14, 0);
                if (object != null) {
                    ((ba)object).a(dd2, ((o)this).a + 73, ((o)this).b + 15);
                }
                if (this.i == 0) {
                    bz.b(dd2, ((o)this).a + 73, ((o)this).b + 15);
                }
                o.a(dd2, ((o)this).a, ((o)this).b + 31, 16);
                this.a(dd2, ((o)this).a, ((o)this).b + 31 + 2, (ba)object, this.h != 1);
                if (this.h == 1) {
                    for (int i2 = 0; i2 < 6; ++i2) {
                        byte by3 = -3;
                        if (this.a != null) {
                            by3 = this.a.c[i2];
                        }
                        if (this.b[i2] != null) {
                            by3 = ((bk)this.b[i2]).d;
                        }
                        boolean bl2 = this.i == (byte)(i2 + 1);
                        by2 = by3;
                        n2 = ((o)this).b + 31 + 2 + 75 + (i2 / 2 << 4);
                        n5 = ((o)this).a + i2 % 2 * 80;
                        dd dd3 = dd2;
                        object = this;
                        if (by2 <= -2) continue;
                        o.c(dd3, n5 + 1, n2, 78, 15, bl2 ? 26214 : 7027456);
                        dd3.a(bl2 ? 0xFF0000 : 3550755);
                        dd3.e(n5 + 2, n2, n5 + 80 - 3, n2);
                        dd3.e(n5 + 2, n2 + 14, n5 + 80 - 3, n2 + 14);
                        dd3.e(n5 + 1, n2 + 1, n5 + 1, n2 + 14);
                        dd3.e(n5 + 80 - 2, n2 + 1, n5 + 80 - 2, n2 + 14);
                        object = q.a(by2);
                        o.c(dd3, n5 + 4, n2 + 4, 5, 5, 3550755);
                        dd3.a(0);
                        dd3.a(n5 + 4 + 1, n2 + 4 + 1, 3, 3);
                        dd3.a(15723216);
                        ah.a(dd3, n5 + 40 + 5, n2 + 1, (byte[])object, 0, 1);
                    }
                    this.a(dd2, ((o)this).a + 3, ((o)this).b + 174 - 16, 154, this.b.a(3), this.i == 7);
                } else {
                    int n6;
                    for (n6 = 0; n6 < 3; ++n6) {
                        by2 = this.d[n6];
                        ba ba3 = this.a[n6];
                        n5 = n6;
                        dd dd4 = dd2;
                        object = this;
                        int n7 = ((o)object).b + 31 + 5 + 27 + n5 * 15;
                        o.c(dd4, ((o)object).a + 3, n7, 90, 14, 3550755);
                        dd4.a(by2 == 0 ? 0xFF0000 : 15723216);
                        if (ba3 != null) {
                            ah.a(dd4, ((o)object).a + 3 + 2, n7 + 1, ba3.a, 0);
                        }
                        o.c(dd4, ((o)object).a + 3 + 90 + 2, n7, 62, 14, 3550755);
                        dd4.a(15723216);
                        o.b(dd4, by2, ((o)object).a + 3 + 90 + 2 + 62 - 3, n7 + 3, 8, 0);
                    }
                    this.a(dd2, ((o)this).a + 3, ((o)this).b + 174 - 16, 154, this.b.a(4), this.i == 1);
                    if (this.f) {
                        n6 = rpg.a.c;
                        int n8 = ((o)this).b + 174 - 46;
                        dd2.a(3550755);
                        ah.a(dd2, n6 - 1, n8 - 1, rpg.d.M, 0, 1);
                        ah.a(dd2, n6 - 1, n8, rpg.d.M, 0, 1);
                        ah.a(dd2, n6 - 1, n8 + 1, rpg.d.M, 0, 1);
                        ah.a(dd2, n6 + 1, n8 - 1, rpg.d.M, 0, 1);
                        ah.a(dd2, n6 + 1, n8, rpg.d.M, 0, 1);
                        ah.a(dd2, n6 + 1, n8 + 1, rpg.d.M, 0, 1);
                        ah.a(dd2, n6, n8 - 1, rpg.d.M, 0, 1);
                        ah.a(dd2, n6, n8 + 1, rpg.d.M, 0, 1);
                        dd2.a(0xFF0000);
                        ah.a(dd2, n6, n8, rpg.d.M, 0, 1);
                    }
                }
            }
            if (this.j > 0 || ((bz)this).f > 0) {
                bz.a(dd2, ((o)this).a, ((o)this).b, ((bz)this).a, 1);
                if (((bz)this).f > 0) {
                    ((bz)this).f = (byte)(((bz)this).f - 1);
                    if (((bz)this).f == 0) {
                        this.j = 0;
                        ((bz)this).f = 0;
                        ((bz)this).a = null;
                    }
                }
                if (this.j > 0) {
                    this.j = (byte)(this.j - 1);
                    if (this.j == 0) {
                        byte[] byArray;
                        dv dv2 = this;
                        ba ba4 = ba.a(dv2.a.c[0], dv2.a.c[1]);
                        if (!ed.a(ba4.a).a(ba4.a, ba4.b, 1)) {
                            byArray = ((bz)dv2).a.a(6);
                        } else {
                            by2 = ed.a(dv2.a.d[0]).a(dv2.a.d[0], dv2.a.d[1], true);
                            n2 = by2 == 0 ? 0 : 1;
                            by2 = ed.a(dv2.a.d[2]).a(dv2.a.d[2], dv2.a.d[3], true);
                            n2 = by2 == 0 ? 0 : n2;
                            by2 = ed.a(dv2.a.d[4]).a(dv2.a.d[4], dv2.a.d[5], true);
                            n2 = by2 == 0 ? 0 : n2;
                            if (n2 == 0) {
                                byArray = dv2.b.a(7);
                            } else if (ed.a(ba4.a).a(ba4, 1) == 0) {
                                byArray = ((bz)dv2).a.a(6);
                            } else {
                                ed.a(dv2.a.d[0]).b(dv2.a.d[0], dv2.a.d[1], 1);
                                ed.a(dv2.a.d[2]).b(dv2.a.d[2], dv2.a.d[3], 1);
                                ed.a(dv2.a.d[4]).b(dv2.a.d[4], dv2.a.d[5], 1);
                                dv2.d[0] = dv2.d[0] - 1;
                                dv2.d[1] = dv2.d[1] - 1;
                                dv2.d[2] = dv2.d[2] - 1;
                                byArray = ((bz)dv2).a.a(3);
                            }
                        }
                        ((bz)this).a = byArray;
                        this.j = 0;
                        ((bz)this).f = (byte)15;
                    }
                }
                this.d();
            }
        }
    }
}

