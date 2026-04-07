/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import rpg.c;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class cq
extends l
implements ev {
    public short c;
    protected eq a;
    protected t a;
    protected byte h;
    protected int g;
    private static Vector c = new Vector();
    private short b;
    protected ar a;
    protected byte i;
    private byte a;
    protected byte j;
    protected byte k;
    protected byte l = 0;
    protected byte m = 0;
    private short j = this.s;
    private short k = this.t;
    protected byte n;
    protected int h;
    protected int i;
    protected short d;
    protected short e;
    protected short f;
    protected short g;
    protected boolean g;
    private boolean b;
    protected boolean h = false;
    protected boolean i = false;
    private int b = 0;
    private byte g = 0;
    private int c = 0;
    private byte[] a = null;

    public static final void a(short s2, short s3, byte by2, byte by3) {
        short s4 = by2;
        by2 = (byte)s4;
        if (s4 < 0) {
            by2 = (byte)(by2 + 256);
        }
        switch (by2) {
            case 100: 
            case 123: {
                da.a = by3;
                da.b = by2;
                return;
            }
            case 99: 
            case 122: {
                new x(s2, s3, (short)by2, by3);
                return;
            }
            case 101: 
            case 124: {
                new dk(149, 52, (short)by2, by3);
                return;
            }
            case 102: 
            case 125: {
                new di(100, 85, (short)by2, by3);
                return;
            }
            case 103: 
            case 126: {
                new di(148, 70, (short)by2, by3);
                return;
            }
            case 104: 
            case 127: {
                new di(198, 81, (short)by2, by3);
                return;
            }
            case 105: 
            case 128: {
                new at(1, 1, (short)by2, by3);
                return;
            }
            case 106: 
            case 129: {
                new ck(168, 56, (short)by2, by3);
                return;
            }
            case 107: 
            case 130: {
                new ck(216, 72, (short)by2, by3);
                return;
            }
            case 108: 
            case 131: {
                new ck(248, 120, (short)by2, by3);
                return;
            }
            case 119: {
                new be(135, 100, (short)by2, by3);
                return;
            }
            case 120: {
                new bs(s2, s3, (short)by2, by3);
                return;
            }
            case 121: {
                dh.a = by3;
                dh.b = by2;
                return;
            }
            case 109: 
            case 111: 
            case 113: {
                new aw(s2, s3, (short)by2, by3);
                return;
            }
            case 110: 
            case 112: 
            case 114: {
                new dq(s2, s3, (short)by2, by3);
                return;
            }
            case 115: {
                new bm(s2, s3, (short)by2, by3);
                return;
            }
            case 116: {
                bm.b = by2;
                bm.g = by3;
                return;
            }
            case 117: 
            case 118: {
                new e(s2, s3, (short)by2, by3);
                return;
            }
        }
        if (eq.a[by3].a == 4) {
            new am(s2, s3, (short)by2, by3);
            return;
        }
        if (eq.a[by3].a == 5) {
            new cy(s2, s3, (short)by2, by3);
            return;
        }
        new cq(s2, s3, by2, by3, eq.a[by3].a, false);
    }

    protected cq(short s2, short s3) {
        super(s2, s3, (byte)8, (byte)7);
        this.c((byte)2);
    }

    protected cq(short s2, short s3, short s4, byte by2, t t2, boolean bl2) {
        this(s2, s3);
        this.c = s4;
        this.a = eq.a[by2];
        this.a = t2;
        this.i = this.a.j;
        this.a = this.a.g;
        this.j = this.a.c;
        this.k = this.a.b;
        this.u = (byte)(this.a.e + 1);
        this.d(this.a.i);
        if (((ar)this).f <= 0) {
            this.b(-1);
        }
        if (bl2) {
            this.a((byte)0, this.a == null || this.a.d ? (byte)8 : 0);
            this.i();
            return;
        }
        this.b = 0;
        cq.a(this);
    }

    protected void a(byte by2) {
        super.a(by2);
        if (((ar)this).b == 7 && this.c != -1) {
            ed.c(this.c, this.a != null ? this.a.f : (byte)-1);
        } else if (((ar)this).b == 6) {
            this.i();
        }
        this.a();
    }

    protected void i() {
        cq cq2;
        int n2;
        super.i();
        if (this.a != null && this.a.a) {
            n2 = 0;
            cq2 = this;
            ((er)this).m = n2;
        }
        this.p();
        cq2 = this;
        n2 = ed.h > 2 ? 2 : (int)ed.h;
        if (n2 != 0) {
            byte by2 = cq2.n;
            cq2.n = (byte)((n2 + 1) * by2 / 5 + (n2 == 1 ? 40 : 60));
            cq2.d = (short)(cq2.d * cq2.n / by2);
            cq2.e = (short)(cq2.e * cq2.n / by2);
            cq2.i = cq2.h = (cq2.h - 70) * (cq2.n + (n2 == 1 ? 20 : 40)) / by2;
            cq2.f = (short)((cq2.f - 13) * cq2.n / by2 + (n2 == 1 ? 20 : 40));
            cq2.g = (short)((cq2.g - 10) * cq2.n / by2);
        }
        this.q();
        this.a = null;
        this.a = null;
        this.c = 0;
        this.b = false;
        this.h = false;
        this.g = false;
        this.g = 0;
        this.b = 0;
        this.i = false;
    }

    protected void p() {
        this.n = this.a.d;
        short s2 = this.a.d;
        this.h = s2;
        this.i = s2;
        this.d = this.a.b;
        this.e = this.a.c;
        this.f = this.a.e;
        this.g = this.a.f;
    }

    protected void q() {
        int n2 = (ar.a.nextInt() & 0xFF) % 3;
        this.n = (byte)(this.n + n2);
        this.h += n2 * 20;
        this.i = this.h;
        this.f = (short)(this.f + n2 * 3);
    }

    protected int c() {
        return this.i;
    }

    protected int d() {
        return this.h;
    }

    public void b(int n2, int n3) {
        n2 = n2 + ((er)this).h + this.q + (this.u - 1 << 3);
        n3 = n3 + ((er)this).i + this.r + 1;
        if (this.l > 0) {
            this.l = (byte)(this.l - 1);
            n2 += rpg.d.U[this.m] * ev.e[this.l];
            n3 += rpg.d.V[this.m] * ev.e[this.l];
        }
        if (n2 < -16 || n3 < 0 || n2 > ce.g + 16 || n3 > ce.h + 32) {
            this.b(n2, n3 - (this.a != null ? (int)this.a.h : 0), true);
            this.d(n2, n3);
            ((l)this).a = false;
            if (!this.c()) {
                return;
            }
        }
        ((l)this).a = true;
        if (!((er)this).m && !this.c()) {
            return;
        }
        this.a(n2, n3, this.g);
        n3 = this.a(n3);
        this.a(n2, n3);
        this.b(n2, n3, true);
        this.d(n2, n3);
    }

    protected int a(int n2) {
        if (this.g) {
            if (this.c >= this.a.length) {
                cq cq2 = this;
                this.g = false;
                cq2.c = 0;
                cq2.a = null;
                cq2.a();
            } else {
                n2 -= this.a[this.c];
                ++this.c;
            }
        }
        return n2;
    }

    protected boolean c() {
        return false;
    }

    protected void a(int n2, int n3) {
        switch (((ar)this).b) {
            case 6: {
                rpg.e.a.a((byte)0, (byte)1, ((ar)this).d, n2, n3);
                return;
            }
        }
        this.a.a(this.h, ((ar)this).c, ((ar)this).d, n2, n3);
    }

    protected void a() {
        int n2;
        cq cq2;
        if (this.a == null) {
            cq2 = this;
            n2 = 0;
        } else {
            switch (((ar)this).b) {
                case 0: 
                case 1: 
                case 5: {
                    this.h = 0;
                    break;
                }
                case 2: {
                    this.h = 1;
                    break;
                }
                case 3: {
                    this.h = (byte)2;
                    break;
                }
                case 4: {
                    this.h = (byte)3;
                    break;
                }
                case 6: {
                    this.h = 0;
                    break;
                }
                default: {
                    this.g = 0;
                }
            }
            cq2 = this;
            n2 = ((ar)this).b == 6 ? (int)rpg.e.a.a(this.h) : (int)this.a.a(this.h);
        }
        cq2.g = n2;
    }

    void c() {
        super.c();
        ++((ar)this).d;
        this.t();
        this.l();
        if (((ar)this).d < 0) {
            ((ar)this).d = 0;
        }
        this.d(this.g);
        if (((l)this).a > 0) {
            ((l)this).a = (short)(((l)this).a - 1);
        }
        if (((l)this).a > 0) {
            --((l)this).a;
        }
    }

    protected void h() {
        if (((l)this).a > 0 && this.f()) {
            this.d();
            return;
        }
        this.a(this.k + this.g);
    }

    private static void a(cq cq2) {
        cq2.s();
        c.addElement(cq2);
    }

    public static final void B() {
        c.removeAllElements();
    }

    public static final void C() {
        for (int i2 = c.size() - 1; i2 >= 0; --i2) {
            cq cq2 = (cq)c.elementAt(i2);
            if (cq2.b == 0) {
                if (cq2.a((byte)0, cq2.a == null || cq2.a.d ? (byte)8 : 0)) {
                    cq2.i();
                    c.removeElementAt(i2);
                    continue;
                }
                cq2.b = (short)10;
                continue;
            }
            if (cq2.b <= 0) continue;
            cq2.b = (short)(cq2.b - 1);
        }
    }

    protected boolean a(byte by2, byte by3) {
        if (this.a(this.j, this.k, by2, by3)) {
            ed.a.a(this);
            return true;
        }
        return false;
    }

    protected void o() {
        byte by2;
        if (this.c == 0) {
            return;
        }
        byte[] byArray = this.a.b;
        byte by3 = this.a();
        int n2 = Math.abs(ar.a.nextInt()) % 65535;
        if (n2 < 52428) {
            ed.a.a(this.b(), this.t, by3 * 6 + 20 >> 2);
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            by2 = -1;
            byte by4 = -1;
            int n3 = rpg.g.a(byArray, i2 * 6 + 2);
            if (n2 >= n3) continue;
            switch (i2) {
                case 0: 
                case 1: {
                    by4 = (byte)rpg.g.a(ar.a, byArray[i2 * 6], (int)byArray[i2 * 6 + 1]);
                    by2 = (byte)Math.min(by3 / 4, 14);
                    break;
                }
                case 2: {
                    if (by3 <= 13) {
                        by2 = -1;
                        by4 = -1;
                        break;
                    }
                    by4 = (byte)rpg.g.a(ar.a, byArray[i2 * 6], (int)byArray[i2 * 6 + 1]);
                    by2 = (byte)Math.min(by3 / 5 + 13, 28);
                    break;
                }
                case 3: {
                    by4 = byArray[i2 * 6];
                    by2 = byArray[i2 * 6 + 1];
                }
            }
            if (by4 == -1 || by2 == -1) continue;
            ed.a.a(this.b(), this.t, by4, by2);
            return;
        }
        if (n2 < 14500) {
            return;
        }
        if (n2 < 20000) {
            by2 = by3 < 20 ? (byte)2 : 6;
            ed.a.a(this.b(), this.t, (byte)20, by2);
            return;
        }
        if (n2 < 25000 && this.c < 81) {
            by2 = (byte)Math.min(6 * this.c / 40, 11);
            ed.a.a(this.b(), this.t, (byte)16, by2);
            return;
        }
        if (n2 < 35000) {
            int cfr_ignored_0 = n2 - (n2 / 2 << 1);
            by2 = false ? (byte)1 : 0;
            ed.a.a(this.b(), this.t, (byte)20, by2);
            return;
        }
        if (n2 < 36500) {
            by2 = (byte)Math.min(3 * this.c / 10, 27);
            ed.a.a(this.b(), this.t, (byte)18, by2);
            return;
        }
        if (n2 < 38000) {
            byte by5 = (byte)Math.min(this.c / 6, 15);
            by2 = by5;
            if (by5 > by3 / 5) {
                by2 = (byte)Math.min(by3 / 5, 15);
            }
            ed.a.a(this.b(), this.t, (byte)17, by2);
            return;
        }
    }

    private final byte b() {
        if (this.u == 1) {
            return this.s;
        }
        return (byte)(this.s + (ar.a.nextInt() & 1));
    }

    protected void l() {
        boolean bl2;
        boolean bl3 = bl2 = !((er)this).k && !((er)this).l;
        if (((ar)this).b == 6) {
            this.y();
            return;
        }
        if (!((l)this).a && !this.c()) {
            this.a = null;
            return;
        }
        switch (((ar)this).b) {
            case 0: 
            case 1: {
                if (this.h || !bl2 && ((l)this).a != -1) break;
                this.k();
                return;
            }
            case 2: {
                if (((l)this).a != 0 && bl2) {
                    this.a(this.k + this.g);
                    return;
                }
                if (bl2 && this.h) {
                    this.a(this.k + this.g);
                    return;
                }
                if (((l)this).a == 0 && bl2) {
                    this.h();
                    return;
                }
                this.j();
                return;
            }
            case 3: {
                if (this.a(((ar)this).d)) {
                    this.b();
                }
                if (!this.j()) break;
                this.e();
                return;
            }
            case 4: {
                if (!this.j()) break;
                this.a((byte)1);
                return;
            }
            case 8: {
                this.d();
            }
        }
    }

    protected final boolean j() {
        return this.g - ((ar)this).d <= 0;
    }

    protected void k() {
        if (((l)this).a <= 0 && !this.g && ed.d == 3) {
            if (this.a == null || this.a.b == 6 || this.a.b == 7) {
                this.f();
            }
            if (this.a == null) {
                if (((l)this).a == 0) {
                    this.a(false);
                    return;
                }
            } else if (!this.a((er)this.a, this.i)) {
                if (this.a((er)this.a)) {
                    this.a((byte)3);
                    return;
                }
                this.a = null;
            }
        }
    }

    protected void b() {
        switch (this.a.a) {
            case 0: {
                if (this.i == 1) {
                    if (this.a == ed.a || this.a == ed.a) {
                        if (ed.a == this.a(((ar)this).c, ed.a)) {
                            this.b(ed.a, (int)this.a(), ((ar)this).c);
                        }
                        if (ed.a == null || ed.a != this.a(((ar)this).c, ed.a)) break;
                        this.b(ed.a, (int)this.a(), ((ar)this).c);
                        return;
                    }
                    if (this.a != this.a(((ar)this).c, this.a)) break;
                    this.b(this.a, (int)this.a(), ((ar)this).c);
                    return;
                }
                if (this.i <= 1 || !this.a((er)this.a)) break;
                this.b(this.a, (int)this.a(), ((ar)this).c);
                return;
            }
            case 1: {
                new v(3, ((er)this).h, ((er)this).i, this.a, 4, false, this, this.a(), ((ar)this).d, this.i);
                return;
            }
            case 2: {
                int n2 = this.s + rpg.d.U[((ar)this).d];
                int n3 = this.t + rpg.d.V[((ar)this).d];
                if (g.a(n2, n3)) break;
                new v(14, (short)(n2 << 4), (short)(n3 << 4), this.a, 4, false, this, this.a(), ((ar)this).d, this.i);
                return;
            }
            case 3: {
                if (!this.a((er)this.a)) break;
                new v(13, this.a.h, this.a.i, this.a, 4, true, this, this.a(), ((ar)this).d, 1);
            }
        }
    }

    protected void e() {
        this.a = null;
        this.a((int)this.j);
    }

    protected void d() {
    }

    public void g() {
        this.a((byte)7);
        short s2 = this.a.a;
        cq cq2 = this;
        this.b = s2;
        this.o();
        this.n();
        this.m();
        if (this.b > 0) {
            cq.a(this);
        }
    }

    protected void m() {
        this.a = null;
        ed.a.d(this);
    }

    protected final void a(short s2) {
        this.b = s2;
    }

    protected void y() {
        if (this.j()) {
            this.g();
        }
    }

    protected void n() {
        if (this.c >= 81 && this.c <= 97) {
            ed.a.j(100);
            return;
        }
        int n2 = 20 + this.a() - ed.a.a();
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > 30) {
            n2 = 30;
        }
        ed.a.j(18 * this.a() * n2 / 20);
    }

    protected void f() {
        ar ar2 = ed.a;
        if (ar2 != null && this.b(ar2)) {
            this.a = ar2;
            return;
        }
        ar2 = ed.a;
        if (ar2 != null && this.b(ar2)) {
            this.a = ar2;
        }
    }

    protected boolean a(er er2) {
        if (er2 == null) {
            return false;
        }
        if (er2 instanceof ar && ((ar)er2).b == 7) {
            this.a = null;
            return false;
        }
        int n2 = this.a(er2);
        return n2 <= this.i;
    }

    protected final boolean b(er er2) {
        return this.a(er2) <= 5 && this.b(er2) <= 5;
    }

    protected boolean a(int n2) {
        return n2 == this.a;
    }

    public boolean a(ar ar2) {
        int n2;
        if (ed.d != 3) {
            return false;
        }
        int n3 = 90 + this.a() - ar2.a() - ar2.a();
        if (n3 < 15) {
            n3 = 15;
        }
        return (n2 = (ar.a.nextInt() & 0xFF) % 100) < n3;
    }

    protected void a(ar ar2, int n2, byte by2, byte by3) {
        if (ar2 != null && (this.a == null || ar2 instanceof h)) {
            this.a = ar2;
        }
        if (by3 >= 11) {
            this.a(new aq(by3, by2));
        } else {
            this.a(new cg(by3));
        }
        if (n2 <= 0) {
            n2 = 5;
        }
        this.a(new ae(-5, 0, n2));
        this.a(ar2, n2);
        if (!this.a()) {
            this.l = (byte)2;
            this.m = by2;
            if (((ar)this).b == 1 || ((ar)this).b == 0) {
                this.a((byte)4);
            }
        }
    }

    public boolean a(ek ar2, byte by2, int n2, boolean bl2, byte by3, byte by4, boolean bl3, boolean bl4, boolean bl5) {
        boolean bl6;
        if (this.b()) {
            return false;
        }
        ce.a(this, false);
        ((er)this).m = true;
        boolean bl7 = bl6 = n2 == -100;
        if (n2 == -2 || !bl6 && bl4 && !ar2.a(this)) {
            this.D();
            return false;
        }
        if (n2 == -90) {
            this.a(new ae(-3));
            return false;
        }
        if (n2 <= 0) {
            n2 = ar2.c(bl3);
        }
        n2 = cq.a(n2, ar2.b(this.b()));
        if (ar2.f > 0 && ar2.a().a(this)) {
            if (by2 < 4) {
                ek.h = (byte)3;
            }
            this.a(ar2, this.i, by3, by4);
            ar2.q(n2);
            return true;
        }
        if (bl6 || rpg.g.a(0, 99) < ar2.a(this.a(), bl3)) {
            n2 += ar2.a(n2);
            if (by4 == 2 || by4 == 4) {
                by4 = (byte)(by4 - 1);
            }
            if (!bl5) {
                byte[] byArray = new byte[]{7, 1};
                ed.a.a(new en(false, 0xFFFFFF, byArray, this.s << 4, this.t << 4));
            }
            rpg.c.k();
            g.g();
            if (by2 < 4 && ed.b != 3) {
                ek.h = (byte)10;
            }
        } else if (ed.b == 0) {
            g.g();
        }
        this.a(ar2, n2, by3, by4);
        ar2.q(n2);
        by2 = ar2.c();
        ar2 = this;
        if (by2 > 0) {
            ((cq)ar2).g = by2;
        }
        if (bl2) {
            this.b(by3);
        }
        return true;
    }

    public final void D() {
        this.a(new ae(-2));
    }

    public boolean a(int n2, byte by2) {
        if (this.b()) {
            return false;
        }
        ((er)this).m = true;
        if (n2 == -90) {
            this.a(new ae(-3));
            return false;
        }
        p p2 = ed.a.a();
        if (p2.b()) {
            n2 = n2 * 3 >> 1;
        }
        cq cq2 = this;
        this.a(ed.a, cq.a(n2, cq2.i ? (cq2.e << 2) / 5 : cq2.e), by2, (byte)3);
        return true;
    }

    public final boolean b(int n2) {
        this.a(n2, rpg.d.aa[((ar)this).c]);
        return true;
    }

    protected final boolean b(ar ar2, int n2, byte by2) {
        boolean bl2 = !this.a(ar2);
        if (bl2) {
            ar2.a(new ae(ar2 instanceof ek ? (byte)-1 : -2));
            return false;
        }
        boolean bl3 = ar2.a(this, n2, by2);
        n2 = bl3 ? 1 : 0;
        if (bl3 && this.a != null) {
            if (this.a.b && !ar2.h()) {
                ar2.c(60, 30);
            }
            if (this.a.c && !ar2.h()) {
                ar2.g(50);
            }
        }
        return n2 != 0;
    }

    protected boolean a(ar ar2, int n2, byte by2) {
        if (this.b()) {
            return false;
        }
        if (n2 == -90) {
            this.a(new ae(-3));
            return false;
        }
        this.a(new cg(1));
        this.a(ar2, cq.a(n2, this.b()), by2, (byte)3);
        return true;
    }

    private static int a(int n2, int n3) {
        if ((n2 -= n3) < 5) {
            return 5;
        }
        return n2;
    }

    protected void a(ar ar2, int n2) {
        boolean bl2 = true;
        ar2 = this;
        ((er)this).m = bl2;
        this.i -= n2;
        if (this.i <= 0) {
            this.i = 0;
        }
    }

    protected void h(int n2) {
        this.i += n2;
        if (this.i > this.d()) {
            this.i = this.d();
        }
    }

    public final void c(byte[] byArray) {
        this.g = true;
        this.a = null;
        ((l)this).a = 1;
        this.c = 0;
        this.a = byArray;
        this.a();
    }

    protected boolean a() {
        if (this.i <= 0 && !this.g) {
            this.i = 0;
            this.a((byte)6);
            return true;
        }
        return false;
    }

    protected final boolean a(short s2, short s3, byte by2, byte by3) {
        g g2 = ed.a;
        int n2 = 0;
        while (++n2 < 10) {
            int n3 = rpg.g.a(ar.a, by2, (int)by3);
            int n4 = s2 + rpg.d.U[n3];
            if (!g2.a(this, n4, n3 = s3 + rpg.d.V[n3])) continue;
            by2 = (byte)n3;
            s3 = (short)n4;
            cq cq2 = this;
            cq2.a((short)(s3 << 4), (short)(by2 << 4));
            cq2.E();
            cq2.u();
            return true;
        }
        return false;
    }

    protected final void b(bc bc2) {
        switch (bc2.a) {
            case 39: {
                if (!g.a()) {
                    p.c(bc2.b);
                }
                if (!g.a) break;
                ++bc2.b;
                return;
            }
            case 6: {
                if (bc2.b % 10 != 0 || this.b <= 0) break;
                this.a(new ae(-5, 0, this.b));
                this.a(null, this.b);
                this.a();
            }
        }
    }

    protected final void c(bc bc2) {
        switch (bc2.a) {
            case 16: {
                int n2 = ed.a.c((byte)8);
                this.b = true;
                this.b((byte)17, n2);
                return;
            }
            case 17: {
                this.b = false;
                return;
            }
            case 5: {
                this.h = false;
                this.a((byte)1);
                return;
            }
            case 7: {
                this.i = false;
                return;
            }
            case 6: {
                this.b = 0;
            }
        }
    }

    public final boolean k() {
        return this.b;
    }

    public byte a() {
        return this.n;
    }

    public int a(byte by2) {
        int n2 = 0;
        switch (by2) {
            case 1: {
                n2 = this.g;
            }
        }
        return n2;
    }

    public int b() {
        if (this.i) {
            return (this.d << 2) / 5;
        }
        return this.d;
    }

    public short a() {
        if (this.i) {
            return (short)((this.f << 2) / 5);
        }
        return this.f;
    }

    public void c(int n2) {
        if (this.b()) {
            return;
        }
        if (!this.h) {
            this.h = true;
            if (((ar)this).b != 2) {
                this.a((byte)1);
            }
            this.a((byte)5, n2);
        }
    }

    public void c(int n2, int n3) {
        if (this.b()) {
            return;
        }
        if (this.b == 0) {
            this.b = n3;
            this.a((byte)6, n2);
        }
    }

    public final void g(int n2) {
        if (this.b()) {
            return;
        }
        if (!this.i) {
            this.i = true;
            this.a((byte)7, n2);
            this.f(n2);
        }
    }

    protected final boolean a(byte[] byArray, short s2, boolean bl2) {
        int n2;
        int n3;
        int n4;
        int n5;
        boolean bl3 = false;
        ar ar2 = ed.a;
        block0: for (n5 = 0; !bl3 && n5 < byArray.length; n5 += 2) {
            n4 = this.s + byArray[n5];
            n3 = this.t + byArray[n5 + 1];
            for (n2 = 0; !bl3 && n2 < this.u; ++n2) {
                if (ar2.s != n4 + n2 || ar2.t != n3) continue;
                bl3 = this.b(ar2, (int)s2, ((ar)this).c);
                if (!bl2 || !bl3 || !ed.a.g()) continue block0;
                ar2.b(((ar)this).c);
                continue block0;
            }
        }
        n5 = 0;
        if (ed.a != null) {
            ar2 = ed.a;
            block2: for (n2 = 0; n5 == 0 && n2 < byArray.length; n2 += 2) {
                n4 = this.s + byArray[n2];
                n3 = this.t + byArray[n2 + 1];
                for (int i2 = 0; n5 == 0 && i2 < this.u; ++i2) {
                    if (ar2.s != n4 + i2 || ar2.t != n3) continue;
                    n5 = this.b(ar2, (int)s2, ((ar)this).c) ? 1 : 0;
                    if (!bl2 || n5 == 0) continue block2;
                    ar2.b((byte)(n2 / 2 + 1));
                    continue block2;
                }
            }
        }
        return bl3 || n5 != 0;
    }

    public final byte[] a() {
        return this.a.a;
    }

    protected static ar[] a() {
        return new ar[]{ed.a, ed.a};
    }
}

