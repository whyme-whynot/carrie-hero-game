/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Vector;
import rpg.a;
import rpg.b;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ek
extends ar {
    private byte i;
    private byte j;
    byte a;
    private byte[] b;
    private byte[] c;
    public byte[] a;
    private boolean[] a;
    private boolean[] b;
    private byte[] d;
    private db a;
    private p a;
    private boolean e;
    private boolean f;
    public byte g;
    private byte[] ab;
    private byte k;
    private byte l;
    private byte m;
    private byte n;
    private int[] a;
    private int[] b;
    private short[] a;
    private int[] c;
    private byte[] ac;
    private short c;
    private byte o;
    private int h;
    private int i;
    public int a;
    private byte p;
    private byte v;
    short a;
    public short b;
    private bx[] a;
    private byte w = 0;
    private byte x;
    private boolean g;
    private byte y;
    public int b;
    private int j;
    private boolean h = false;
    private boolean i = false;
    public int c;
    public boolean a = false;
    public int f = -1;
    public boolean b = false;
    private int k = 0;
    public int g = 0;
    public static byte h = (byte)-1;
    private int l;
    private byte z = 0;
    private boolean j = true;
    private static int m = 5;
    private int n = 0;
    public static long a = 0L;
    public static boolean c = false;
    private byte A = 0;
    public static boolean d;
    private Vector c = -1;

    private ek(short s2, short s3, byte by2, byte by3) {
        super((short)0, (short)0, (byte)8, (byte)9);
        this.y = (byte)-1;
    }

    public static ek a(byte by2) {
        int n2;
        int n3;
        ek ek2;
        ek ek3 = ek2 = new ek(0, 0, 8, 9);
        ek2.n = 1;
        ek3.b = 0;
        ek3.a = 0;
        ek3.b = rpg.e.a("/hero/hsd2");
        ek3.a = new bx[7];
        ek3.a = new short[4];
        ek3.c = new int[4];
        ek3.ac = new byte[6];
        ek3.a = new int[4];
        ek3.b = new int[4];
        ce.a = new boolean[4];
        for (n3 = 0; n3 < 4; ++n3) {
            ce.a[n3] = false;
        }
        ek3.v = (byte)100;
        ek3.p = (byte)100;
        ek3.d = new byte[48];
        ek3.c = new byte[20];
        ek3.I();
        n3 = ek3.d.length;
        for (n2 = 0; n2 < n3; ++n2) {
            ek3.d[n2] = -1;
        }
        n3 = ek3.c.length;
        for (n2 = 0; n2 < n3; ++n2) {
            ek3.c[n2] = -1;
        }
        ((er)ek3).m = true;
        ek3.z();
        ek3.k = 1;
        ek3.h = 1;
        ek3.m = 0;
        ek3.j = -1;
        ek3.b = -1;
        ek3.y();
        ek3.J();
        v0.z = 0;
        ek2.m(by2);
        ek3 = ek2;
        p p2 = new p(ek3);
        p2.a();
        p2.f();
        for (n2 = 0; n2 < 2; ++n2) {
            p2.b(n2 + 2);
        }
        p2.d();
        ek3.a = p2;
        return ek2;
    }

    private void m(byte by2) {
        db db2 = null;
        switch (by2) {
            case 0: {
                db2 = new ag(this);
                cs.a(73, "Warrior");
                break;
            }
            case 1: {
                db2 = new dn(this);
                cs.a(73, "Rogue");
                break;
            }
            case 2: {
                db2 = new d(this);
                cs.a(73, "Knight");
                break;
            }
            case 3: {
                db2 = new ai(this);
                cs.a(73, "Gunslinger");
                break;
            }
            case 4: {
                db2 = new av(this);
                cs.a(73, "Bayonetta");
                break;
            }
            case 5: {
                db2 = new eo(this);
                cs.a(73, "Spiritmaster");
            }
        }
        db2.a(by2);
        cc.h();
        this.a = db2;
    }

    public final void e(byte by2) {
        for (byte by3 = 0; by3 < 2; by3 = (byte)(by3 + 1)) {
            ed.a(by3, true);
        }
        ed.b = by2;
        this.m(by2);
        this.a(false);
        rpg.e.c();
    }

    public final void a(boolean bl2) {
        int n2;
        int n3 = ed.b;
        ek ek2 = this;
        int n4 = n3;
        ek ek3 = ek2;
        int n5 = 0;
        for (n2 = 0; n2 < n4; ++n2) {
            n5 += 8;
        }
        if (ek3.d[n5] < 0) {
            ek3.d[n5] = 0;
        }
        if (!ek.g((byte)n4)) {
            for (n2 = 2; n2 < 6; ++n2) {
                ek3.d[n5 + n2] = -2;
            }
        }
        n2 = n5 + 6;
        for (n4 = 0; n4 < 2; ++n4) {
            if (ek3.d[n2 += n4] >= 0) continue;
            ek3.d[n2] = 0;
        }
        n4 = n3;
        ek3 = ek2;
        n5 = 0;
        for (n2 = 0; n2 < n4; n2 = (byte)(n2 + 1)) {
            n5 += ek.g((byte)n2) ? 4 : 2;
        }
        n2 = ek.g((byte)n4) ? 4 : 2;
        for (n4 = 0; n4 < n2; ++n4) {
            if (ek3.c[n5 + n4] >= 0) continue;
            ek3.c[n5 + n4] = 0;
        }
        ek2.a();
        ed.j();
        this.J();
        this.a.c();
        this.i();
        if (bl2) {
            if (ed.b == 4 || ed.b == 5) {
                this.n = (byte)40;
                this.a = (short)(this.a + 156);
                this.b = (short)(this.b + 20);
            }
            int n6 = 0;
            ek ek4 = this;
            n3 = ek4.b[n6];
            n6 = 0;
            ek4 = this;
            ek4.a[n6] = n3;
            n6 = 1;
            ek4 = this;
            n3 = ek4.b[n6];
            n6 = 1;
            ek4 = this;
            ek4.a[n6] = n3;
            n6 = 3;
            ek4 = this;
            n3 = ek4.b[n6];
            n6 = 3;
            ek4 = this;
            ek4.a[n6] = n3;
        }
    }

    private void y() {
        for (int i2 = 0; i2 < 6; ++i2) {
            int n2 = i2 * 8 + 6;
            this.d[n2] = 3;
            this.d[n2 + 1] = 3;
        }
    }

    public final byte a(byte by2) {
        by2 = (byte)((ed.b << 3) + by2 - 4);
        return this.d[by2];
    }

    public final void a(byte by2, byte by3) {
        int n2;
        byte by4 = by2 = (byte)((by2 << 3) + by3 - 4);
        this.d[by4] = (byte)(this.d[by4] + 1);
        by3 = by2;
        ek ek2 = this;
        int n3 = n2 = ek.g(ed.b) ? 6 : 2;
        if (by3 % 8 < n2 - 1 && ek2.d[by3 + 1] == -1) {
            ek2.d[by3 + 1] = 0;
        }
    }

    public final int c(byte by2) {
        return this.a.c(by2);
    }

    private int a(byte by2, int n2, boolean bl2) {
        return this.a.a(by2, n2, false);
    }

    public final void a(int n2) {
        int n3 = n2;
        this.c[n3] = (byte)(this.c[n3] + 1);
    }

    final void s() {
        super.s();
        this.A();
    }

    final void b(boolean bl2) {
        this.r();
        this.A();
        if (bl2) {
            ek ek2 = this;
            ek2.z();
            ek2.s();
            ek ek3 = ek2;
            if (ek3.b > 0) {
                ek3.b = -1;
                ek3.K();
            }
            if (ek3.j > 0) {
                ek3.j = -1;
                ek3.L();
            }
            ek2.P();
            ek2.i();
        }
    }

    private void z() {
        this.g = false;
        this.y = (byte)-1;
        this.h = false;
        this.i = false;
        this.a = false;
        this.b = false;
        this.k = 0;
        this.f = -1;
        ((ar)this).e = -1;
    }

    private void A() {
        this.ab = new byte[(ed.b == 5 ? 6 : 4) + 2];
        this.B();
        this.e = false;
        this.f = false;
        this.w = 0;
        this.x = 0;
        h = (byte)-1;
        if (this.a != null) {
            this.a.a(false);
        }
        ek ek2 = this;
        this.z = 0;
    }

    private final void B() {
        for (int i2 = 0; i2 < this.ab.length; ++i2) {
            this.ab[i2] = -1;
        }
        this.l = (byte)-1;
    }

    public final void a() {
        this.k = this.a.b();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(int n2, int n3) {
        block15: {
            if (a > 0L) {
                ++this.n;
                if (this.n > 5) {
                    this.n = 0;
                } else if (this.n < 2) {
                    return;
                }
            }
            if (!((er)this).m) {
                return;
            }
            n2 = n2 + ((er)this).h + this.q;
            n3 = n3 + ((er)this).i + this.r - 1;
            if (this.w == 1) {
                n2 += rpg.d.U[this.x] * 3;
                n3 += rpg.d.V[this.x] * 3;
                this.w = (byte)(this.w - 1);
            }
            this.b(n2, n3, false);
            dd dd2 = rpg.a.a;
            dd2.a(rpg.e.e[this.f ? 1 : 0], n2, n3 + 6, 33);
            switch (((ar)this).b) {
                case 3: {
                    if (this.l < 0) break;
                    this.b(this.ab[this.l] + 6, n2, n3);
                    break block15;
                }
                case 2: {
                    this.b((int)this.j, n2, n3);
                    break block15;
                }
                case 7: {
                    ((ar)this).d = 8;
                }
                case 6: {
                    ek.a(n2, n3, ((ar)this).d);
                    break block15;
                }
                case 9: {
                    this.b(7, n2, n3);
                    break block15;
                }
                case 10: {
                    this.b(5, n2, n3);
                    break block15;
                }
                case 99: {
                    this.b((int)this.i, n2, n3);
                    break block15;
                }
            }
            this.b((int)this.a, n2, n3);
        }
        this.b(n2, n3, true);
        this.d(n2, n3);
    }

    private final void b(int n2, int n3, int n4) {
        ((ar)this).d = rpg.e.a.a((byte)n2, ((ar)this).c, ((ar)this).d, n3, n4);
    }

    public static void a(int n2, int n3, int n4) {
        rpg.e.a.a((byte)4, (byte)1, n4, n2, n3);
    }

    final void c() {
        byte by2;
        int n2;
        super.c();
        if (a > 0L) {
            c = true;
        }
        ++((ar)this).d;
        if (ed.d == 3) {
            if (this.m > 0) {
                this.m = (byte)(this.m - 1);
            }
            if (this.f > 0) {
                --this.f;
            }
            ek ek2 = this;
            switch (((ar)ek2).b) {
                case 1: {
                    ek2.p = (byte)(ek2.p - 2);
                    ek2.v = (byte)(ek2.v - 2);
                    break;
                }
                case 2: {
                    ek2.p = (byte)(ek2.p - 1);
                    ek2.v = (byte)(ek2.v - 1);
                }
            }
            if (ek2.p <= 0) {
                ek2.c(ek2.l);
                ek2.p = (byte)100;
            }
            if (ek2.v <= 0) {
                n2 = ek2.l;
                ek ek3 = ek2;
                ek3.c((byte)1, n2);
                ek2.v = (byte)100;
            }
            for (by2 = 0; by2 < 5; by2 = (byte)(by2 + 1)) {
                if (ed.a[by2] < 0) continue;
                byte by3 = by2;
                ed.a[by3] = ed.a[by3] - 1;
            }
            ek2 = this;
            if (ek2.b > 0) {
                --ek2.b;
                if (ek2.b == 0) {
                    ek2.K();
                }
            }
            if (ek2.j > 0 && ((ar)ek2).b != 10) {
                --ek2.j;
                if (ek2.j == 0) {
                    ek2.L();
                }
            }
            this.a.b();
        }
        this.t();
        this.C();
        byte by4 = ((ar)this).b;
        if (this.d()) {
            this.e = false;
        }
        by2 = by4;
        ek ek4 = this;
        n2 = 0;
        if (((ar)ek4).b != 3 && !ek4.e) {
            n2 = eb.a(ek4) ? 1 : 0;
            ek4.e = true;
        }
        if (n2 == 0 && by2 == 2 && ((ar)ek4).b == 1) {
            n2 = eb.d() ? 1 : 0;
        }
        if (n2 != 0) {
            ek4.a((byte)1);
            ((ar)ek4).e = 0;
            ((ar)ek4).d = 0;
        }
    }

    public final void b() {
        this.A = 1;
    }

    public final void d() {
        a = 5000L;
        this.A = (byte)2;
        int n2 = 0;
        ek ek2 = this;
        int n3 = ek2.b[n2];
        n2 = 0;
        ek2 = this;
        ek2.a[n2] = n3;
        n2 = 1;
        ek2 = this;
        n3 = ek2.b[n2];
        n2 = 1;
        ek2 = this;
        ek2.a[n2] = n3;
        n2 = 3;
        ek2 = this;
        n3 = ek2.b[n2];
        n2 = 3;
        ek2 = this;
        ek2.a[n2] = n3;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void C() {
        switch (((ar)this).b) {
            case 2: {
                ek ek2 = this;
                this.z = 0;
                this.w();
                this.d(4);
                return;
            }
            case 3: {
                ek ek3 = this;
                if (ek3.l < 0) {
                    ek3.l = 0;
                }
                if (ek3.ab[ek3.l] < 100 && ((ar)ek3).d == ek.a(6 + ek3.ab[ek3.l])) {
                    if (ek3.l + 1 >= ek3.k && ek3.ab[ek3.l + 1] < 4 || ek3.ab[ek3.l + 1] == -1) {
                        ek3.b((int)ek3.l);
                        return;
                    }
                    ek3.l = (byte)(ek3.l + 1);
                    ((ar)ek3).d = 0;
                }
                int n2 = ek3.ab[ek3.l];
                if (((ar)ek3).d <= 0) {
                    boolean bl2;
                    if (ek3.z > 0 && n2 < 4) {
                        ek3.b((int)ek3.l);
                        return;
                    }
                    if (n2 >= 100) {
                        n2 = (byte)(ek3.ab[ek3.l] - 100);
                        if (ek3.a.d((byte)n2)) {
                            ek3.B();
                            return;
                        }
                        ek3.b((int)ek3.l);
                        return;
                    }
                    if (!ek3.a.a((byte)n2)) {
                        ek3.b((int)ek3.l);
                        ek3.k((byte)6);
                        return;
                    }
                    int n3 = n2;
                    ek ek4 = ek3;
                    n3 = ek4.a.b((byte)n3);
                    int n4 = 0;
                    ek ek5 = ek4;
                    n3 = ek5.a[n4] ? ek4.b((byte)0, n3) : n3;
                    n4 = 1;
                    ek5 = ek4;
                    if (n3 > ek5.a[n4]) {
                        bl2 = false;
                    } else {
                        if (n3 > 0) {
                            n4 = -n3;
                            ek5 = ek4;
                            ek5.c((byte)1, n4);
                        }
                        bl2 = true;
                    }
                    if (!bl2) {
                        ek3.b((int)ek3.l);
                        ek3.k((byte)2);
                        return;
                    }
                    ed.b((byte)n2, true);
                    if (ek3.a.b((byte)n2)) {
                        ek3.f();
                    }
                }
                ek3.a.a((byte)n2, ((ar)ek3).d);
                return;
            }
            case 6: {
                if (((ar)this).d < 8) return;
                this.a((byte)7);
                if (!eb.e()) return;
                if (ey.f) {
                    cc.f();
                    ed.a((byte)9);
                    return;
                }
                ed.d = (byte)5;
                d = true;
                bh.a().a();
                bh.a().c((byte)3);
                ci ci2 = (ci)((o)bh.a()).b;
                ci2.a();
                return;
            }
            case 7: {
                if (this.A == 1) {
                    cc.f();
                    ed.a((byte)9);
                    this.A = 0;
                    return;
                }
                if (this.A != 2) return;
                this.a[0] = this.b[0];
                this.a((byte)1);
                this.B();
                this.A = 0;
                return;
            }
            case 0: {
                ek ek6 = this;
                this.z = 0;
                return;
            }
            case 1: {
                ((ar)this).e = 0;
                this.d((int)ek.a((int)this.a));
                return;
            }
            case 9: {
                if (((ar)this).d < 4) return;
                byte by2 = this.z;
                this.z = 0;
                if (by2 > 0) {
                    ed.b((byte)2, by2);
                    ed.c((byte)0, (byte)0);
                    return;
                }
                this.D();
                return;
            }
            case 99: {
                this.d((int)ek.a((int)this.i));
                return;
            }
            case 10: {
                if (((ar)this).d < ek.a(5)) return;
                this.a.e();
                this.D();
                return;
            }
        }
    }

    private void D() {
        byte by2 = ed.c;
        switch (by2) {
            case 1: 
            case 3: 
            case 9: 
            case 10: {
                this.a(by2);
                ed.c((byte)0, (byte)0);
                ((ar)this).d = 0;
                this.C();
                return;
            }
        }
        this.a((byte)1);
    }

    static byte a(int n2) {
        return rpg.e.a.a((byte)n2);
    }

    public final int d(byte by2) {
        int n2 = this.a((byte)1, (int)(by2 = (byte)this.a.a(by2)));
        if (n2 > 0) {
            return n2;
        }
        return by2;
    }

    final void h() {
        if (this.f()) {
            ((ar)this).d = 0;
            this.e((int)((ar)this).f);
        }
    }

    final boolean d(byte by2) {
        if (this.m > 0 || this.l + 1 >= this.k) {
            return false;
        }
        if (this.ab[this.l + 1] < 4) {
            if (by2 > 0) {
                if (this.l >= 0 && this.ab[this.l] == by2) {
                    return false;
                }
                this.ab[this.l + 1] = by2;
                return true;
            }
            ek ek2 = this;
            boolean bl2 = ek2.b > 0 ? (ek2.l >= 0 && ek2.ab[ek2.l] >= 4 && ek2.ab[ek2.l] < 6 ? false : ek2.l < 0 || ek2.ab[ek2.l] < 11) : ek2.l < 0 || ek2.ab[ek2.l] < 4;
            if (bl2) {
                switch (ed.b) {
                    case 3: {
                        this.ab[this.l + 1] = 0;
                        break;
                    }
                    case 5: {
                        if (this.b > 0) {
                            this.ab[this.l + 1] = (byte)(this.l + 1 + 6);
                            return true;
                        }
                    }
                    default: {
                        this.ab[this.l + 1] = (byte)(this.l + 1);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(byte by2) {
        this.ab[this.l + 1] = by2;
    }

    public final void b(int n2) {
        this.m = n2 < 2 && this.ab[n2] <= 0 ? (byte)2 : (byte)4;
        n2 = this.z;
        if (ed.b == 3) {
            this.a((byte)9);
        } else if (n2 > 0) {
            ek ek2 = this;
            this.z = 0;
            ed.b((byte)2, (byte)n2);
            ed.c((byte)0, (byte)0);
        } else {
            this.a((byte)1);
        }
        ((ar)this).d = 0;
        this.B();
    }

    public final void g(byte by2) {
        this.z = by2;
    }

    public final void e() {
        this.z = 0;
    }

    public final void f() {
        this.c(this.b());
    }

    public final int a(boolean bl2) {
        int n2 = (bl2 = bl2 ? this.i : this.h) ? 1 : 0;
        if (this.b) {
            return (bl2 << 2) / 5;
        }
        return bl2 ? 1 : 0;
    }

    public final int b(boolean bl2) {
        int n2;
        bx bx2 = bl2 ? this.a((byte)5) : this.a((byte)3);
        int n3 = this.a(bl2);
        if (bx2 != null) {
            n2 = n3 + (bx2.c - bx2.b);
        }
        return n2;
    }

    /*
     * WARNING - void declaration
     */
    public final int c(boolean bl2) {
        void var1_6;
        int n2;
        bx bx2 = bl2 ? this.a((byte)5) : this.a((byte)3);
        int ek2 = this.a(bl2);
        if (bx2 != null) {
            int n3 = rpg.g.a(1, 100) + this.a.a((byte)4);
            if (n3 > 100) {
                n3 = 100;
            }
            n2 = ek2 + (bx2.c - bx2.b) * n3 / 100;
        }
        if (this.b > 0) {
            int n4 = 3;
            ek ek3 = this;
            void var1_5 = n2 + ek3.c[n4];
        }
        return (int)var1_6;
    }

    final boolean a(cq cq2, byte by2, int n2, byte by3, byte by4, boolean bl2, boolean bl3, boolean bl4) {
        if (cq2 != null) {
            return cq2.a(this, by2, n2, bl2, by3, by4, bl3, true, bl4);
        }
        return false;
    }

    public final boolean a(byte by2, int n2, byte by3, boolean bl2, boolean bl3, boolean bl4) {
        cq cq2 = this.a();
        return this.a(cq2, by2, n2, ((ar)this).c, by3, bl2, false, false);
    }

    public final boolean a(byte by2, int n2, byte by3, boolean bl2, boolean bl3) {
        by2 = 0;
        byte by4 = ((ar)this).c;
        cq by42 = this.a(by4);
        if (by42 != null) {
            by2 = this.a(by42, (byte)7, n2, by4, by3, false, bl2, false) ? 1 : 0;
        }
        for (byte by5 = 1; by5 <= 3; by5 = (byte)(by5 + 1)) {
            if (this.a(by4, by4, by5, (byte)7, n2, by3, bl2, false)) {
                by2 = 1;
            }
            if (this.a(rpg.d.X[by4], by4, by5, (byte)7, n2, by3, bl2, false)) {
                by2 = 1;
            }
            if (!this.a(rpg.d.W[by4], by4, by5, (byte)7, n2, by3, bl2, false)) continue;
            by2 = 1;
        }
        return by2 != 0;
    }

    private boolean a(byte by2, byte by3, byte by4, byte by5, int n2, byte by6, boolean bl2, boolean bl3) {
        cq cq2 = this.a(by2, by3, (int)by4);
        if (cq2 != null) {
            return this.a(cq2, by5, n2, by3, by6, bl3, bl2, false);
        }
        return false;
    }

    private cq a(byte by2, byte by3, int n2) {
        er er2 = this.a(by2, by3, (byte)n2);
        if (er2 != null && er2 instanceof cq) {
            return (cq)er2;
        }
        return null;
    }

    public final cq b(byte by2) {
        er er2 = er.a(this.s, this.t, by2, (byte)0, (byte)0);
        if (er2 != null && er2 instanceof cq && !(er2 instanceof h)) {
            return (cq)er2;
        }
        return null;
    }

    public final boolean a(byte by2, int n2, byte by3) {
        by2 = 0;
        for (byte by4 = 1; by4 <= 12; by4 = (byte)(by4 + 1)) {
            cq cq2 = this.b(by4);
            if (cq2 == null || !this.a(cq2, (byte)9, n2, by4, by3, false, false, false)) continue;
            by2 = 1;
        }
        return by2 != 0;
    }

    protected final cq a() {
        er er2 = this.a(((ar)this).c, (er)null);
        if (er2 != null && er2 instanceof cq && !(er2 instanceof h) && !((cq)er2).b()) {
            return (cq)er2;
        }
        return null;
    }

    private void a(cq cq2) {
        if (cq2 != null) {
            this.c.addElement(cq2);
        }
    }

    public final Vector b(byte by2) {
        this.c = new Vector(0);
        switch (by2) {
            case 0: {
                this.a(this.a());
                break;
            }
            case 1: {
                this.a(this.a());
                this.a(this.a((byte)(((ar)this).c + 8)));
                break;
            }
            case 2: {
                this.a(this.a(rpg.d.Z[((ar)this).c]));
                this.a(this.a());
                this.a(this.a(rpg.d.Y[((ar)this).c]));
                break;
            }
            case 3: {
                this.a(this.a(rpg.d.Z[((ar)this).c]));
                this.a(this.a(rpg.d.X[((ar)this).c]));
                this.a(this.a());
                this.a(this.a(rpg.d.W[((ar)this).c]));
                this.a(this.a(rpg.d.Y[((ar)this).c]));
                break;
            }
            case 4: {
                for (by2 = 0; by2 < 3; by2 = (byte)(by2 + 1)) {
                    this.a(this.a(rpg.d.Z[((ar)this).c], ((ar)this).c, by2 + 1));
                    this.a(this.a((byte)0, ((ar)this).c, by2 + 1));
                    this.a(this.a(rpg.d.Y[((ar)this).c], ((ar)this).c, by2 + 1));
                }
                break;
            }
        }
        return this.c;
    }

    final byte b() {
        cq cq2 = this.a();
        if (cq2 == null) {
            if (this.a(rpg.d.Z[((ar)this).c]) != null) {
                return rpg.d.Z[((ar)this).c];
            }
            if (this.a(rpg.d.Y[((ar)this).c]) != null) {
                return rpg.d.Y[((ar)this).c];
            }
            if (this.a(rpg.d.aa[((ar)this).c]) != null) {
                return rpg.d.aa[((ar)this).c];
            }
        }
        return ((ar)this).c;
    }

    public final cq b() {
        cq cq2 = this.c(((ar)this).c);
        if (cq2 != null) {
            return cq2;
        }
        cq2 = this.c(rpg.d.Z[((ar)this).c]);
        if (cq2 != null) {
            this.c(rpg.d.Z[((ar)this).c]);
            return cq2;
        }
        cq2 = this.c(rpg.d.Y[((ar)this).c]);
        if (cq2 != null) {
            this.c(rpg.d.Y[((ar)this).c]);
            return cq2;
        }
        cq2 = this.c(rpg.d.aa[((ar)this).c]);
        if (cq2 != null) {
            this.c(rpg.d.aa[((ar)this).c]);
            return cq2;
        }
        return cq2;
    }

    private cq c(byte by2) {
        cq cq2 = this.a(by2);
        if (cq2 == null) {
            for (int n2 = 0; n2 < 3 && (cq2 = this.a(by2, by2, n2)) == null && (cq2 = this.a(rpg.d.X[by2], by2, n2)) == null && (cq2 = this.a(rpg.d.W[by2], by2, n2)) == null; n2 = (int)((byte)(n2 + 1))) {
            }
        }
        if (cq2 != null && cq2.b()) {
            return null;
        }
        return cq2;
    }

    public final void c(boolean bl2) {
        this.f = bl2;
    }

    public final boolean a(byte by2, byte by3, byte by4, int n2) {
        boolean bl2 = false;
        this.g = (byte)this.a(by3, true, ((ar)this).c);
        if (this.g > 0) {
            if (n2 > 0 || n2 == -1 || n2 == -100) {
                if (this.a(by2, n2, by4, false, false, false)) {
                    bl2 = true;
                }
                if (this.g != 1) {
                    cq cq2;
                    byte by5 = by4;
                    by4 = ((ar)this).c;
                    by3 = by2;
                    ek ek2 = this;
                    cq cq3 = ek2.a((byte)(by4 + 8));
                    if (cq3 != null && (cq2 = ek2.a(by4)) != cq3 ? ek2.a(cq3, by3, n2, ((ar)ek2).c, by5, false, false, false) : false) {
                        bl2 = true;
                    }
                }
            }
            this.e(16 * this.g);
        } else if (this.a(by2, n2, by4, false, false, false)) {
            bl2 = true;
            this.g = 0;
        }
        return bl2;
    }

    public final boolean e(byte by2) {
        this.g = (byte)this.a((byte)3, false, ((ar)this).c);
        if (this.g > 0) {
            this.e(16 * this.g);
        }
        return this.g != 3;
    }

    private int a(byte n2, boolean bl2, byte by2) {
        g g2 = ed.a;
        int n3 = this.s;
        int n4 = this.t;
        int n5 = 0;
        for (int i2 = 1; i2 <= n2; ++i2) {
            if ((n3 += rpg.d.U[by2]) < 0 || (n4 += rpg.d.V[by2]) < 0 || n3 >= g.c || n4 >= g.d) continue;
            if (g2.a((er)this, n3, n4)) {
                if (bl2) continue;
                return n5;
            }
            if (g2.b(n3, n4) || g2.c(n3, n4)) {
                return n5;
            }
            n5 = i2;
        }
        return n5;
    }

    final void c(int n2) {
        if (a > 0L && n2 < 0) {
            n2 = 0;
        }
        this.c((byte)0, ce.b ? 0 : n2);
        if (this.a[0] <= 0) {
            this.a((byte)6);
            ((ar)this).d = 0;
        }
    }

    final void h(int n2) {
        this.c((byte)1, n2);
    }

    final void i(int n2) {
        this.c((byte)3, n2);
    }

    private final void F() {
        int n2;
        int n3 = n2 = ed.b == 5 ? this.c((byte)10) : 2;
        ek ek2 = this;
        ek2.c((byte)3, n3);
    }

    public final void g() {
        ek ek2 = this;
        if (ek2.n > 99 - m) {
            this.n = (byte)99;
            this.a = (short)(this.a + (short)(4 * (99 - this.n)));
            this.b = (short)(this.b + 1 * (99 - this.n >> 1));
        } else {
            this.n = (byte)(this.n + m);
            this.a = (short)(this.a + (short)(4 * m));
            this.b = (short)(this.b + 1 * (m >> 1));
        }
        this.i();
        int n2 = 0;
        ek2 = this;
        int n3 = ek2.b[n2];
        n2 = 0;
        ek2 = this;
        ek2.a[n2] = n3;
        n2 = 1;
        ek2 = this;
        n3 = ek2.b[n2];
        n2 = 1;
        ek2 = this;
        ek2.a[n2] = n3;
        n2 = 3;
        ek2 = this;
        n3 = ek2.b[n2];
        n2 = 3;
        ek2 = this;
        ek2.a[n2] = n3;
    }

    final void j(int n2) {
        if (bh.i || ey.f && this.n < 20) {
            n2 <<= 1;
        }
        this.a[2] = this.a[2] + (n2 < 0 ? -n2 : n2);
        while (this.a[2] >= this.b[2]) {
            this.a[2] = this.a[2] - this.b[2];
            if (this.n < 99) {
                this.n = (byte)(this.n + 1);
                this.i();
                this.a = (short)(this.a + 4);
                if (this.n % 2 == 0) {
                    this.b = (short)(this.b + 1);
                }
                this.a(new cg(8));
                if (!ed.a) {
                    ed.a = true;
                    rpg.b.a();
                    ed.f = true;
                    ed.a = rpg.e.a.a(11);
                }
            }
            this.k(100);
            this.r(100);
            this.a[3] = 100;
            ce.a[2] = true;
        }
        ce.a[2] = true;
    }

    final void k(int n2) {
        n2 = this.b[0] * n2 / 100;
        this.c(n2);
    }

    private void r(int n2) {
        int n3 = n2 = this.b[1] * n2 / 100;
        ek ek2 = this;
        ek2.c((byte)1, n3);
    }

    private void c(byte by2, int n2) {
        byte by3 = by2;
        this.a[by3] = this.a[by3] + n2;
        if (this.a[by2] > this.b[by2]) {
            this.a[by2] = this.b[by2];
        } else if (this.a[by2] < 0) {
            this.a[by2] = 0;
        }
        ce.a[by2] = true;
    }

    public final void i() {
        int n2;
        int n3;
        int n4;
        bx bx2;
        int n5;
        int n6;
        this.j = false;
        Object object = this;
        this.b = new boolean[7];
        for (n6 = 0; n6 < 7; ++n6) {
            ((ek)object).b[n6] = false;
        }
        ((ek)object).P();
        n6 = 0;
        if (((ek)object).a(2)) {
            ((ek)object).s(2);
            n6 = 1;
            ((ek)object).O();
        }
        int n7 = n6 = n6 != 0 ? 3 : 0;
        while (n6 < 6) {
            if (n6 != 2 && super.a(n6)) {
                super.s(n6);
                break;
            }
            ++n6;
        }
        object = new int[4];
        n6 = 10 + (this.b[0] ? 4 : 0);
        for (int i2 = 0; i2 < 4; ++i2) {
            object[i2] = n6 + this.a[i2];
        }
        bx[] bxArray = this.a;
        for (n6 = 0; n6 < 7; ++n6) {
            if (bxArray[n6] == null) continue;
            for (n5 = 0; n5 < 4; ++n5) {
                Object object2 = object;
                int n8 = n5 + 0;
                object2[n8] = object2[n8] + bxArray[n6].a(n5 + 0);
                Object object3 = object;
                int n9 = n5 + 0;
                object3[n9] = object3[n9] + bxArray[n6].a(n5 + 10);
                Object object4 = object;
                int n10 = n5 + 0;
                object4[n10] = object4[n10] + bxArray[n6].a(15);
            }
        }
        this.c[0] = (int)(object[0] + this.a((byte)3, (int)object[0]) + this.a.a((byte)7, (int)object[0]));
        this.c[1] = (int)(object[1] + this.a((byte)13, (int)object[1]) + this.a.a((byte)7, (int)object[1]));
        this.c[2] = (int)(object[2] + this.a((byte)8, (int)object[2]) + this.a.a((byte)7, (int)object[2]));
        this.c[3] = (int)(object[3] + this.a.a((byte)7, (int)object[3]));
        if (ed.b == 5) {
            this.c[3] = this.c[3] + this.a((byte)11, (int)object[3], false);
        }
        n5 = (bx2 = this.a((byte)3)) != null ? 1 : 0;
        object = this.a((byte)5);
        int n11 = object != null ? 1 : 0;
        int n12 = this.c[0] + this.c[1] / 4 + this.g((byte)6);
        switch (ed.b) {
            case 1: {
                n12 += this.c[1] / 6 - this.c[0] / 3;
                break;
            }
            case 2: {
                n12 -= this.c[0] / 2;
                break;
            }
            case 3: {
                n12 -= this.c[1] / 6 + this.c[0] / 2;
            }
        }
        int n13 = ce.b ? 9999 : this.a((byte)15, this.c[1]) + this.a.a((byte)1);
        this.h = n12 + n13;
        this.i = 0;
        switch (ed.b) {
            case 0: {
                if (n5 == 0) break;
                this.h += this.a((byte)11, (int)bx2.c, false);
                break;
            }
            case 2: {
                if (n11 == 0) break;
                this.i = n12 + n13;
                this.j = true;
                break;
            }
            case 1: 
            case 3: {
                if (n11 == 0) break;
                this.i = this.a((byte)11, n12, false) + n13 + ((bx)object).b;
                this.j = true;
            }
        }
        if (n5 != 0) {
            this.h += bx2.b;
            this.j = true;
        }
        this.m();
        int n14 = this.h((byte)1) + this.h((byte)4) + this.h((byte)6) + this.h((byte)0) + this.g((byte)7);
        if (ed.b == 2) {
            n14 += this.h((byte)5);
        } else if (ed.b == 0) {
            n14 += this.c[0] / 12;
        }
        this.a = n14 + this.a((byte)9, n14) + this.a.a((byte)0);
        this.G();
        this.H();
        byte by2 = (byte)(90 + this.g((byte)14));
        n14 = by2;
        if (by2 > 95) {
            n14 = 95;
        }
        this.a((byte)1, n14 += this.i((byte)2), false);
        this.a((byte)1, n14, true);
        this.c = (short)(10 + this.c[2] / 10 + this.i((byte)10));
        this.o = 0;
        if (ed.b == 2 && this.a((byte)5) != null) {
            this.o = (byte)(5 + this.c[0] / 5 + (this.h((byte)5) >> 1));
            if (this.o > 75) {
                this.o = (byte)75;
            }
            this.o = (byte)(this.o + (byte)this.c((byte)11));
        }
        n11 = n14 = this.n * this.n * this.n - this.n * this.n + 80 * this.n;
        int n15 = 2;
        ek ek2 = this;
        ek2.b[n15] = n11;
        n11 = n4 = 5 * this.n + 10 * this.c[3] + this.g((byte)4);
        n15 = 1;
        ek ek3 = this;
        ek3.b[n15] = n11;
        int n16 = 10 * this.n + 12 * this.c[2] + this.g((byte)9);
        n16 += this.a.a((byte)2);
        if (ed.b == 2) {
            n16 += this.c[2] / 5;
        }
        n11 = n16;
        n15 = 0;
        ek ek4 = this;
        ek4.b[n15] = n11;
        n11 = n3 = 100 + this.i((byte)19);
        n15 = 3;
        ek ek5 = this;
        ek5.b[n15] = n11;
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.a[n2] <= this.b[n2]) continue;
            this.a[n2] = this.b[n2];
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.ac[n2] <= 100) continue;
            this.ac[n2] = 100;
        }
        this.l = this.c[3] + this.a.a((byte)3);
        ce.c = true;
    }

    private void G() {
        bx bx2 = this.a((byte)3);
        int n2 = bx2 != null ? 1 : 0;
        bx bx3 = this.a((byte)5);
        boolean bl2 = bx3 != null;
        int n3 = (this.c[1] >> 3) + this.g((byte)5);
        if (ed.b == 3) {
            n3 += this.c[1] >> 4;
        }
        if (n3 > 50) {
            n3 = 50;
        }
        int n4 = (n3 += this.i((byte)5)) + (n2 != 0 ? bx2.h : (byte)0);
        n2 = n3 + (bl2 ? bx3.h : (byte)0);
        if (n4 > 70) {
            n4 = 70;
        }
        if (n2 > 70) {
            n2 = 70;
        }
        if (this.h) {
            n3 = this.a.b((byte)1);
            n4 += n3;
            n2 += n3;
        }
        this.a((byte)2, n4, false);
        this.a((byte)2, n2, true);
    }

    private void H() {
        int n2 = this.c[1] / 5 + this.g((byte)8);
        if (ed.b == 1) {
            n2 += this.c[1] / 10;
        } else if (ed.b == 2) {
            n2 -= this.c[1] / 10;
        }
        if (n2 > 75) {
            n2 = 75;
        }
        if ((n2 += this.i((byte)4)) > 80) {
            n2 = 80;
        }
        if (this.i) {
            n2 += this.a.b((byte)2);
        }
        if (n2 > 85) {
            n2 = 85;
        }
        this.a((byte)0, n2, false);
        this.a((byte)0, n2, true);
    }

    final boolean a(ar ar2, int n2, byte by2) {
        boolean bl2;
        int n3;
        if (((ar)this).b == 7 || ((ar)this).b == 6) {
            return false;
        }
        if (ar2 instanceof cq) {
            ce.a((cq)ar2, true);
        }
        if (ed.b == 2) {
            if (this.y > 1) {
                this.a(new aq(19));
                if ((n2 *= this.y / 10) <= 0) {
                    n2 = 5;
                }
            }
            if (this.g) {
                n3 = this.a((byte)7, this.a(true), false);
                this.a(new aq(18));
                ar2.a(this, n3, (byte)0, (byte)3);
            }
            if (this.o > 0 && rpg.g.a(1, 100) > 100 - this.o) {
                this.a(new ae(-3));
                return false;
            }
        }
        if ((n3 = n2 * (rpg.g.a(0, 2) + 10) / 10 - this.b()) <= 0) {
            n3 = 5;
        }
        ar ar3 = this;
        n2 = ar2.a((byte)1) / 8 + ar2.a() - ar3.n;
        ar2 = this;
        int n4 = n2;
        byte by3 = 14;
        ar3 = ar2;
        if (ar3.a[by3]) {
            by3 = 14;
            ar3 = ar2;
            n4 = n2 - super.b(by3, 1);
        }
        if (bl2 = rpg.g.a(1, 99) < n4) {
            n3 += n3 / 2;
        }
        if (this.c > 0) {
            this.c = 0;
            if ((n3 -= this.c) <= 0) {
                this.c = -n3;
                n3 = 0;
            }
        }
        if ((n3 /= 3) <= 0) {
            n3 = 1;
        }
        this.g = n3;
        this.c(-n3);
        this.F();
        this.a(new ae(-4, -1, n3));
        this.a(new cg(bl2 ? (byte)3 : 4));
        this.w = 1;
        this.x = by2;
        return true;
    }

    protected final void a(ar ar2, int n2, byte by2, byte by3) {
        this.c(-n2);
        this.a(new ae(-4, -1, n2));
        this.a(new cg(2));
    }

    public final void h(byte by2) {
        byte by3 = by2;
        this.a[by3] = (short)(this.a[by3] + 1);
    }

    public final int a(byte by2) {
        return this.c[by2];
    }

    public final void a(byte by2, int n2) {
        this.a[by2] = n2;
    }

    public final int e(byte by2) {
        return this.a[by2];
    }

    public final int c() {
        return this.a[3];
    }

    public final int f(byte by2) {
        return this.b[by2];
    }

    public final int b(byte by2) {
        return this.ac[by2];
    }

    private final void a(byte by2, int n2, boolean bl2) {
        this.ac[by2 + (bl2 ? 3 : 0)] = (byte)n2;
    }

    public final int a() {
        int n2 = 0;
        ek ek2 = this;
        return ek2.ac[n2];
    }

    public final int a(byte by2, boolean bl2) {
        byte by3;
        if (bl2) {
            int ek2 = 2;
            ek n4 = this;
            by3 = n4.ac[5];
        } else {
            int n2 = 2;
            ek ek2 = this;
            by3 = ek2.ac[n2];
        }
        byte by4 = by3;
        int n3 = by3 + (this.n - by2);
        if (n3 > 90) {
            return 90;
        }
        return n3;
    }

    public final int a(int n2) {
        int n3 = 6;
        ek ek2 = this;
        if (ek2.a[n3]) {
            return n2 + this.b((byte)6, n2);
        }
        return n2;
    }

    public final int b() {
        if (this.b) {
            return (this.a << 2) / 5;
        }
        return this.a;
    }

    public final void i(byte by2) {
        cq cq2 = this.a(by2);
        if (cq2 != null) {
            cq2.b(by2);
        }
    }

    final void j() {
        bt bt2 = ed.a();
        int n2 = 0;
        int n3 = bt2.a();
        for (int n4 = 0; n4 < n3; n4 = (int)((byte)(n4 + 1))) {
            ba ba2 = bt2.a(n4);
            if (!(ba2 instanceof bx) || ((bx)ba2).i < 0) continue;
            this.a[((bx)ba2).i] = (bx)ba2;
            byte by2 = (byte)(n2 + 1);
            n2 = by2;
            if (by2 == 7) break;
        }
    }

    private int g(byte by2) {
        int n2 = 0;
        bx[] bxArray = this.a;
        for (int i2 = 0; i2 < 7; ++i2) {
            if (bxArray[i2] == null) continue;
            n2 += bxArray[i2].a(by2);
        }
        return n2;
    }

    public final byte a() {
        return this.n;
    }

    private int h(byte by2) {
        if (this.a[by2] != null) {
            return this.a[by2].d;
        }
        return 0;
    }

    public final bx a(byte by2) {
        if (by2 < 0) {
            return null;
        }
        return this.a[by2];
    }

    public final void a(byte by2, bx bx2) {
        if (bx2 != null) {
            this.j(by2);
            this.a[by2] = bx2;
            bx2.i = by2;
        }
    }

    public final void j(byte by2) {
        bx bx2 = this.a(by2);
        if (bx2 != null) {
            this.a(bx2);
        }
    }

    public final void a(bx bx2) {
        if (bx2 != null && bx2.i >= 0) {
            this.a[bx2.i] = null;
            bx2.i = (byte)-1;
        }
    }

    public final boolean a(ar ar2) {
        ek ek2 = this;
        int n2 = 1;
        ek ek3 = ek2;
        ek3 = this;
        int n3 = ek2.ac[n2] + ek3.n - ar2.a() - ar2.a((byte)1) / 5;
        if (this.b[4]) {
            n3 += n3 * 5 / 100;
        }
        return (ar.a.nextInt() & 0xFF) % 100 < n3;
    }

    private int i(byte by2) {
        byte by3 = by2;
        ek ek2 = this;
        if (ek2.a[by3]) {
            by3 = by2;
            ek2 = this;
            return ek2.b(by3, 1);
        }
        return 0;
    }

    private int a(byte by2, int n2) {
        byte by3 = by2;
        ek ek2 = this;
        if (ek2.a[by3]) {
            return this.b(by2, n2);
        }
        return 0;
    }

    private int b(byte by2, int n2) {
        int n3 = by2 * 3;
        by2 = (byte)(this.c[by2] + this.a.a((byte)5));
        return n2 * (this.b[n3] + this.b[n3 + 1] * by2) / this.b[n3 + 2];
    }

    public final byte b(byte by2) {
        return this.c[by2];
    }

    public final void a(int n2, byte by2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            if (this.a[i2] != by2) continue;
            this.a[i2] = -1;
        }
        this.l(n2);
        this.a[n2] = by2;
        this.a[by2] = true;
        if (by2 == 1) {
            ed.j();
        }
    }

    public final void l(int n2) {
        byte by2 = this.a[n2];
        if (by2 >= 0) {
            this.a[by2] = false;
        }
        this.a[n2] = -1;
    }

    private void I() {
        this.a = new byte[4];
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a[i2] = -1;
        }
    }

    public final boolean f(byte by2) {
        return this.a[by2];
    }

    private void J() {
        int n2;
        this.a = new boolean[20];
        for (n2 = 0; n2 < 20; ++n2) {
            this.a[n2] = false;
        }
        for (n2 = 0; n2 < 4; ++n2) {
            if (this.a[n2] < 0) continue;
            this.a[this.a[n2]] = true;
        }
    }

    public final void k() {
        this.b((byte)20, 100);
        this.g = true;
    }

    public final void b(byte by2, byte by3) {
        this.b((byte)21, 80);
        this.y = by3;
    }

    private void d(byte by2, int n2) {
        if (this.b(by2)) {
            ((ar)this).b.addElement(new ej(by2, 10, -1));
        }
    }

    protected final void b(bc bc2) {
        switch (bc2.a) {
            case 41: 
            case 42: {
                if (this.c > 0) break;
                bc2.a = true;
                return;
            }
            case 37: 
            case 38: {
                if (this.f > 0) break;
                bc2.a = true;
                return;
            }
            case 6: {
                if (bc2.b % 10 != 0) break;
                if (((ar)this).b == 7 || ((ar)this).b == 6) {
                    bc2.a = true;
                    return;
                }
                if (ed.d != 3) break;
                this.c(-this.k);
            }
        }
    }

    protected final void c(bc bc2) {
        switch (bc2.a) {
            case 20: {
                this.g = false;
                return;
            }
            case 21: {
                this.y = (byte)-1;
                return;
            }
            case 31: {
                int n2 = this.a.c((byte)1);
                this.a((byte)32, (byte)1, n2);
                this.h = true;
                return;
            }
            case 32: {
                this.h = false;
                this.G();
                return;
            }
            case 33: {
                int n3 = this.a.c((byte)2);
                this.a((byte)34, (byte)2, n3);
                this.i = true;
                return;
            }
            case 34: {
                this.i = false;
                this.H();
                return;
            }
            case 44: {
                this.a = false;
                return;
            }
            case 7: {
                this.b = false;
                if (((ar)this).e <= 1) break;
                ((ar)this).e = 1;
                return;
            }
            case 6: {
                this.k = 0;
            }
        }
    }

    private boolean h(byte by2) {
        int n2;
        for (int i2 = n2 = ((ar)this).b.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)((ar)this).b.elementAt(i2);
            if (bc2.a != by2) continue;
            this.c(bc2);
            ((ar)this).b.removeElementAt(i2);
        }
        return false;
    }

    public final boolean a(boolean bl2) {
        block13: {
            if (((ar)this).b == 7 || ((ar)this).b == 6) {
                return false;
            }
            if (ed.a[4] > 0) {
                return true;
            }
            Object object = ed.a(bl2);
            if (object == null) {
                return false;
            }
            ba ba2 = object;
            object = this;
            if (ba2 != null && ba2.a == 20) {
                int n2 = ba2.b;
                switch (n2) {
                    case 2: {
                        ((ek)object).c(100);
                        break;
                    }
                    case 8: {
                        n2 = 300;
                        super.c((byte)1, n2);
                        break;
                    }
                    case 4: {
                        super.h((byte)7);
                        break;
                    }
                    case 5: {
                        super.h((byte)6);
                        break;
                    }
                    case 6: {
                        ((ek)object).c(600);
                        break;
                    }
                    case 7: {
                        ((ek)object).c(1000);
                    }
                    case 3: {
                        n2 = 80;
                        super.c((byte)1, n2);
                        break;
                    }
                    default: {
                        break block13;
                    }
                }
                object = ed.a(ba2.a);
                int n3 = ((bt)object).a(ba2);
                ((bt)object).a(n3, 1);
                ed.i();
            }
        }
        return true;
    }

    public final void l() {
        byte by2 = ed.b;
        ek ek2 = this;
        bt bt2 = ed.a((byte)20);
        bt2.a(ba.a((byte)20, (byte)2), 5);
        ed.a(true, (byte)2);
        byte by3 = ed.a() ? (byte)13 : 12;
        Object object = (bx)ba.a(by3, (byte)0);
        ed.a().a((ba)object, 1);
        ek2.a((byte)4, (bx)object);
        byte[] byArray = new byte[]{1, 4, 2, 5, 6, 4};
        object = byArray;
        object = (bx)ba.a(byArray[by2], (byte)0);
        ed.a().a((ba)object, 1);
        ek2.a((byte)3, (bx)object);
        byte[] byArray2 = new byte[]{-1, 4, 7, 5, -1, -1};
        object = byArray2;
        by2 = byArray2[by2];
        if (by2 >= 0) {
            object = (bx)ba.a(by2, (byte)0);
            ed.a().a((ba)object, 1);
            ek2.a((byte)5, (bx)object);
        }
        this.j();
    }

    public final void m(int n2) {
        byte by2 = ((ar)this).c;
        if (by2 == 1 || by2 == 2) {
            ed.a.c(n2, by2);
            return;
        }
        ed.a.b(n2, (int)by2);
    }

    public final void m() {
        int n2;
        ek ek2;
        if (!g.c || !this.j) {
            this.a = 1;
            ek2 = this;
            n2 = 3;
        } else {
            this.a = (byte)(this.b > 0 ? 8 : 0);
            ek2 = this;
            n2 = this.b > 0 ? 9 : 2;
        }
        ek2.j = (byte)n2;
    }

    public final void n(int n2) {
        this.b = n2;
        if (this.b[6]) {
            this.b += n2 * 50 / 100;
        }
        this.O();
        this.a = (byte)8;
        this.j = (byte)9;
        this.a();
        rpg.e.a.a(true);
        this.N();
        this.a(new cg(9));
    }

    private void K() {
        this.b = -1;
        this.P();
        this.a = g.c ? (byte)0 : 1;
        this.j = (byte)(g.c ? 2 : 3);
        this.a();
        rpg.e.a.a(false);
        if (this.j > 0) {
            this.M();
            rpg.e.a.a(true);
            return;
        }
        this.a(new cg(10));
    }

    public final void n() {
        this.a.e();
        if (this.b > 0) {
            return;
        }
        this.M();
        rpg.e.a.a(true);
    }

    private void L() {
        this.N();
        if (this.b > 0) {
            return;
        }
        rpg.e.a.a(false);
    }

    public final void o(int n2) {
        if (this.j < n2) {
            this.j = n2;
        }
    }

    private void M() {
        this.a((byte)9);
        this.d((byte)45, -1);
        this.d((byte)46, -1);
    }

    private void N() {
        this.a((byte)10);
        this.h((byte)45);
        this.h((byte)46);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final byte[] a() {
        byte[] byArray;
        ByteArrayOutputStream byteArrayOutputStream = null;
        FilterOutputStream filterOutputStream = null;
        try {
            int n2;
            byteArrayOutputStream = new ByteArrayOutputStream();
            filterOutputStream = new DataOutputStream(byteArrayOutputStream);
            ((DataOutputStream)filterOutputStream).writeByte(this.n);
            ((DataOutputStream)filterOutputStream).writeShort(this.a);
            ((DataOutputStream)filterOutputStream).writeShort(this.b);
            for (n2 = 0; n2 < 4; ++n2) {
                ((DataOutputStream)filterOutputStream).writeInt(this.a[n2]);
            }
            for (n2 = 0; n2 < 4; ++n2) {
                ((DataOutputStream)filterOutputStream).writeShort(this.a[n2]);
            }
            ((OutputStream)filterOutputStream).write(this.d);
            ((OutputStream)filterOutputStream).write(this.c);
            ((OutputStream)filterOutputStream).write(this.a);
            byArray = byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            try {
                if (filterOutputStream != null) {
                    filterOutputStream.close();
                }
                if (byteArrayOutputStream == null) return null;
                byteArrayOutputStream.close();
                return null;
            }
            catch (IOException iOException2) {
                return null;
            }
        }
        catch (Throwable throwable) {
            try {
                if (filterOutputStream != null) {
                    filterOutputStream.close();
                }
                if (byteArrayOutputStream == null) throw throwable;
                byteArrayOutputStream.close();
                throw throwable;
            }
            catch (IOException iOException) {}
            throw throwable;
        }
        try {
            filterOutputStream.close();
            byteArrayOutputStream.close();
            return byArray;
        }
        catch (IOException iOException) {}
        return byArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte[] byArray) {
        ByteArrayInputStream byteArrayInputStream = null;
        FilterInputStream filterInputStream = null;
        try {
            int n2;
            byteArrayInputStream = new ByteArrayInputStream(byArray);
            filterInputStream = new DataInputStream(byteArrayInputStream);
            this.n = ((DataInputStream)filterInputStream).readByte();
            this.a = ((DataInputStream)filterInputStream).readShort();
            this.b = ((DataInputStream)filterInputStream).readShort();
            for (n2 = 0; n2 < 4; ++n2) {
                this.a[n2] = ((DataInputStream)filterInputStream).readInt();
            }
            for (n2 = 0; n2 < 4; ++n2) {
                this.a[n2] = ((DataInputStream)filterInputStream).readShort();
            }
            ((DataInputStream)filterInputStream).read(this.d);
            ((DataInputStream)filterInputStream).read(this.c);
            ((DataInputStream)filterInputStream).read(this.a);
            if (ed.a((byte)2)) {
                this.o();
            }
            if (ed.a((byte)1)) {
                this.p();
            }
        }
        catch (IOException iOException) {
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                if (byteArrayInputStream == null) return;
                byteArrayInputStream.close();
                return;
            }
            catch (IOException iOException2) {
                return;
            }
        }
        catch (Throwable throwable) {
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                if (byteArrayInputStream == null) throw throwable;
                byteArrayInputStream.close();
                throw throwable;
            }
            catch (IOException iOException) {}
            throw throwable;
        }
        try {
            filterInputStream.close();
            byteArrayInputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final void o() {
        int n2 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            if (this.a[i2] <= 0) continue;
            n2 += this.a[i2];
            this.a[i2] = 0;
        }
        this.a = (short)(this.a + n2);
    }

    public final void p() {
        byte by2;
        int n2 = 0;
        for (by2 = 0; by2 < 48; ++by2) {
            if (this.d[by2] <= 0) continue;
            n2 += this.d[by2];
            this.d[by2] = 0;
        }
        for (by2 = 0; by2 < 20; ++by2) {
            if (this.c[by2] <= 0) continue;
            n2 += this.c[by2];
            this.c[by2] = 0;
        }
        this.b = (short)(this.b + n2);
        this.b = (short)(this.b - 36);
        this.y();
        for (by2 = 0; by2 < 2; by2 = (byte)(by2 + 1)) {
            ed.a(by2, true);
        }
        this.I();
    }

    public final p a() {
        return this.a;
    }

    public final void k(byte by2) {
        this.a(new ae(-6, by2, 2));
    }

    public final void p(int n2) {
        int n3 = 0;
        int n4 = 0;
        ek ek2 = this;
        ek2.a[n4] = n3;
        n3 = 0;
        n4 = 1;
        ek2 = this;
        ek2.a[n4] = n3;
        this.k(50);
        this.r(50);
        this.b(true);
        this.v();
        ((er)this).h = (short)(this.s << 4);
        ((er)this).i = (short)(this.t << 4);
        this.E();
        this.u();
        this.a((byte)1);
    }

    public final boolean a() {
        return this.a.a();
    }

    public final boolean h() {
        return Math.max(10, 60 - this.c) < rpg.g.a(0, 99);
    }

    public final boolean g() {
        byte by2 = 11;
        ek ek2 = this;
        if (ek2.a[by2]) {
            by2 = 11;
            ek2 = this;
            int n2 = ek2.b(by2, 1);
            if (rpg.g.a(1, 99) > 100 - n2) {
                return false;
            }
        }
        return true;
    }

    public final int b(int n2) {
        int n3 = n2;
        int n4 = 7;
        ek ek2 = this;
        if (ek2.a[n4]) {
            n3 = this.b((byte)7, n2);
        }
        return n3;
    }

    public final void q(int n2) {
        int n3 = 0;
        int n4 = 0;
        if (this.a && n2 > 0) {
            n3 = this.a.a(n2);
        }
        if (this.b[1] && n2 > 0) {
            n3 += n2 * 10 / 100;
        }
        int n5 = 16;
        ek ek2 = this;
        if (ek2.a[n5]) {
            n5 = 16;
            ek2 = this;
            n4 = ek2.b((byte)n5, 1);
        }
        n5 = 17;
        ek2 = this;
        if (ek2.a[n5]) {
            n5 = 17;
            ek2 = this;
            n3 += ek2.b((byte)n5, 1);
        }
        if (this.b[3] && n2 > 0) {
            n4 += n2 * 5 / 100;
        }
        if (n3 > 0) {
            this.c(n3);
        }
        if (n4 > 0) {
            n5 = n4;
            ek2 = this;
            ek2.c((byte)1, n5);
        }
        this.F();
    }

    public final byte c() {
        byte by2 = 0;
        byte by3 = 12;
        ek ek2 = this;
        if (ek2.a[by3] && rpg.g.a(0, 99) < 25) {
            by3 = 12;
            ek2 = this;
            by2 = (byte)(0 + ek2.b(by3, 1));
        }
        return by2;
    }

    public final int c(int n2) {
        int n3 = 18;
        ek ek2 = this;
        if (ek2.a[n3]) {
            return this.b((byte)18, n2);
        }
        return n2;
    }

    public final void c(int n2, int n3) {
        if (((ar)this).b == 7 || ((ar)this).b == 6) {
            return;
        }
        if (this.b()) {
            return;
        }
        this.k = this.b[0] / n3;
        this.a((byte)6, n2);
    }

    public final void g(int n2) {
        if (((ar)this).b == 7 || ((ar)this).b == 6) {
            return;
        }
        if (this.b[5]) {
            return;
        }
        if (this.b()) {
            return;
        }
        if (!this.b) {
            this.b = true;
            this.a((byte)7, n2);
            this.f(n2);
        }
    }

    private boolean b() {
        if (ed.b == 2 && this.y > 1) {
            this.a(new aq(19));
            return true;
        }
        return false;
    }

    private void O() {
        if (((ar)this).f <= 8) {
            ((ar)this).f = (byte)(((ar)this).f << 1);
        }
    }

    private void P() {
        if (((ar)this).e > 1) {
            ((ar)this).f = (byte)4;
            return;
        }
        if (this.b[2] || this.b > 1) {
            ((ar)this).f = (byte)16;
            return;
        }
        ((ar)this).f = (byte)8;
    }

    private boolean a(int n2) {
        int n3 = 0;
        for (byte by2 = 0; by2 < 7; by2 = (byte)(by2 + 1)) {
            bx bx2 = this.a(by2);
            if (bx2 == null || bx2.f != n2) continue;
            ++n3;
        }
        return n3 > 2;
    }

    private void s(int n2) {
        switch (n2) {
            case 0: {
                this.b[0] = true;
                return;
            }
            case 1: {
                this.b[1] = true;
                return;
            }
            case 2: {
                this.b[2] = true;
                return;
            }
            case 3: {
                this.b[1] = true;
                this.b[3] = true;
                this.b[4] = true;
                return;
            }
            case 4: {
                this.b[1] = true;
                this.b[4] = true;
                this.b[5] = true;
                return;
            }
            case 5: {
                this.b[4] = true;
                this.b[6] = true;
            }
        }
    }

    public final void l(byte by2) {
        this.i = by2;
        this.a((byte)99);
    }

    public static boolean g(byte by2) {
        return by2 < 4;
    }

    protected final void x() {
        if (((ar)this).e == 0 && !((er)this).k && !((er)this).l) {
            ((ar)this).e = -1;
            this.P();
        }
    }

    public final void q() {
        if (ed.c() || ((ar)this).b == 3) {
            this.b(0);
            this.m = 0;
            this.a.a(false);
        }
        ed.e();
    }
}

