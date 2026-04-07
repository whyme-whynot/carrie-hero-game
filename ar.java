/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import java.util.Vector;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ar
extends er {
    protected Vector a;
    protected Vector b;
    protected byte b;
    protected byte c;
    protected byte d;
    protected byte e;
    protected int d;
    protected byte f = (byte)8;
    protected int e = -1;
    protected static Random a = new Random();

    public ar(short s2, short s3, byte by2, byte by3) {
        super(s2, s3, by2, by3);
        ar ar2 = this;
        this.b = 1;
        ar2.d = 0;
        ar2.d = ar2.c;
        ar2.e = -1;
        ar2.s();
    }

    final void r() {
        this.a = new Vector(3);
    }

    void s() {
        this.r();
        this.b = new Vector(3);
    }

    void a(byte by2) {
        this.b = by2;
        this.d = -1;
    }

    final void c(byte by2) {
        this.c = this.d = by2;
    }

    final void d(int n2) {
        if (this.d >= n2) {
            this.d = 0;
        }
    }

    final void a(bc bc2) {
        int n2 = bc2.a;
        ar ar2 = this;
        if (bc.a((byte)n2)) {
            for (int i2 = n2 = ar2.a.size() - 1; i2 >= 0; --i2) {
                bc bc3 = (bc)ar2.a.elementAt(i2);
                if (!bc.a(bc3.a)) continue;
                bc3.a = true;
            }
        }
        this.a.addElement(bc2);
    }

    void b(byte by2, int n2) {
        if (this.b(by2)) {
            this.b.addElement(new aq(by2, n2));
        }
    }

    void a(byte by2, byte by3, int n2) {
        if (this.b(by2)) {
            this.b.addElement(new dj(by2, by3, n2));
        }
    }

    boolean a(byte by2) {
        if (this.b(by2)) {
            this.b.addElement(new cg(by2));
            return true;
        }
        return false;
    }

    boolean a(byte by2, int n2) {
        if (this.b(by2)) {
            this.b.addElement(new cg(by2, n2));
            return true;
        }
        return false;
    }

    final boolean b(byte by2) {
        for (int i2 = this.b.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.b.elementAt(i2);
            if (bc2.a != by2) continue;
            return false;
        }
        return true;
    }

    protected final void t() {
        for (int i2 = this.b.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.b.elementAt(i2);
            if (bc2.a) {
                this.c(bc2);
                this.b.removeElementAt(i2);
                continue;
            }
            this.b(bc2);
        }
    }

    protected void b(bc bc2) {
    }

    protected void c(bc bc2) {
    }

    void c() {
        if (this.e > 0) {
            --this.e;
        }
        this.x();
    }

    final boolean d() {
        if (this.b == 2 || this.b == 5) {
            if (!this.e()) {
                this.e(this.f);
                return true;
            }
            this.h();
        }
        return false;
    }

    protected boolean e() {
        if (this.k || this.l) {
            return false;
        }
        if (!ed.a.a(this, this.c)) {
            this.a((byte)1);
            return true;
        }
        return false;
    }

    protected final void e(int n2) {
        this.v();
        this.h = (short)(this.h + rpg.d.U[this.c] * n2);
        this.i = (short)(this.i + rpg.d.V[this.c] * n2);
        this.E();
        this.u();
    }

    abstract void h();

    protected void u() {
        g g2 = ed.a;
        for (byte by2 = 0; by2 < this.u; by2 = (byte)(by2 + 1)) {
            g2.a[this.t][this.s + by2] = this;
            if (this.l) {
                g2.a[this.t + 1][this.s + by2] = this;
                continue;
            }
            if (!this.k) continue;
            g2.a[this.t][this.s + 1 + by2] = this;
        }
    }

    protected void v() {
        g g2 = ed.a;
        for (byte by2 = 0; by2 < this.u; by2 = (byte)(by2 + 1)) {
            g2.a[this.t][this.s + by2] = null;
            if (this.l) {
                g2.a[this.t + 1][this.s + by2] = null;
                continue;
            }
            if (!this.k) continue;
            g2.a[this.t][this.s + 1 + by2] = null;
        }
    }

    protected final void d(int n2, int n3) {
        for (int i2 = this.a.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.a.elementAt(i2);
            bc2.a(n2, n3, true);
            if (!bc2.a) continue;
            this.a.removeElementAt(i2);
        }
    }

    protected final void b(int n2, int n3, boolean bl2) {
        for (int i2 = this.b.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.b.elementAt(i2);
            bc2.a(n2, n3, bl2);
        }
    }

    protected final er a(byte by2, er er2) {
        int n2;
        int n3 = this.t + rpg.d.V[by2];
        if (n3 < 0 || n3 >= g.d) {
            return null;
        }
        g g2 = ed.a;
        for (int i2 = 0; i2 < this.u && (n2 = this.s + rpg.d.U[by2] + i2) >= 0 && n2 < g.c; ++i2) {
            er er3 = g2.a[n3][n2];
            if (er3 == this || er3 == null || er2 != null && (er2 == null || er3 != er2)) continue;
            return er3;
        }
        return null;
    }

    protected final boolean f() {
        return this.c(this.c);
    }

    protected final boolean c(byte by2) {
        int n2 = this.s + rpg.d.U[by2];
        byte by3 = this.t + rpg.d.V[by2];
        if (n2 >= g.c || by3 >= g.d || n2 < 0 || by3 < 0) {
            return false;
        }
        if (!ed.a.d(n2, by3)) {
            return false;
        }
        g g2 = ed.a;
        by3 = rpg.d.Y[by2];
        byte by4 = rpg.d.Z[by2];
        byte by5 = rpg.d.W[by2];
        byte by6 = rpg.d.X[by2];
        if (g2.a(this, by4) && g2.a(this, by6)) {
            this.e = by2;
            this.a((byte)2);
            this.c(by4);
            return true;
        }
        if (g2.a(this, by3) && g2.a(this, by5)) {
            this.e = by2;
            this.a((byte)2);
            this.c(by3);
            return true;
        }
        return false;
    }

    protected final void w() {
        if (this.e != 0 && !this.k && !this.l) {
            this.c(this.e);
            this.e = 0;
        }
    }

    protected void b(byte by2) {
        if (ed.a.a(this, by2)) {
            this.v();
            this.h = (short)(this.h + (rpg.d.U[by2] << 4));
            this.i = (short)(this.i + (rpg.d.V[by2] << 4));
            this.E();
            this.u();
        }
    }

    public boolean a(ar ar2) {
        return true;
    }

    public int b(byte by2) {
        return 0;
    }

    public int a() {
        return 0;
    }

    public byte a() {
        return 1;
    }

    public int a(byte by2) {
        return 0;
    }

    public int b() {
        return 0;
    }

    boolean a(ar ar2, int n2, byte by2) {
        return false;
    }

    boolean a(ek ek2, byte by2, int n2, boolean bl2, byte by3, byte by4, boolean bl3, boolean bl4, boolean bl5) {
        return false;
    }

    protected final void d(byte by2) {
        this.f = by2;
    }

    protected final cq a(byte by2) {
        er er2 = this.a(by2, null);
        if (er2 != null && er2 instanceof cq && !(er2 instanceof h)) {
            return (cq)er2;
        }
        return null;
    }

    protected final void f(int n2) {
        if (this.e > 0) {
            return;
        }
        this.e = n2;
        byte by2 = (byte)(this.f >> 1);
        ar ar2 = this;
        this.f = by2;
    }

    protected void x() {
        if (this.e == 0 && !this.k && !this.l) {
            this.e = -1;
            byte by2 = (byte)(this.f << 1);
            ar ar2 = this;
            this.f = by2;
        }
    }

    protected void a(ar ar2, int n2, byte by2, byte by3) {
    }

    public boolean g() {
        return true;
    }

    public boolean h() {
        return false;
    }

    public void c(int n2, int n3) {
    }

    public void g(int n2) {
    }

    protected final boolean i() {
        int n2;
        int n3 = 0;
        for (int i2 = n2 = this.b.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.b.elementAt(i2);
            if (bc2 == null) continue;
            bc2.a = true;
            this.c(bc2);
            this.b.removeElementAt(i2);
            ++n3;
        }
        return n3 > 0;
    }

    protected final Vector a(byte by2) {
        int n2;
        int n3;
        int n4;
        Vector<er> vector = new Vector<er>(4);
        g g2 = ed.a;
        int n5 = this.s - 4;
        if (n5 < 0) {
            n5 = 0;
        }
        if ((n4 = this.t - 4) < 0) {
            n4 = 0;
        }
        if ((n3 = this.s + 4 + 1) > g2.a[0].length) {
            n3 = g2.a[0].length;
        }
        if ((n2 = this.t + 4) > g2.a.length) {
            n2 = g2.a.length;
        }
        while (n4 < n2) {
            for (int i2 = n5; i2 < n3; ++i2) {
                if (g2.a[n4][i2] == null || g2.a[n4][i2] == this || !(g2.a[n4][i2] instanceof ar)) continue;
                vector.addElement(g2.a[n4][i2]);
            }
            ++n4;
        }
        return vector;
    }
}

