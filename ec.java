/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class ec
extends m {
    private byte f = 0;

    public ec(o o2) {
        super(o2, (byte)4);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (this.f != 0) {
            return true;
        }
        if (o.g(n2, n3)) {
            if (this.b != null) {
                this.c();
            } else if (bh.f) {
                ed.a((byte)7, (byte)0);
            } else {
                this.a.a = (byte)9;
                this.a.c();
            }
            return true;
        }
        if (o.f(n2, n3)) {
            return this.a();
        }
        this.c(n2, n3);
        return true;
    }

    protected final boolean a() {
        switch (this.a) {
            case 0: {
                if (ed.a.e) {
                    this.b = new cf((o)this, bh.a.a(18), 3, true, true);
                    break;
                }
                this.b = new cd((o)this, bh.a.a(61), 20);
                break;
            }
            case 1: {
                o.c = true;
                this.b = new bn((o)this, true);
                break;
            }
            case 2: {
                o.c = true;
                this.b = new s((o)this, true);
                break;
            }
            case 3: {
                byte[] byArray = rpg.e.a.a(31);
                ec ec2 = this;
                this.b = new cf((o)ec2, byArray, 3, false, true);
                break;
            }
            default: {
                return false;
            }
        }
        this.a = true;
        return true;
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 3) {
            if (by3 == 0) {
                if (this.a == 3) {
                    ed.a((byte)7, (byte)1);
                    ed.j = false;
                    return;
                }
                this.f = (byte)2;
                this.b = new cd((o)this, bh.a.a(17), '\u0000');
                return;
            }
            if (bh.f) {
                ed.a((byte)7, (byte)0);
                return;
            }
        } else if (by2 == 20 && bh.f) {
            ed.a((byte)7, (byte)0);
        }
    }

    protected final void a(dd dd2) {
        if (this.f == 2) {
            this.f = 1;
            this.d();
        } else if (this.f == 1) {
            this.f = 0;
            try {
                ed.k();
                this.c();
                if (bh.f) {
                    ed.a((byte)7, (byte)0);
                } else {
                    this.b = new cd((o)this, bh.a.a(16), '\u0000');
                }
            }
            catch (Exception exception) {}
        }
        if (bh.f) {
            return;
        }
        this.a(dd2, false, true, true, false);
        this.a(dd2, 49, 150, false);
    }
}

