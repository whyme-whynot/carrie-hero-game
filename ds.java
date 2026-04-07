/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class ds
extends q {
    private bt a;
    private ba a = null;
    private byte f;
    private boolean e;
    private byte g;

    public ds(o o2, byte by2) {
        super(o2, (byte)28, (byte)4, (byte)7);
        switch (by2) {
            case 0: {
                this.a = ed.a();
                break;
            }
            case 2: {
                this.a = ed.b();
                break;
            }
            case 1: {
                this.a = ed.c();
            }
        }
        this.g = this.f = by2;
        this.e = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.c();
            return true;
        }
        if (this.e) {
            if (n3 == 50 || n2 == 1) {
                this.g = (byte)((this.g + 2) % 3);
            } else if (n3 == 56 || n2 == 6) {
                this.g = (byte)((this.g + 1) % 3);
            } else {
                if (n3 == 54 || n2 == 5 || o.f(n2, n3)) {
                    ((o)this).a = 0;
                    this.e = false;
                    return true;
                }
                return true;
            }
            ((o)this).a.b = new ds(((o)this).a, this.g);
            return true;
        }
        if (o.f(n2, n3)) {
            this.a = this.a.a(((o)this).a);
            if (this.a == null) {
                return true;
            }
            if (this.a.a()) {
                this.b = new ee((o)this, bh.a.a(43, 44, 42, 25));
            } else if (this.a.b() && !this.a.c() && em.a(this.a)) {
                this.b = new ee((o)this, bh.a.a(65, 42, 25));
            } else if (ds.a(this.a)) {
                this.b = new ee((o)this, bh.a.a(41, 42, 25));
            } else if (this.a.d()) {
                this.b = new ee((o)this, bh.a.a(42, 25));
            } else {
                this.a(this.a);
            }
            return true;
        }
        if ((n3 == 52 || n2 == 2) && ((o)this).a % 7 == 0) {
            this.e = true;
            return true;
        }
        if (this.d(n2, n3)) {
            return true;
        }
        this.e(n2, n3);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 6) {
            ds ds2 = this;
            if (ds2.a.a()) {
                switch (by3) {
                    case 0: 
                    case 1: {
                        ed.a(by3 == 0, ds2.a.b);
                        return;
                    }
                    case 2: {
                        ds2.a();
                        return;
                    }
                    case 3: {
                        ds2.a(ds2.a);
                    }
                }
                return;
            }
            if (ds2.a.b() && !ds2.a.c() && em.a(ds2.a)) {
                if (by3 == 0) {
                    ds2.b = new em(ds2);
                    return;
                }
                if (by3 == 1) {
                    ds2.a();
                    return;
                }
                if (by3 != 2) return;
                ds2.a(ds2.a);
                return;
            }
            if (ds.a(ds2.a)) {
                if (by3 == 0) {
                    if (ed.a.d) {
                        ds2.b = new cf((o)ds2, bh.a.a(48), 5, true);
                        return;
                    }
                    ds2.a(bh.a.a(45));
                    return;
                }
                if (by3 == 1) {
                    ds2.a();
                    return;
                }
                if (by3 != 2) return;
                ds2.a(ds2.a);
                return;
            }
            if (!ds2.a.d()) return;
            if (by3 == 0) {
                ds2.a();
                return;
            }
            if (by3 != 1) return;
            ds2.a(ds2.a);
            return;
        }
        if (by2 == 4 && by3 == 0) {
            this.a.a(((o)this).a);
            ce.d = true;
            return;
        }
        if (by2 != 5) return;
        if (by3 != 0) return;
        this.a.a((int)((o)this).a, 1);
        ed.a((byte)7, (byte)2);
    }

    private void a() {
        if (this.a.c()) {
            this.a(bh.a.a(47));
            return;
        }
        this.b = new cf((o)this, bh.a.a(46), 4, true, true);
    }

    protected final void a(dd dd2) {
        this.a(dd2, false, true, true, false);
        this.a(dd2, this.f, this.e, 3, true);
        this.a(dd2, this.a, this.f, this.e, (byte)7, (byte)4, ed.e);
    }

    private static boolean a(ba ba2) {
        return ba2.a == 20 && ba2.b == 1;
    }
}

