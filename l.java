/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class l
extends ar {
    protected boolean a;
    protected short a;
    protected int a = 0;

    public l(short s2, short s3, byte by2, byte by3) {
        super(s2, s3, (byte)8, by3);
    }

    protected void h() {
    }

    protected void i() {
        this.a(0);
        this.b.removeAllElements();
        ((ar)this).a.removeAllElements();
        if (this.a > 0) {
            this.a = 0;
        }
    }

    protected final void a(boolean bl2) {
        byte by2;
        if (this.a != 0) {
            return;
        }
        if ((ar.a.nextInt() & 0xFF) % 6 == 0) {
            this.a((byte)((ar.a.nextInt() & 0xFF) % 4 + 1), 0);
            return;
        }
        int n2 = 0;
        while (!ed.a.a(this, by2 = (byte)((ar.a.nextInt() & 0xFF) % 4 + 1)) && ++n2 < 5) {
        }
        this.a(by2, (ar.a.nextInt() & 0xF) % 2 + (bl2 ? 1 + this.u : 1));
    }

    protected final void a(byte by2, int n2) {
        if (this.f > 0) {
            this.a = (short)(16 / this.f * n2);
        }
        this.c(by2);
        if (n2 > 0) {
            this.a((byte)2);
        }
    }

    protected void a(int n2) {
        this.a = (short)n2;
        this.a((byte)1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final boolean a(er er2, byte by2) {
        byte by3;
        byte by4 = this.a(er2);
        byte by5 = this.b(er2);
        byte by6 = by4;
        if (er2.s > this.s) {
            by6 = 0 - by4;
        }
        byte by7 = by5;
        if (er2.t > this.t) {
            by7 = 0 - by5;
        }
        byte by8 = 0;
        byte by9 = 0;
        if (by7 != 0) {
            byte by10 = by8 = by7 > 0 ? (byte)1 : 2;
        }
        if (by6 != 0) {
            by9 = by6 > 0 ? (byte)3 : 4;
        }
        by6 = 0;
        if (by4 < by5) {
            by7 = by8;
            by3 = by9;
        } else {
            by7 = by9;
            by3 = by8;
        }
        g g2 = ed.a;
        if (by4 + by5 <= by2) {
            if (by2 > 1 && by4 != by5 && by4 * by5 != 0) {
                if (g2.a(this, by3)) {
                    this.a(by3, 1);
                    return true;
                }
                if (!g2.a(this, by7)) return false;
                this.a(by7, 1);
                return true;
            }
            this.c(by7);
            if (by4 != by5) return false;
            this.d = (byte)((by8 << 1) + by9);
            return false;
        }
        if (this.a != 0) return false;
        by8 = 0;
        by9 = g2.a(this, this.c) ? 1 : 0;
        if ((this.c == by7 || this.c == by3) && this.c != 0 && by9 != 0) {
            by8 = 1;
            by6 = this.c;
        } else if (by3 != 0 && rpg.d.aa[this.c] != by3 && g2.a(this, by3)) {
            by8 = 1;
            by6 = by3;
        } else if (by7 != 0 && rpg.d.aa[this.c] != by7 && g2.a(this, by7)) {
            by8 = 1;
            by6 = by7;
        } else {
            if (this.c(by7)) {
                this.a = (short)(16 / this.f << 1);
                return true;
            }
            if (this.c(by3)) {
                this.a = (short)(16 / this.f << 1);
                return true;
            }
        }
        if (by8 != 0) {
            if (this instanceof bu && ((bu)this).a()) {
                this.a(by6, by6 == 3 || by6 == 4 ? by4 - (by2 - 1) : by5 - (by2 - 1));
                return by8 != 0;
            } else {
                this.a(by6, 1);
            }
            return by8 != 0;
        } else {
            this.a(true);
        }
        return by8 != 0;
    }

    protected final void j() {
        if (this.a > 0) {
            this.w();
        }
        this.d();
    }

    protected void k() {
        this.a(false);
    }

    public final void b(int n2) {
        this.a = n2;
    }

    protected boolean b() {
        return this.b == 7 || this.b == 6;
    }

    protected void a(int n2, int n3, boolean bl2) {
        if (this.b()) {
            return;
        }
        dd dd2 = rpg.a.a;
        if (this.u == 1) {
            dd2.a(rpg.e.e[bl2 ? 1 : 0], n2, n3 + 6, 33);
            return;
        }
        dd2.a(rpg.e.e[bl2 ? 1 : 0], n2 - 2, n3 + 6, 33);
        dd2.a(rpg.e.e[bl2 ? 1 : 0], n2 + 2, n3 + 6, 33);
    }
}

