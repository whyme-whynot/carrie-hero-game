/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class be
extends ak {
    private byte[] ab = null;
    private byte[] ac = null;
    public static be a = null;
    public static bs[] a = null;
    private byte g;
    private byte o;
    private boolean j = false;
    private final byte[] ad = new byte[]{-22, 24, 35, 24};
    private final byte[] ae = new byte[]{-30, 9, 50, 9};
    private byte[] af = new byte[]{-2, 4, 1, 3};
    private byte[] ag = new byte[]{6, 12, 8, 13};

    public be(short s2, short s3, short s4, byte by2) {
        super((short)135, (short)100, s4, by2, eq.a[by2].a);
        this.ab = rpg.e.a(ak.a, 12);
        this.ac = rpg.e.a(ak.a, 14);
        this.b = rpg.e.a(ak.a, 15);
        this.c = rpg.e.a(ak.a, 16);
        this.d = rpg.e.a(ak.a, 17);
        this.a(this.ab);
        this.b = -1;
        a = this;
        this.c((byte)1);
        this.a((byte)1);
    }

    protected final void a() {
        this.h = ((ar)this).b == 3 ? this.ac[((ak)this).a] : (byte)0;
        ((cq)this).g = ((cq)this).a.a(this.h);
    }

    protected final void a(int n2, int n3) {
        ((cq)this).a.a(this.h, (byte)1, ((ar)this).d, n2, n3);
    }

    protected final void k() {
        if (((l)this).a <= 0 && !((cq)this).g) {
            be be2 = this;
            this.b = (be2.b + 1) % be2.b.length;
            ((ak)be2).a = be2.b[be2.b];
            if (((ak)be2).a == 4 && !be2.j) {
                be2.b = (be2.b + 1) % be2.b.length;
                ((ak)be2).a = be2.b[be2.b];
            }
            switch (((ak)be2).a) {
                case 3: {
                    be2.j = false;
                }
            }
            be2.a((byte)3);
            this.a((byte)3);
        }
    }

    private final boolean l() {
        return this.h == 7;
    }

    public final boolean a(ek ek2, byte by2, int n2, boolean bl2, byte by3, byte by4, boolean bl3, boolean bl4, boolean bl5) {
        if (!this.l()) {
            return super.a(ek2, by2, -90, bl2, by3, by4, bl3, bl4, bl5);
        }
        return super.a(ek2, by2, n2, bl2, by3, by4, bl3, bl4, bl5);
    }

    public final boolean a(int n2, byte by2) {
        if (!this.l()) {
            return super.a(-90, by2);
        }
        return super.a(n2, by2);
    }

    protected final boolean a(ar ar2, int n2, byte by2) {
        if (!this.l()) {
            return super.a(ar2, -90, by2);
        }
        return super.a(ar2, n2, by2);
    }

    protected final boolean a(int n2) {
        switch (((ak)this).a) {
            case 0: 
            case 1: {
                if (n2 == 6) {
                    ed.a.c(1, 1);
                    if (((ak)this).a == 0) {
                        new v(0, (short)(((er)this).h + this.ad[0]), (short)(((er)this).i + this.ad[1]), ((cq)this).a, 11, false, a[0], this.a(), 2, 1);
                        break;
                    }
                    new v(0, (short)(((er)this).h + this.ad[2]), (short)(((er)this).i + this.ad[3]), ((cq)this).a, 11, false, a[1], this.a(), 2, 1);
                    break;
                }
                if (n2 != 7) break;
                ed.a.c(1, 2);
                break;
            }
            case 2: {
                if (n2 == 6) {
                    ed.a.c(2, 2);
                    new v(0, (short)(((er)this).h + this.ad[0]), (short)(((er)this).i + this.ad[1]), ((cq)this).a, 11, false, a[0], this.a(), 2, 1);
                    new v(0, (short)(((er)this).h + this.ad[2]), (short)(((er)this).i + this.ad[3]), ((cq)this).a, 12, false, a[1], this.a(), 2, 1);
                    break;
                }
                if (n2 == 7) {
                    ed.a.c(2, 1);
                    break;
                }
                if (n2 == 8) {
                    ed.a.c(1, 2);
                    break;
                }
                if (n2 != 9) break;
                ed.a.c(1, 1);
                break;
            }
            case 3: {
                if (this.j || n2 <= 2) break;
                ek ek2 = ((ak)this).a;
                if (((er)ek2).k || ((er)ek2).l) break;
                new v(0, (short)(((er)this).h + this.ae[0]), (short)(((er)this).i + this.ae[1]), ((cq)this).a, 13, false, a[0], this.a(), 2, 1);
                new v(0, (short)(((er)this).h + this.ae[2]), (short)(((er)this).i + this.ae[3]), ((cq)this).a, 13, false, a[1], this.a(), 2, 1);
                this.j = true;
                this.g = ek2.s;
                this.o = ek2.t;
                for (int n3 = 1; n3 <= 4; n3 = (int)((byte)(n3 + 1))) {
                    this.a((byte)(this.g + rpg.d.U[n3]), (byte)(this.o + rpg.d.V[n3]), false);
                }
                break;
            }
            case 4: {
                if (n2 == 5) {
                    new v(0, (short)(this.g << 4), (short)(this.o << 4), ((cq)this).a, 16, false, this, this.a(), 2, 1);
                    break;
                }
                if (n2 != 7) break;
                new v(8, (short)(this.g << 4), (short)(this.o << 4), ((cq)this).a, 17, false, this, this.a(), 2, 1);
                break;
            }
            case 5: {
                if (n2 <= 3 || n2 % 2 != 0) break;
                new v(13, ((er)((ak)this).a).h, ((er)((ak)this).a).i, ((cq)this).a, 15, true, this, this.a(), 0, 6);
                break;
            }
            case 6: {
                if (n2 != 7) break;
                new v(9, (short)(((er)this).h + 8), (short)(this.t + 4 << 4), ((cq)this).a, 14, true, this, this.a(), 0, 15);
            }
        }
        return n2 == this.d[((ak)this).a];
    }

    protected final void b() {
        ar[] arArray = cq.a();
        switch (((ak)this).a) {
            case 0: 
            case 1: {
                int n2 = (ar.a.nextInt() & 0xFF) % (this.ag[1] - this.ag[0] + 1) + this.ag[0];
                int n3 = (ar.a.nextInt() & 0xFF) % (this.ag[3] - this.ag[2] + 1) + this.ag[2];
                if (g.a(n2, n3)) break;
                this.a((byte)n2, (byte)n3, true);
                return;
            }
            case 2: {
                for (int i2 = 0; i2 < 2; ++i2) {
                    if (arArray[i2] == null) continue;
                    ar ar2 = arArray[i2];
                    be be2 = this;
                    if (!(ar2.s >= be2.s + be2.af[0] && ar2.s <= be2.s + be2.af[1] && ar2.t >= be2.t + be2.af[2] && ar2.t <= be2.t + be2.af[3])) continue;
                    this.b(arArray[i2], (int)this.a(), (byte)2);
                }
                return;
            }
            case 4: {
                for (int i3 = 0; i3 < 2; ++i3) {
                    if (arArray[i3] == null || this.g != arArray[i3].s || this.o != arArray[i3].t) continue;
                    this.b(arArray[i3], (int)this.a(), (byte)2);
                }
                g g2 = ed.a;
                for (int n4 = 1; n4 <= 4; n4 = (int)((byte)(n4 + 1))) {
                    er er2 = g2.a((int)((byte)(this.g + rpg.d.U[n4])), (int)((byte)(this.o + rpg.d.V[n4])));
                    if (er2 == null || !(er2 instanceof dh)) continue;
                    ((dh)er2).a((byte)6);
                }
                break;
            }
        }
    }

    protected final void m() {
        ed.a.d(this);
        this.b(this.ab);
        a[0].m();
        a[1].m();
        a = null;
    }

    public static final void a(bs bs2) {
        if (a == null) {
            a = new bs[2];
        }
        be.a[be.a[0] == null ? 0 : 1] = bs2;
        if (a[0] != null && a[1] != null && be.a[0].s > be.a[1].s) {
            be.a[1] = a[0];
            be.a[0] = bs2;
        }
    }

    private final void a(byte by2, byte by3, boolean bl2) {
        ar[] arArray = cq.a();
        for (int i2 = 0; i2 < 2; ++i2) {
            if (arArray[i2] == null || arArray[i2].s != by2 || arArray[i2].t != by3) continue;
            arArray[i2].b((byte)2);
        }
        new dh((short)(by2 << 4), (short)(by3 << 4), bl2);
    }
}

