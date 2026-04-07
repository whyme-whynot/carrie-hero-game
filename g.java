/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.util.Vector;
import rpg.a;
import rpg.c;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class g
implements d {
    private byte[] b;
    byte[] a;
    private byte[] c;
    private cw[] a;
    private int d;
    public byte a;
    private er a;
    private er b;
    private er c;
    private er d;
    private final byte[] d;
    er[][] a;
    public eu[] a;
    public eu[] b;
    public eu[] c;
    bu[] a;
    private Vector a;
    public byte b;
    private byte[][] a;
    private byte[] ab;
    static int a;
    public static byte c;
    public static byte d;
    private short a;
    private short b;
    int b;
    int c;
    private static int e;
    public static boolean a;
    public static boolean b;
    private static byte e;
    private cw[] b;
    private static int[] a;
    public static boolean c;
    public boolean d = false;
    public boolean e = true;
    public static boolean f;
    private static boolean g;
    private cw[] c = new byte[2];
    private byte[] ac;
    private static cw b;
    public static cw a;
    private int f = -1;
    private int g = -1;
    private static byte[][] j;
    private int h;
    private int i;
    private Vector b;
    private static byte f;
    private static final int[] b;

    public static void a(int n2, int n3) {
        if (b == null) {
            b = cw.a("/chest_opened.png");
        }
        int n4 = b.a() / 2;
        int n5 = b.b();
        rpg.a.a.a(b, n2 - n4, n3 - n5, 0);
    }

    public g(byte by2) {
        this.a = (byte)-1;
        this.d = new byte[]{33, 55, 49, 13, 20};
        this.b = new cw[3];
        this.b = new Vector();
        this.c(-1);
        this.b = by2;
        c = false;
        this.d = false;
        this.e = true;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        e = (byte)-1;
        g g2 = this;
        this.a = null;
        g2.a = new Vector(3);
        this.a();
    }

    public final int a(int n2, int n3) {
        for (int i2 = 0; i2 < j.length; ++i2) {
            if (this.b == j[i2][0]) {
                for (int i3 = 1; i3 < j[i2].length; i3 += 3) {
                    if (n2 != j[i2][i3] || n3 != j[i2][i3 + 1]) continue;
                    return j[i2][i3 + 2];
                }
                continue;
            }
            if (this.b < j[i2][0]) break;
        }
        if (this.b == 89) {
            if (n2 == 16 && n3 == 10) {
                return 19;
            }
        } else if (this.b == 90) {
            if (n2 == 9 && n3 == 16) {
                return 20;
            }
        } else if (this.b == 92 && n2 == 10 && n3 == 13) {
            return 21;
        }
        return -1;
    }

    public final void a() {
        try {
            byte by2;
            int n2;
            boolean bl2 = false;
            int n3 = this.b;
            if (n3 < 0) {
                n3 += 256;
            }
            Object object = "/mmi/" + n3;
            object = new DataInputStream(object.getClass().getResourceAsStream((String)object));
            byte[] byArray = new byte[((FilterInputStream)object).available()];
            ((DataInputStream)object).read(byArray);
            ((FilterInputStream)object).close();
            for (n2 = 35; n2 > 0 && (by2 = ed.a(n2)) != 1; --n2) {
                if (by2 != 2) continue;
                if (ey.f) {
                    n2 = 10;
                    bl2 = true;
                    break;
                }
                n2 = 0;
                break;
            }
            if (n2 < 36 && n2 > 0) {
                if (bl2 && this.b == 8) {
                    this.f = 0;
                    this.g = 0;
                } else if (bl2 && this.b == 10) {
                    this.f = 5;
                    this.g = 10;
                } else {
                    this.f = byArray[--n2 << 1];
                    this.g = byArray[(n2 << 1) + 1];
                    if (this.f != -1 || this.g != -1) {
                        if (this.f < 0) {
                            this.f += 256;
                        }
                        if (this.g < 0) {
                            this.g += 256;
                        }
                    }
                }
            }
            System.out.println("taskX = " + this.f + " , taskY = " + this.g);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(er er2) {
        this.f(er2);
        this.c(er2);
    }

    public final void b(er er2) {
        this.g(er2);
        this.h(er2);
    }

    private final void f(er er2) {
        er2.a = this.b;
        er2.b = null;
        if (this.b != null) {
            this.b.b = er2;
        }
        this.b = er2;
        if (this.a == null) {
            this.a = this.b;
        }
    }

    private final void g(er er2) {
        er2.a = this.d;
        er2.b = null;
        if (this.d != null) {
            this.d.b = er2;
        }
        this.d = er2;
        if (this.c == null) {
            this.c = this.d;
        }
    }

    public final void c(er d2) {
        if (d2.a != null && d2.r + d2.i < d2.a.r + d2.a.i) {
            d2.a.b = d2.b;
            if (d2.b == null) {
                this.b = d2.a;
            } else {
                d2.b.a = d2.a;
            }
            er er2 = d2.a;
            while (er2 != null && d2.r + d2.i < er2.r + er2.i) {
                er2 = er2.a;
            }
            if (er2 == null) {
                er2 = d2;
                d2 = this;
                er2.b = ((g)d2).a;
                er2.a = null;
                if (((g)d2).a != null) {
                    ((g)d2).a.a = er2;
                }
                ((g)d2).a = er2;
                if (((g)d2).b == null) {
                    ((g)d2).b = ((g)d2).a;
                }
                return;
            }
            er2.b.a = d2;
            d2.b = er2.b;
            er2.b = d2;
            d2.a = er2;
            return;
        }
        if (d2.b != null && d2.r + d2.i > d2.b.r + d2.b.i) {
            d2.n = true;
            d2.b.a = d2.a;
            if (d2.a == null) {
                this.a = d2.b;
            } else {
                d2.a.b = d2.b;
            }
            er er3 = d2.b;
            while (er3 != null && d2.r + d2.i > er3.r + er3.i) {
                er3 = er3.b;
            }
            if (er3 == null) {
                this.f((er)d2);
                return;
            }
            er3.a.b = d2;
            d2.a = er3.a;
            er3.a = d2;
            d2.b = er3;
        }
    }

    private void h(er d2) {
        if (d2.a != null && d2.r + d2.i < d2.a.r + d2.a.i) {
            d2.a.b = d2.b;
            if (d2.b == null) {
                this.d = d2.a;
            } else {
                d2.b.a = d2.a;
            }
            er er2 = d2.a;
            while (er2 != null && d2.r + d2.i < er2.r + er2.i) {
                er2 = er2.a;
            }
            if (er2 == null) {
                er2 = d2;
                d2 = this;
                er2.b = ((g)d2).c;
                er2.a = null;
                if (((g)d2).c != null) {
                    ((g)d2).c.a = er2;
                }
                ((g)d2).c = er2;
                if (((g)d2).d == null) {
                    ((g)d2).d = ((g)d2).c;
                }
                return;
            }
            er2.b.a = d2;
            d2.b = er2.b;
            er2.b = d2;
            d2.a = er2;
            return;
        }
        if (d2.b != null && d2.r + d2.i > d2.b.r + d2.b.i) {
            d2.n = true;
            d2.b.a = d2.a;
            if (d2.a == null) {
                this.c = d2.b;
            } else {
                d2.a.b = d2.b;
            }
            er er3 = d2.b;
            while (er3 != null && d2.r + d2.i > er3.r + er3.i) {
                er3 = er3.b;
            }
            if (er3 == null) {
                this.g((er)d2);
                return;
            }
            er3.a.b = d2;
            d2.a = er3.a;
            er3.a = d2;
            d2.b = er3;
        }
    }

    public final byte a(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= c || n3 >= d) {
            return 0;
        }
        byte by2 = (byte)(this.a[n3 * c + n2] & 0x3F);
        n2 = by2;
        if (by2 <= 0) {
            return -1;
        }
        return (byte)n2;
    }

    public static boolean a(int n2, int n3) {
        return n2 < 0 || n3 < 0 || n2 >= c || n3 >= d;
    }

    public final void a(byte[] byArray) {
        byte by2;
        byte by3;
        int n2;
        int n3;
        int n4;
        byte by4;
        byte by5;
        int n5;
        int n6;
        f = false;
        g = false;
        eb.d();
        int n22 = 0;
        byte[] byArray2 = new byte[]{-1, -1};
        if (this.ab != null) {
            System.arraycopy(this.ab, 0, byArray2, 0, 2);
        }
        ++n22;
        this.a = byArray[0];
        if (this.ab == null) {
            this.ab = new byte[2];
        }
        ++n22;
        this.ab[0] = byArray[1];
        ++n22;
        this.ab[1] = byArray[2];
        rpg.a.c();
        this.a = new byte[2][];
        for (int i2 = 0; i2 < 2; ++i2) {
            byte by8;
            if ((by8 = byArray[n22++]) <= 0) continue;
            this.a[i2] = new byte[by8];
            System.arraycopy(byArray, n22, this.a[i2], 0, by8);
            n22 += by8;
        }
        Object object = null;
        int by9 = byArray[n22++];
        this.c = new cw[by9];
        this.ac = new byte[by9];
        int n7 = -1;
        for (n6 = 0; n6 < by9; ++n6) {
            n5 = -1;
            this.ac[n6] = byArray[n22++];
            by5 = this.ac[n6];
            if (by5 < 0) {
                by5 += 256;
            }
            by4 = by5;
            int by14 = 0;
            for (n4 = 0; n4 < this.d.length; ++n4) {
                if (by5 >= (by14 += this.d[n4])) continue;
                n5 = n4;
                by4 -= by14 - this.d[n4];
                break;
            }
            if (n7 != n5) {
                n7 = n5;
                object = new ap("/m/ob" + n7);
            }
            this.c[n6] = ((ap)object).a(by4);
        }
        rpg.a.c();
        c = byArray[n22++];
        d = byArray[n22++];
        this.a = (short)(c << 4);
        this.b = (short)(d << 4);
        this.a = new er[d][c];
        n6 = d * c;
        this.b = new byte[n6];
        System.arraycopy(byArray, n22, this.b, 0, n6);
        rpg.a.c();
        this.a = new byte[n6];
        System.arraycopy(byArray, n22 += n6, this.a, 0, n6);
        n22 += n6;
        int n8 = byArray[n22++] & 0xFF;
        if (n8 > 0) {
            this.a = new eu[n8];
            for (n4 = 0; n4 < n8; ++n4) {
                n5 = byArray[n22];
                by5 = (byte)rpg.g.a(byArray, n22 + 1);
                by4 = (byte)rpg.g.a(byArray, n22 + 3);
                n22 += 5;
                eu eu2 = new eu(this.a((byte)n5), by5, by4);
                this.f(eu2);
                this.c(eu2);
                this.a[n4] = eu2;
            }
            rpg.a.c();
        }
        if ((n3 = byArray[n22++] & 0xFF) > 0) {
            this.b = new eu[n3];
            for (int i3 = 0; i3 < n3; ++i3) {
                n5 = byArray[n22];
                by5 = (byte)rpg.g.a(byArray, n22 + 1);
                by4 = rpg.g.a(byArray, n22 + 3);
                n22 += 5;
                this.b[i3] = new eu(this.a((byte)n5), by5, by4);
            }
            rpg.a.c();
        }
        if ((n2 = byArray[n22++] & 0xFF) > 0) {
            this.c = new eu[n2];
            for (int i4 = 0; i4 < n2; ++i4) {
                n5 = byArray[n22];
                by5 = rpg.g.a(byArray, n22 + 1);
                by4 = rpg.g.a(byArray, n22 + 3);
                n22 += 5;
                this.c[i4] = new eu(this.a((byte)n5), by5, by4);
            }
            rpg.a.c();
        }
        byte by6 = byArray[n22++];
        byte[] byArray3 = new byte[by6];
        if (by6 > 0) {
            c = true;
            eq.a(by6);
            object = rpg.e.a("/en/edf");
            byte[] byArray4 = rpg.e.a("/en/np");
            byte[] byArray5 = rpg.e.a("/en/ep");
            for (n5 = 0; n5 < by6; ++n5) {
                byArray3[n5] = n4 = byArray[n22++];
                rpg.e.a(n5, n4, (byte[])object, byArray4, byArray5);
                rpg.a.c();
            }
        }
        byte by7 = byArray[n22++];
        for (by3 = 0; by3 < by7; ++by3) {
            n4 = byArray[n22 + 1];
            n7 = (n4 & 0x80) == 128 ? byArray[n22 + 3] : -1;
            for (byte by8 = 0; by8 < byArray3.length; by8 = (byte)((byte)(by8 + 1))) {
                if (byArray3[by8] != byArray[n22]) continue;
                cq.a((short)((byArray[n22 + 1] & 0x7F) << 4), (short)(byArray[n22 + 2] << 4), byArray[n22], by8);
                eq.a[by8].f = (byte)n7;
            }
            n22 += 3;
            if ((n4 & 0x80) == 128) {
                ++n22;
            }
            rpg.a.c();
        }
        ak.a_();
        by3 = byArray[n22++];
        byte[] byArray6 = new byte[by3];
        if (by3 > 0) {
            boolean bl2 = ed.a(252);
            System.arraycopy(byArray, n22, byArray6, 0, by3);
            n22 += by3;
            as.a = new t[by3];
            as.a = new byte[by3];
            as.b = new byte[by3];
            byte[] byArray7 = rpg.e.a("/en/ndf");
            byte[] byArray8 = rpg.e.a("/en/np");
            for (by4 = 0; by4 < by3; by4 = (byte)(by4 + 1)) {
                rpg.e.a(byArray7, bl2 && byArray6[by4] == 1 ? (byte)47 : byArray6[by4], by4, byArray8);
                rpg.a.c();
            }
        }
        if ((by2 = byArray[n22++]) > 0) {
            this.a = new bu[by2];
            by4 = 0;
            for (byte by10 = 0; by10 < by2; by10 = (byte)(by10 + 1)) {
                byte by11 = byArray[n22++];
                n4 = byArray[n22];
                int n9 = byArray[n22++] & 0x7F;
                byte by12 = byArray[n22++];
                for (byte by13 = 0; by13 < by3; by13 = (byte)((byte)(by13 + 1))) {
                    if (by11 != byArray6[by13]) continue;
                    by4 = by13;
                    break;
                }
                bu bu2 = new bu((short)(n9 << 4), (short)(by12 << 4), by11, by4);
                this.f(bu2);
                this.c(bu2);
                bu2.u();
                if ((n4 & 0x80) == 128) {
                    bu2.f(byArray[n22++]);
                }
                this.a[by10] = bu2;
            }
            rpg.a.c();
        }
        eb.a(byArray, n22);
        g = true;
        rpg.a.c();
        rpg.e.a(this.ab[0], this.ab[1]);
        rpg.a.c();
        this.i();
        a = 10;
    }

    public final void b() {
        this.c(0);
        rpg.a.c();
        this.c(1);
        rpg.a.c();
    }

    public final void a(byte by2, byte by3, byte by4) {
        this.b[by3 * g.c + by2] = (byte)(by4 + 1);
    }

    private final void c(int n2) {
        if (n2 < 0) {
            this.d = 0;
            this.a = null;
            this.c[0] = -1;
            this.c[1] = -1;
            return;
        }
        if (this.c[n2] != this.ab[n2]) {
            int n3;
            int n4 = n2 == 0 ? 1 : 0;
            cw[][] cwArrayArray = new cw[2][];
            cw[][] cwArrayArray2 = cwArrayArray;
            cwArrayArray[0] = null;
            cwArrayArray2[1] = null;
            if (this.c[n4] >= 0) {
                cwArrayArray2[n4] = new cw[n4 == 0 ? this.d : this.a.length - this.d];
                for (n3 = 0; n3 < cwArrayArray2[n4].length; ++n3) {
                    cwArrayArray2[n4][n3] = this.a[n3 + (n4 == 0 ? 0 : this.d)];
                }
            }
            this.a = null;
            if (this.ab[n2] >= 0) {
                ap ap2 = new ap("/m/t" + (this.ab[n2] < 10 ? "0" : "") + this.ab[n2]);
                cwArrayArray2[n2] = new cw[ap2.a()];
                ap2.a(cwArrayArray2[n2], 0);
            }
            this.d = cwArrayArray2[0] != null ? cwArrayArray2[0].length : 0;
            n3 = this.d + (cwArrayArray2[1] != null ? cwArrayArray2[1].length : 0);
            this.a = new cw[n3];
            for (n4 = 0; n4 < n3; ++n4) {
                this.a[n4] = n4 < this.d ? cwArrayArray2[0][n4] : cwArrayArray2[1][n4 - this.d];
            }
            this.c[n2] = this.ab[n2];
        }
    }

    public final void c() {
        int n2;
        Object object;
        this.h = rpg.c.c > 0 ? ed.c : ed.a;
        this.i = rpg.c.c > 0 ? ed.d : ed.b;
        int n3 = ce.g;
        int n4 = ce.h;
        if (this.h > 0) {
            this.h = 0;
        }
        if (this.i > 0) {
            this.i = 0;
        }
        if (this.h < n3 - this.a) {
            this.h = n3 - this.a;
        }
        if (this.i < n4 - this.b) {
            this.i = n4 - this.b;
        }
        if (this.h > 0) {
            this.h = n3 - this.a >> 1;
        }
        if (this.i > 0) {
            this.i = n4 - this.b >> 1;
        }
        if (this.b != 0 || this.c != 0) {
            rpg.c.k();
        } else {
            object = this;
            if (e == 2) {
                ((g)object).b(2, ((ar)ed.a).c == 4 ? 4 : 3);
            } else if (e == 1) {
                ((g)object).c(2, 2);
            }
        }
        if (this.b != 0) {
            this.h += this.b;
            this.b = 0;
        }
        if (this.c != 0) {
            this.i += this.c;
            this.c = 0;
        }
        int n5 = -this.h / 16;
        int n6 = -this.i / 16;
        int n7 = (n3 - this.h - 1) / 16;
        int n8 = (n4 - this.i - 1) / 16;
        if (n5 < 0) {
            n5 = 0;
        }
        if (n6 < 0) {
            n6 = 0;
        }
        if (n7 >= c) {
            n7 = c - 1;
        }
        if (n8 >= d) {
            n8 = d - 1;
        }
        dd dd2 = rpg.a.a;
        if (a || b) {
            object = dd2;
            ((dd)object).a(e == 1 ? 0xFFFFFF : 0);
            ((dd)object).b(0, 0, ce.g, ce.h);
            ((dd)object).a(0, 0, ce.g, ce.h);
            if (a) {
                this.a(this.h, this.i, false);
                this.a(this.h, this.i, true);
                a = false;
                return;
            }
        } else {
            dd2.b(0, 0, n3, n4);
            dd2.a(0x202020);
            dd2.a(0, 0, n3, n4);
        }
        ce.e(dd2);
        if (!b) {
            int n9;
            int n10;
            int n11;
            n2 = this.a.length;
            n4 = this.i + (n6 << 4);
            for (n11 = n6; n11 <= n8; ++n11) {
                n3 = this.h + (n5 << 4);
                for (n10 = n5; n10 <= n7; ++n10) {
                    n9 = n11 * c + n10;
                    int n12 = (this.b[n9] & 0x80) != 0 ? this.d : 0;
                    n12 = n12 + (char)(this.b[n9] & 0x7F);
                    if (n12 > 0 && --n12 < n2) {
                        dd2.a(this.a[n12], n3, n4, 20);
                    }
                    n3 += 16;
                }
                n4 += 16;
            }
            ce.e(dd2);
            if (this.c != null) {
                n11 = this.c.length;
                for (n10 = 0; n10 < n11; ++n10) {
                    this.c[n10].b(this.h, this.i);
                }
            }
            int n13 = n5;
            int n14 = n6;
            int n15 = n7;
            int n16 = n8;
            n2 = this.i;
            n8 = this.h;
            n7 = n16;
            n6 = n15;
            n5 = n14;
            n4 = n13;
            dd dd3 = dd2;
            object = this;
            n9 = ((g)object).b.size();
            if (n9 > 0) {
                ce.e(dd3);
                for (int i2 = n9 - 1; i2 >= 0; --i2) {
                    byte by2;
                    byte[] byArray = (byte[])((g)object).b.elementAt(i2);
                    if (byArray[5] <= 16 && byArray[5] % 3 != 0 || byArray[0] < n4 || byArray[0] > n6 || byArray[1] < n5 || byArray[1] > n7) continue;
                    n11 = n8 + (byArray[0] << 4);
                    n10 = n2 + (byArray[1] << 4) + 2;
                    dd3.a(rpg.e.e[0], n11, n10 + 4, 20);
                    if (byArray[2] == 1) {
                        dd3.a(rpg.e.g, n11 + 1, n10 + 2, 20);
                        continue;
                    }
                    int n17 = by2 + ((by2 = byArray[3]) == 20 ? byArray[4] : (byte)0);
                    dd3.a(rpg.e.k[n17], n11 + 8, n10 + 16 - 6, 33);
                }
            }
        }
        ce.e(dd2);
        this.a(this.h, this.i, false);
        object = this.a;
        while (object != null) {
            ((er)object).b(this.h, this.i);
            object = ((er)object).b;
        }
        object = this.c;
        while (object != null) {
            ((er)object).b(this.h, this.i);
            object = ((er)object).b;
        }
        this.a(this.h, this.i, true);
        if (b) {
            b = false;
            return;
        }
        if (this.b != null) {
            n2 = this.b.length;
            for (int i3 = 0; i3 < n2; ++i3) {
                this.b[i3].b(this.h, this.i);
            }
        }
        if (ed.d == 3 || ed.d == 4) {
            if (a > 0) {
                --a;
            }
            if (e >= 0) {
                e = (byte)(e - 1);
            }
        }
        if (!g) {
            dd2.a(0);
            dd2.a(0, 0, 10, 10);
        }
        dd dd4 = dd2;
        object = this;
        if (a > 0 && ((g)object).a != null) {
            dd4.b(255);
            n4 = a << 2;
            n5 = rpg.a.a - ce.g >> 1;
            dd4.a(0);
            dd4.a(n5, 0, ce.g, n4);
            dd4.a(n5, ce.h - n4, ce.g, n4);
            dd4.b(60);
            n6 = n4 * 6;
            n7 = 180 - (n6 >> 1);
            dd4.a(n7, n7, n7);
            dd4.a(0, ce.j - 15, rpg.a.a, 30);
            dd4.b(255);
            if (a > 6 && a < 15) {
                n6 = 0xFFFFFF;
            }
            if (((g)object).a[0] != null) {
                g.a(dd4, n6, ((g)object).a[0], rpg.a.c - a, ce.j - 3 - 7);
            }
            if (((g)object).a[1] != null) {
                g.a(dd4, n6, ((g)object).a[1], rpg.a.c + a, ce.j - 3 + 7);
            }
        }
        for (n4 = 0; n4 < 3; ++n4) {
            if (a[n4] <= 0) continue;
            int n18 = n4;
            a[n18] = a[n18] - 1;
            try {
                if (a[n4] > 0) {
                    dd4.a(((g)object).b[n4], rpg.a.c, ce.h - n4 * (((g)object).b[n4].b() + 1), 33);
                    continue;
                }
                ((g)object).b[n4] = null;
                continue;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
    }

    private static void a(dd dd2, int n2, byte[] byArray, int n3, int n4) {
        if (byArray == null) {
            return;
        }
        dd2.a(0);
        ah.a(dd2, n3 + 1, n4 - 1, byArray, 0, 1);
        if (n2 > 255) {
            n2 = 255;
        }
        dd2.a(n2, n2, n2);
        ah.a(dd2, n3, n4, byArray, 0, 1);
    }

    private byte a(byte by2) {
        if (this.ac == null) {
            return -1;
        }
        for (byte by3 = 0; by3 < this.ac.length; by3 = (byte)(by3 + 1)) {
            if (this.ac[by3] != by2) continue;
            return by3;
        }
        return -1;
    }

    public final void a(byte by2, int n2, int n3) {
        rpg.a.a.a(this.c[by2], n2, n3, 33);
    }

    final boolean b(int n2, int n3) {
        return (this.a[n3 * c + n2] & 0xC0) != 0;
    }

    final boolean c(int n2, int n3) {
        return (this.a[n3 * c + n2] & 0x80) != 0;
    }

    final boolean a(er er2, int n2, int n3) {
        return this.a[n3][n2] != null && this.a[n3][n2] != er2;
    }

    final boolean d(int n2, int n3) {
        return this.b(n2, n3) && (this.a[n3 * c + n2] & 0x3F) == 0;
    }

    public final boolean a(ar ar2, int n2, int n3) {
        for (int i2 = 0; i2 < ar2.u; ++i2) {
            if (n2 + i2 < 0 || n3 < 0 || n2 + i2 >= c - 1 || n3 + i2 >= d - 1) {
                return false;
            }
            if (!this.b(n2 + i2, n3) && !this.a((er)ar2, n2 + i2, n3)) continue;
            return false;
        }
        return true;
    }

    final boolean a(ar ar2, byte by2) {
        return this.a(ar2, ar2.s + rpg.d.U[by2], ar2.t + rpg.d.V[by2]);
    }

    final void d() {
        d d2 = this;
        int n2 = d2.a.size();
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)d2.a.elementAt(i2);
            if (bc2 == null || !bc2.a) continue;
            d2.a.removeElementAt(i2);
        }
        d2 = this.a;
        while (d2 != null) {
            if (d2 instanceof eu) {
                d2 = ((er)d2).b;
                continue;
            }
            if (d2 instanceof cq && !((er)d2).n) {
                cq cq2 = (cq)d2;
                cq2.c();
                d2 = ((er)d2).b;
                this.c(cq2);
                if (((ar)cq2).b != 7) continue;
                this.d(cq2);
                continue;
            }
            if (d2 instanceof bu && !((er)d2).n) {
                bu bu2 = (bu)d2;
                bu2.c();
                d2 = ((er)d2).b;
                this.c(bu2);
                continue;
            }
            if (((er)d2).n) {
                ((er)d2).n = false;
                d2 = ((er)d2).b;
                continue;
            }
            d2 = ((er)d2).b;
        }
        d2 = this.c;
        while (d2 != null) {
            if (d2 instanceof ak && !((er)d2).n) {
                cq cq3 = (cq)d2;
                cq3.c();
                d2 = ((er)d2).b;
                this.h(cq3);
                if (((ar)cq3).b != 7) continue;
                this.e(cq3);
                continue;
            }
            if (((er)d2).n) {
                ((er)d2).n = false;
                d2 = ((er)d2).b;
                continue;
            }
            d2 = ((er)d2).b;
        }
    }

    public final void d(er d2) {
        boolean bl2;
        if (d2 instanceof ar) {
            ((ar)d2).v();
        }
        er er2 = d2;
        d2 = this;
        er er3 = ((g)d2).a;
        while (er3 != null && !er3.equals(er2)) {
            er3 = er3.b;
        }
        if (er3 != null) {
            if (er3.a != null) {
                er3.a.b = er3.b;
            } else {
                ((g)d2).a = er3.b;
            }
            if (er3.b != null) {
                er3.b.a = er3.a;
            } else {
                ((g)d2).b = er3.a;
            }
            bl2 = true;
        } else {
            bl2 = false;
        }
    }

    public final void e(er d2) {
        boolean bl2;
        if (d2 instanceof ar) {
            ((ar)d2).v();
        }
        er er2 = d2;
        d2 = this;
        er er3 = ((g)d2).c;
        while (er3 != null && !er3.equals(er2)) {
            er3 = er3.b;
        }
        if (er3 != null) {
            if (er3.a != null) {
                er3.a.b = er3.b;
            } else {
                ((g)d2).c = er3.b;
            }
            if (er3.b != null) {
                er3.b.a = er3.a;
            } else {
                ((g)d2).d = er3.a;
            }
            bl2 = true;
        } else {
            bl2 = false;
        }
    }

    public static void a(byte by2) {
        ek ek2 = ed.a;
        ek2.r();
        if (by2 > 0) {
            ek2.a(new ae(-6, by2));
        }
    }

    public final void a(byte by2, byte by3) {
        bu bu2 = this.a[by3];
        bu2.r();
        if (by2 > 0) {
            bu2.a(new ae(-6, by2));
        }
    }

    public final void b(byte by2, byte by3) {
        bu bu2 = this.a[by2 & 0xFF];
        this.a[by2 & 0xFF].a = by3;
    }

    public final void b(int n2, int n3) {
        if (n3 % 2 == 1) {
            this.b = -n2;
            return;
        }
        this.b = n2;
    }

    public final void c(int n2, int n3) {
        if (n3 % 2 == 0) {
            this.c = n2;
            return;
        }
        this.c = -n2;
    }

    public static void a(int n2) {
        e = 1;
        a = true;
    }

    public static void b(int n2) {
        e = 0;
        b = true;
    }

    public static void e() {
        b = false;
        a = false;
    }

    public final void a(byte by2, byte by3, byte by4, byte by5) {
        if (by4 < 0 || by5 < 0 || by4 > 20 || by5 > 28) {
            return;
        }
        byte[] byArray = new byte[]{by2, by3, 0, by4, by5, 126};
        this.b.insertElementAt(byArray, 0);
    }

    public final void a(byte by2, byte by3, int n2) {
        byte[] byArray = new byte[]{by2, by3, 1, (byte)(n2 / 100), (byte)(n2 % 100), 126};
        this.b.addElement(byArray);
    }

    public final void f() {
        int n2;
        for (int i2 = n2 = this.b.size() - 1; i2 >= 0; --i2) {
            byte[] byArray = (byte[])this.b.elementAt(i2);
            if (byArray[5] > 0) {
                byArray[5] = (byte)(byArray[5] - 1);
                continue;
            }
            this.b.removeElementAt(i2);
        }
    }

    public final boolean a(byte by2, byte by3) {
        int n2 = this.b.size();
        if (n2 <= 0) {
            return false;
        }
        byte[] byArray = null;
        boolean bl2 = false;
        for (int i2 = 0; i2 < n2; ++i2) {
            byArray = (byte[])this.b.elementAt(i2);
            if (by2 != byArray[0] || by3 != byArray[1]) continue;
            if (byArray[2] == 1) {
                int n3 = byArray[3] * 100 + byArray[4];
                if (bh.j) {
                    n3 <<= 1;
                }
                ed.e(n3);
                this.b.removeElementAt(i2);
                this.a((byte)1, byArray[3], byArray[4], true);
                return true;
            }
            bl2 = true;
            bt bt2 = ed.a(byArray[3]);
            if (!bt2.a(byArray[3], byArray[4], 1)) continue;
            bt2.a(ba.a(byArray[3], byArray[4]), 1);
            this.b.removeElementAt(i2);
            this.a((byte)0, byArray[3], byArray[4], true);
            if (byArray[3] == 20) {
                ce.d = true;
            }
            return true;
        }
        if (bl2) {
            this.a(byArray[2], byArray[3], byArray[4], false);
        }
        return false;
    }

    private final void a(byte by2, byte by3, byte by4, boolean bl2) {
        byte[] byArray;
        cw cw2 = cw.a(120, 16);
        dd dd2 = cw2.a();
        dd2.a(0);
        dd2.a(0, 0, 120, 16);
        dd2.a(13682856);
        dd2.d(1, 1, 117, 13);
        dd2.a(0xFFFFFF);
        if (!bl2) {
            by3 = (byte)23;
            switch (by2) {
                case 16: {
                    by3 = (byte)21;
                    break;
                }
                case 18: {
                    by3 = (byte)22;
                }
            }
            byArray = rpg.e.g.a(by3);
        } else {
            byte[] byArray2;
            if (by2 == 1) {
                byArray2 = rpg.g.a(("" + (by3 * 100 + by4)).getBytes(), rpg.d.I);
                if (bh.j) {
                    byArray2 = rpg.g.a(byArray2, "x2".getBytes());
                }
            } else {
                ba ba2 = ba.a(by3, by4);
                byArray2 = by3 == 18 ? rpg.g.a(rpg.e.g.a(by3), ba2.a) : ba2.a;
                if (ba2 instanceof bx) {
                    dd2.a(q.c[((bx)ba2).e]);
                }
            }
            byArray = byArray2;
        }
        ah.a(dd2, 60, 1, byArray, 0, 1);
        boolean bl3 = false;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.b[i2] != null) continue;
            this.b[i2] = cw2;
            g.a[i2] = 15;
            bl3 = true;
            break;
        }
        if (!bl3) {
            this.b[0] = cw2;
            g.a[0] = 15;
        }
    }

    public final byte[] a() {
        ek ek2 = ed.a;
        byte[] byArray = new byte[4];
        byte[] byArray2 = byArray;
        byArray[0] = this.b;
        byArray2[1] = ek2.s;
        byArray2[2] = ek2.t;
        byArray2[3] = ((ar)ek2).c;
        return byArray2;
    }

    public final er a(int n2, int n3) {
        if (n2 >= 0 && n3 >= 0 && n2 < c && n3 < d) {
            return this.a[n3][n2];
        }
        return null;
    }

    public final void a(bc bc2) {
        this.a.addElement(bc2);
    }

    private void a(int n2, int n3, boolean bl2) {
        int n4;
        for (int i2 = n4 = this.a.size() - 1; i2 >= 0; --i2) {
            bc bc2 = (bc)this.a.elementAt(i2);
            if (bc2 == null) continue;
            bc2.a(n2, n3, bl2);
        }
    }

    public static final void g() {
        e = (byte)2;
    }

    public static boolean a() {
        return e > 0;
    }

    public static void h() {
        cq.B();
        eq.a();
    }

    private int a(int n2, int n3, int n4) {
        if (n3 < 0 || n4 < 0 || n3 >= c || n4 >= d) {
            return -1;
        }
        int n5 = n4;
        n4 = n3;
        g g2 = this;
        int n6 = n4 < 0 || n5 < 0 || n4 >= c || n5 >= d ? 0 : g2.a[n5 * c + n4];
        n2 = (n6 & 0x40) != 0 || (n6 & 0x80) != 0 ? b[(n2 << 1) + 1] : b[n2 << 1];
        if ((n6 & 0x3F) != 0) {
            n2 = 3767807;
        }
        return n2;
    }

    public final void a(dd dd2) {
        Object object;
        int n2 = c * f;
        int n3 = d * f;
        n2 = rpg.a.c - (n2 >> 1);
        n3 = 8 + rpg.a.b >= 300 ? ce.h - n3 >> 1 : rpg.a.b - n3 >> 1;
        int n4 = n3;
        if (ce.e || rpg.a.a) {
            object = this.b();
            int n5 = rpg.a.a - ah.a(object) >> 1;
            int n6 = n2 < n5 - 5 ? n2 : n5 - 5;
            int n7 = n4 - 15 > 0 ? n4 - 15 : 0;
            int n8 = rpg.a.c - n6 << 1;
            int n9 = 15 + a.b();
            dd2.a(0);
            dd2.a(0, 0, rpg.a.a, rpg.a.b - 33);
            dd2.a(10159117);
            dd2.a(0, 0, rpg.a.a, 15);
            dd2.a(0x777777);
            ah.a(dd2, n5 + 1, 2, object, 1);
            dd2.a(0xFFFFFF);
            ah.a(dd2, n5, 1, object, 1);
            dd2.a(a, n2, n4, 20);
            if (rpg.c.c && this.f >= 0 && this.g >= 0) {
                dd2.a(0xFF0000);
                dd2.b(n6, n7, n8, n9);
                n4 = rpg.e.p.a();
                int n10 = rpg.e.p.b();
                n5 = n2 + this.f * f;
                n6 = n3 + this.g * f;
                dd2.b(n5 + 1, n6, n4, n10);
                dd2.a(rpg.e.p, n5 + 1, n6, 20);
                dd2.b(0, 0, rpg.a.a, rpg.a.b);
            }
        }
        object = ed.a;
        dd2.a(rpg.a.e % 2 == 1 ? 0xFF0000 : 0x7F7F7F);
        dd2.a(n2 + object.s * f, n3 + object.t * f, (int)f, (int)f);
        if (++rpg.a.e > 99) {
            rpg.a.e = 0;
        }
        if (o.a != null) {
            dd2.a(o.a, rpg.a.a - o.a.a(), rpg.a.b - o.a.b(), 20);
        }
        if (!rpg.c.c || this.f == -1 && this.g == -1) {
            ce.e = false;
        }
    }

    private void i() {
        int n2 = c * f;
        int n3 = d * f;
        a = cw.a(n2, n3);
        dd dd2 = a.a();
        dd2.a(0);
        dd2.a(0, 0, n2, n3);
        int n4 = 2;
        switch (this.ab[0]) {
            case 0: 
            case 2: {
                n4 = 0;
                break;
            }
            case 1: 
            case 6: {
                n4 = 1;
            }
        }
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                int n5;
                int n6 = i2;
                int n7 = i3;
                int n8 = n4;
                g g2 = this;
                boolean bl2 = false;
                int n9 = n7 >> 1;
                int n10 = n6 >> 1;
                int n11 = g2.a(n8, n9, n10);
                if (n7 % 2 == 0 && n6 % 2 == 0) {
                    n7 = g2.a(n8, n9 - 1, n10);
                    n5 = g2.a(n8, n9, n10 - 1);
                } else if (n7 % 2 == 1 && n6 % 2 == 0) {
                    n7 = g2.a(n8, n9 + 1, n10);
                    n5 = g2.a(n8, n9, n10 - 1);
                } else if (n7 % 2 == 0 && n6 % 2 == 1) {
                    n7 = g2.a(n8, n9 - 1, n10);
                    n5 = g2.a(n8, n9, n10 + 1);
                } else {
                    n7 = g2.a(n8, n9 + 1, n10);
                    n5 = g2.a(n8, n9, n10 + 1);
                }
                if (n7 == -1) {
                    n7 = n11;
                }
                if (n5 == -1) {
                    n5 = n11;
                }
                if (n11 != n7 && n11 != n5) {
                    bl2 = true;
                }
                if (n11 == 3767807) {
                    bl2 = false;
                }
                if (bl2) {
                    n8 = ((n11 & 0xFF) + (n7 & 0xFF) + (n5 & 0xFF)) / 3;
                    n6 = ((n11 >> 8 & 0xFF) + (n7 >> 8 & 0xFF) + (n5 >> 8 & 0xFF)) / 3;
                    n5 = ((n11 >> 16 & 0xFF) + (n7 >> 16 & 0xFF) + (n5 >> 16 & 0xFF)) / 3;
                    n8 = n8 > 255 ? 255 : n8;
                    n6 = n6 > 255 ? 255 : n6;
                    n5 = n5 > 255 ? 255 : n5;
                    n11 = n8 + (n6 << 8) + (n5 << 16);
                }
                n5 = n11;
                dd2.a(n5);
                dd2.a(i3, i2, 1, 1);
            }
            if (i2 % 10 != 1) continue;
            rpg.a.c();
        }
    }

    public final byte[] b() {
        byte[] byArray = this.a[0];
        if (this.a[1] != null) {
            byArray = rpg.g.a(this.a[0], "-".getBytes());
            byArray = rpg.g.a(byArray, this.a[1]);
        }
        return byArray;
    }

    public final bu a() {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            bu bu2 = this.a[i2];
            if (bu2.g != 1) continue;
            return bu2;
        }
        return null;
    }

    static {
        e = 0;
        a = false;
        b = false;
        e = (byte)-1;
        a = new int[3];
        c = false;
        f = false;
        g = true;
        a = null;
        j = new byte[][]{{1, 3, 3, -46}, {2, 1, 4, -45}, {3, 8, 3, -44}, {14, 8, 8, -42}, {20, 5, 5, -41}, {22, 4, 22, -40}, {27, 4, 5, -39, 15, 17, -38}, {28, 16, 4, 9}, {32, 3, 5, -36}, {35, 1, 10, -18}, {40, 17, 6, -43}, {46, 33, 4, -35}, {47, 2, 1, -34}, {52, 4, 13, -33}, {54, 2, 10, -32}, {56, 4, 4, -31}, {58, 1, 27, -30}, {64, 8, 2, -29}, {69, 30, 29, -28}, {75, 3, 6, -27}, {77, 20, 10, -26}, {86, 13, 12, 77}, {96, 11, 6, -21}, {110, 3, 5, -50, 3, 20, -48, 21, 5, -49, 21, 20, -47}, {112, 3, 15, -20}, {118, 4, 17, -19}};
        f = (byte)2;
        b = new int[]{0xBFBFBF, 0x3F3F3F, 12451641, 1588281, 0xBFBFDF, 0x5F5F3F};
    }
}

