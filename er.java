/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class er
implements d {
    protected short h;
    protected short i;
    protected byte q;
    protected byte r;
    protected byte s;
    protected byte t;
    boolean k;
    boolean l;
    byte u = 1;
    boolean m = true;
    public er a;
    public er b;
    boolean n = false;

    public abstract void b(int var1, int var2);

    er(short s2, short s3, byte by2, byte by3) {
        this.a(s2, s3);
        this.q = by2;
        this.r = by3;
        this.E();
        s3 = 1;
        er er2 = this;
        this.m = s3;
    }

    protected final void E() {
        this.s = (byte)(this.h >> 4);
        this.t = (byte)(this.i >> 4);
        this.k = (this.h & 0xF) != 0;
        this.l = (this.i & 0xF) != 0;
    }

    final void a(short s2, short s3) {
        this.h = s2;
        this.i = s3;
    }

    public final void d(boolean bl2) {
        this.m = bl2;
    }

    final er a(byte by2, byte by3, byte by4) {
        return er.a(this.s, this.t, by2, by3, by4);
    }

    public static er a(byte by2, byte by3, byte by4, byte by5, byte by6) {
        g g2 = ed.a;
        by2 = (byte)(by2 + d.U[by4]);
        by3 = (byte)(by3 + d.V[by4]);
        switch (by5) {
            case 1: {
                int n2 = by3 - by6;
                by3 = (byte)n2;
                if (n2 >= 0) break;
                return null;
            }
            case 2: {
                int n3 = by3 + by6;
                by3 = (byte)n3;
                if (n3 < g.d) break;
                return null;
            }
            case 3: {
                int n4 = by2 - by6;
                by2 = (byte)n4;
                if (n4 >= 0) break;
                return null;
            }
            case 4: {
                int n5 = by2 + by6;
                by2 = (byte)n5;
                if (n5 < g.c) break;
                return null;
            }
            default: {
                if (by6 > 0) {
                    return null;
                }
                by2 = (byte)(by2 + d.U[by5]);
                by3 = (byte)(by3 + d.V[by5]);
            }
            case 0: {
                if (by2 >= 0 && by3 >= 0 && by2 < g.c && by3 < g.d) break;
                return null;
            }
        }
        return g2.a[by3][by2];
    }

    protected final byte a(er er2) {
        int n2 = this.b(er2);
        int n3 = er2.b(this);
        return (byte)Math.min(n2, n3);
    }

    private int b(er er2) {
        int n2 = Math.abs(er2.s - this.s);
        int n3 = Math.abs(er2.s - (this.s + this.u - 1));
        return Math.min(n2, n3);
    }

    protected final byte b(er er2) {
        int n2 = er2.t - this.t;
        return (byte)Math.abs(n2);
    }

    protected final int a(er er2) {
        return this.a(er2) + this.b(er2);
    }
}

