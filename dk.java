/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
class dk
extends ak {
    public static byte g;
    protected static ak[] a;

    protected dk(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[by2].a);
        this.b = rpg.e.a(ak.a, 8);
        this.c = rpg.e.a(ak.a, 9);
        g = by2;
        this.b = -1;
        if (a == null) {
            a = new ak[3];
        }
        this.c((byte)1);
    }

    public static final void a(ak ak2, byte by2) {
        if (a == null) {
            a = new di[3];
        }
        dk.a[by2] = ak2;
    }

    protected void a() {
        switch (((ar)this).b) {
            case 3: {
                this.h = (byte)14;
                break;
            }
            case 6: {
                this.h = (byte)7;
                break;
            }
            default: {
                this.h = 0;
            }
        }
        ((cq)this).g = ((cq)this).a.a(this.h);
    }

    protected final boolean a() {
        if (!(a[0] != null && !a[0].b() || a[1] != null && !a[1].b() || a[2] != null && !a[2].b() || ((cq)this).g)) {
            this.i = 0;
            this.a((byte)6);
            return true;
        }
        return false;
    }

    protected final void k() {
        if (!this.a() && ((l)this).a <= 0 && !((cq)this).g) {
            this.z();
            switch (((ak)this).a) {
                case 0: 
                case 1: 
                case 2: {
                    if (a[((ak)this).a] == null) break;
                    ((di)a[((ak)this).a]).z();
                    return;
                }
                case 3: {
                    for (int i2 = 0; i2 < 3; ++i2) {
                        if (a[i2] == null) continue;
                        ((di)a[i2]).A();
                    }
                    this.a((byte)3);
                }
            }
        }
    }

    private void z() {
        block3: while (true) {
            this.b = (this.b + 1) % this.b.length;
            ((ak)this).a = this.b[this.b];
            ((l)this).a = this.c[((ak)this).a];
            switch (((ak)this).a) {
                case 0: 
                case 1: 
                case 2: {
                    if (a[((ak)this).a] != null && a[((ak)this).a].c() > 0 && !dk.a[((ak)this).a].h) break block3;
                    continue block3;
                }
            }
            break;
        }
    }

    protected boolean a(int n2) {
        if (((ak)this).a == 3) {
            switch (n2) {
                case 10: {
                    g.a(1);
                    break;
                }
                case 11: {
                    ed.a.c(2, 2);
                    new v(0, ((er)this).h, (short)(((er)this).i + 112), ((cq)this).a, 22, false, null, 0, 0, 0);
                    break;
                }
                case 12: {
                    ed.a.c(2, 1);
                    break;
                }
                case 13: {
                    ed.a.b(2, 3);
                    break;
                }
                case 14: {
                    ed.a.c(2, 4);
                }
            }
            return n2 == 11;
        }
        return false;
    }

    protected void b() {
        ar[] arArray = cq.a();
        for (int i2 = 0; i2 < 2; ++i2) {
            if (arArray[i2] == null || arArray[i2].t > this.t + 7) continue;
            this.b(arArray[i2], (int)this.a(), (byte)2);
            if (!arArray[i2].g()) continue;
            arArray[i2].b((byte)2);
        }
    }

    protected final void m() {
        a[0].m();
        a[1].m();
        a[2].m();
        ed.a.e(this);
        ed.a.e(a[0]);
        ed.a.e(a[1]);
        ed.a.e(a[2]);
        a = null;
    }

    static {
        a = null;
    }
}

