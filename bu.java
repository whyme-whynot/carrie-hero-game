/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bu
extends l {
    private static final byte[] a = new byte[]{2, 3, 4, 1};
    byte a;
    byte g;
    private byte h;
    private byte i;
    private byte j;
    private byte k;

    public bu(short s2, short s3, byte by2, byte by3) {
        super(s2, s3, (byte)8, (byte)8);
        this.g = by2;
        this.a = by3;
        this.b = 1;
        this.i = 0;
        this.c = (byte)2;
        this.h = 0;
        ((l)this).a = 0;
        this.d(as.a[this.a]);
        if (this.f <= 0) {
            this.b(-1);
        }
        this.j = this.s;
        this.k = this.t;
        for (s2 = 0; s2 < 4; s2 = (short)((byte)(s2 + 1))) {
            if (!this.d(a[s2])) continue;
            this.c(a[s2]);
            return;
        }
    }

    private boolean d(byte by2) {
        return (as.b[this.a] & 1 << by2) != 0;
    }

    public final void e(byte by2) {
        if (this.d(by2)) {
            this.c(by2);
            return;
        }
        if (by2 != 1 && this.d((byte)2)) {
            this.c((byte)2);
        }
    }

    public final void b(int n2, int n3) {
        if ((n2 = n2 + ((er)this).h + this.q) + 16 < 0 || n2 > ce.g + 16) {
            ((l)this).a = false;
            return;
        }
        if ((n3 = n3 + ((er)this).i + this.r) + 16 < 0 || n3 > ce.h + 16) {
            ((l)this).a = false;
            return;
        }
        ((l)this).a = true;
        if (!this.m) {
            return;
        }
        this.a(n2, n3, false);
        this.d = as.a[this.a].a(this.i, this.c, this.d, n2, n3);
        this.d(n2, n3);
    }

    protected final boolean b() {
        return false;
    }

    final void c() {
        super.c();
        ++this.d;
        bu bu2 = this;
        if (bu2.m) {
            int n2;
            int n3 = n2 = !((er)bu2).k && !bu2.l ? 1 : 0;
            if (((l)bu2).a || bu2.b == 2 || bu2.a()) {
                switch (bu2.b) {
                    case 2: {
                        if (((l)bu2).a == 0 && n2 != 0) {
                            if (bu2.a() && bu2.c()) {
                                n2 = bu2.d;
                                bu2.a(ed.a, (byte)1);
                                if (bu2.b == 2) {
                                    bu2.j();
                                    bu2.d = n2;
                                    break;
                                }
                                bu2.a(16);
                                break;
                            }
                            bu2.a(16);
                            break;
                        }
                        bu2.j();
                        break;
                    }
                    case 0: 
                    case 1: {
                        if (((l)bu2).a != 0 || n2 == 0) break;
                        bu2.k();
                    }
                }
            }
        }
        this.d((int)as.a[this.a].a(this.i));
        if (((l)this).a > 0) {
            ((l)this).a = (short)(((l)this).a - 1);
        }
    }

    protected final void h() {
        this.a(16);
    }

    public final void f(byte by2) {
        this.h = by2;
    }

    public final byte b() {
        if (this.b == 1) {
            return this.h;
        }
        return -1;
    }

    protected final boolean e() {
        if (ed.d == 4) {
            return false;
        }
        return super.e();
    }

    protected final void u() {
        if (this.g != 1 && this.g != 47) {
            super.u();
        }
    }

    protected final void v() {
        if (this.g != 1 && this.g != 47) {
            super.v();
        }
    }

    protected final boolean a() {
        if (ed.d == 4) {
            return false;
        }
        return this.g == 1 || this.g == 47;
    }

    protected final void a(int n2) {
        ((l)this).a = this.a() ? (short)0 : (short)n2;
        this.a((byte)1);
        this.d = 0;
    }

    private boolean c() {
        int n2 = this.a((er)ed.a);
        return n2 > 2 || !((er)ed.a).k && !((er)ed.a).l;
    }

    protected final void k() {
        if (((l)this).a == 0) {
            if (this.a()) {
                if (this.c()) {
                    this.a(ed.a, (byte)1);
                    return;
                }
            } else if (this.m && ed.d == 3) {
                if (this.s == this.j && this.t == this.k) {
                    byte by2 = as.b[this.a];
                    byte by3 = this.c;
                    if (by2 == 30) {
                        by3 = (byte)((ar.a.nextInt() & 0xFF) % 4 + 1);
                    } else if (by2 == 6) {
                        by3 = (byte)((ar.a.nextInt() & 0xFF) % 2 + 1);
                    } else if (by2 == 24) {
                        by3 = (byte)((ar.a.nextInt() & 0xFF) % 2 + 3);
                    }
                    this.a(by3, (ar.a.nextInt() & 0xFF) % 3);
                    return;
                }
                if (this.s != this.j) {
                    byte by4 = this.s > this.j ? (byte)3 : 4;
                    this.a(by4, Math.abs(this.s - this.j));
                    return;
                }
                if (this.t != this.k) {
                    byte by5 = this.t > this.k ? (byte)1 : 2;
                    this.a(by5, Math.abs(this.t - this.k));
                }
            }
        }
    }

    public final void a(byte by2) {
        if (by2 == 2 && this.f == 0) {
            this.d((byte)8);
        } else if (by2 == 1) {
            this.d(as.a[this.a]);
        }
        super.a(by2);
        this.i = this.b == 2 ? (byte)1 : 0;
    }

    final byte a(int n2) {
        return as.a[this.a].a((byte)n2);
    }

    public final void g(byte by2) {
        this.a((byte)99);
        this.i = by2;
    }
}

