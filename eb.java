/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import rpg.a;
import rpg.b;
import rpg.c;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class eb
extends dw
implements d {
    private static eb a;
    private static byte a;
    private static byte b;
    private static byte[] a;
    private static byte[] b;
    private static short a;
    private static short b;
    private static int a;
    private static ek a;
    private static boolean a;
    private static int b;
    private static int c;
    private static byte c;
    private static int d;
    private static byte d;
    private static byte[] c;
    private static byte[] d;
    private static short c;
    private static short d;
    private static short e;
    private static short f;
    private static byte e;
    private static byte f;
    private static short g;
    private static short h;
    private static short i;
    private static bu a;
    private static byte g;
    private static byte h;
    private static byte[] ab;
    private static boolean b;
    private static byte[] ac;
    private static ey a;
    private static ey b;
    private static byte[][] a;
    private static o a;
    private static byte i;
    private static byte j;
    private static final byte[][] j;
    private static cw a;

    public static void d() {
        eb.e();
        c = 0;
        a = ed.a;
        if (ed.a != null) {
            ed.a.d = true;
        }
    }

    public static void e() {
        dw.c();
        eb.h();
        d = -1;
        d = null;
        a = null;
        g = (byte)-1;
        h = (byte)-1;
        eb.ab[0] = -1;
        b = (byte)-1;
        b = false;
        d = (byte)-1;
        i = (byte)-1;
        a = null;
        a = null;
        a = null;
        ac = null;
        c = 255;
        b = 0;
        d = (byte)-1;
    }

    private static void a(byte[] byArray) {
        ac = byArray;
        b = false;
    }

    public static final void a(byte[] byArray, int n2) {
        a = null;
        System.gc();
        Runtime.getRuntime().gc();
        a = new eb();
        a.a(byArray, n2);
    }

    protected final boolean a(byte by2, n object) {
        switch (by2) {
            case 0: {
                ((n)object).a(a, 2);
                ed.b((int)a[0], a[1]);
                return true;
            }
            case 1: {
                ((n)object).a(b, 2);
                g = b[0];
                g = (byte)(b[1] == 0 ? -1 : (int)g);
                return true;
            }
            case 6: {
                ((n)object).a(a, 2);
                return a[0] == -1 || ed.a((int)a[0]) == a[1];
            }
            case 2: {
                ((n)object).a(a, 2);
                bt bt2 = ed.a(a[0]);
                object = bt2.b();
                for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
                    ba ba2;
                    if (object[i2] < 0 || (ba2 = bt2.a((int)object[i2])) == null || ba2.a != a[0] || ba2.b != a[1] || !ba2.c()) continue;
                    return true;
                }
                break;
            }
            case 3: {
                ((n)object).a(a, 3);
                int n2 = ed.a(a[0]).a(a[0], a[1]);
                by2 = (byte)n2;
                return n2 >= a[2];
            }
            case 4: {
                ((n)object).a(a, 2);
                if (a[1] == 0) {
                    return a.a() <= a[0];
                }
                return a.a() >= a[0];
            }
            case 5: {
                by2 = (byte)((n)object).a();
                ((n)object).a(a, 1);
                if (a[0] == 0) {
                    return ed.e <= by2;
                }
                return ed.e >= by2;
            }
            case 7: {
                ((n)object).a(a, 3);
                for (int i3 = 0; i3 < 3; ++i3) {
                    if (a[i3] == -1 || ed.a(a[i3] & 0xFF)) continue;
                    return false;
                }
                return true;
            }
            case 8: {
                eb.a[0] = ((n)object).a();
                if (a[0] == 0) {
                    return ed.h == 0;
                }
                return ed.h > 0;
            }
            case 9: {
                eb.a[0] = ((n)object).a();
                return a[0] == a;
            }
            case 10: {
                g.a = 0;
                return true;
            }
        }
        return false;
    }

    protected final boolean b(byte n2, n object) {
        b = n2;
        g g2 = ed.a;
        block0 : switch (n2) {
            case 0: {
                ((n)object).a(b, 1);
                d = b[0];
                eb.g();
                if (!b) break;
                ed.c = ed.a;
                ed.d = ed.b;
                break;
            }
            case 1: {
                ((n)object).a(b, 2);
                d = (byte)-1;
                eb.g();
                eb.a((int)b[0], (int)b[1]);
                d = (byte)-2;
                break;
            }
            case 2: {
                ((n)object).a(b, 2);
                d = (byte)-1;
                eb.g();
                eb.a((int)b[0], (int)b[1]);
                d = (byte)-2;
                break;
            }
            case 3: {
                ((n)object).a(b, 2);
                n2 = j[ed.b][b[0] - 1];
                a.l((byte)n2);
                a = ek.a(n2) * b[1];
                break;
            }
            case 4: {
                ((n)object).a(b, 1);
                a.a((byte)1);
                a.c(b[0]);
                break;
            }
            case 5: {
                ((n)object).a(b, 1);
                g.a(b[0]);
                break;
            }
            case 6: {
                ((n)object).a(b, 2);
                eb.a(a, (short)(b[0] << 4), (short)(b[1] << 4));
                break;
            }
            case 7: {
                ((n)object).a(b, 1);
                if (b) {
                    ((er)eb.a).h = (short)(((er)eb.a).h + (rpg.d.U[((ar)eb.a).c] * b[0] << 4));
                    ((er)eb.a).i = (short)(((er)eb.a).i + (rpg.d.V[((ar)eb.a).c] * b[0] << 4));
                    eb.a(a, ((er)eb.a).h, ((er)eb.a).i);
                    break;
                }
                a = (short)(((er)eb.a).h + (rpg.d.U[((ar)eb.a).c] * b[0] << 4));
                b = (short)(((er)eb.a).i + (rpg.d.V[((ar)eb.a).c] * b[0] << 4));
                a.a((byte)2);
                break;
            }
            case 9: {
                ((n)object).a(b, 1);
                boolean bl2 = b[0] == 1;
                object = a;
                ((er)a).m = bl2;
                return true;
            }
            case 10: {
                ((n)object).a(b, 1);
                a.d(b[0]);
                return true;
            }
            case 8: {
                a.a((byte)0, a.f((byte)0));
                a.a((byte)1, a.f((byte)1));
                a.a((byte)3, a.f((byte)3));
                break;
            }
            case 11: {
                n2 = ((n)object).a();
                a.c(0 - n2);
                break;
            }
            case 12: {
                int n3;
                ((n)object).a(b, 9);
                int n4 = n3 = ed.h > 2 ? 2 : (int)ed.h;
                if (b[n3 * 3] != -1 && ed.a(b[n3 * 3]).a(b[n3 * 3], b[n3 * 3 + 1]) < b[n3 * 3 + 2]) {
                    eb.a(rpg.e.g.a(54));
                    return false;
                }
                if (b[n3 * 3] == -1) break;
                ed.a(b[n3 * 3]).b(b[n3 * 3], b[n3 * 3 + 1], b[n3 * 3 + 2]);
                break;
            }
            case 13: {
                n2 = ((n)object).a();
                ed.e(0 - n2);
                break;
            }
            case 14: {
                ((n)object).a(b, 1);
                a = b[0];
                break;
            }
            case 15: {
                n2 = ((n)object).a();
                a.c(n2);
                break;
            }
            case 16: {
                int n5;
                ((n)object).a(b, 9);
                int n6 = n5 = ed.h > 2 ? 2 : (int)ed.h;
                if (b[n5 * 3] == -1) break;
                ba ba2 = ba.a(b[n5 * 3], b[n5 * 3 + 1]);
                int n7 = ed.a(b[n5 * 3]).a(ba2, (int)b[n5 * 3 + 2]);
                if (n7 >= b[n5 * 3 + 2]) break;
                if (n7 > 0) {
                    ed.a(b[n5 * 3]).b(ba2.a, ba2.b, n7);
                }
                --n5;
                while (n5 >= 0) {
                    if (b[n5 * 3 + 1] > 0) {
                        ed.a(b[n5 * 3]).b(ba2.a, ba2.b, b[n5 * 3 + 1]);
                    }
                    --n5;
                }
                eb.a(rpg.e.g.a(53));
                return false;
            }
            case 17: {
                n2 = 0;
                for (int i2 = 0; i2 < 3; ++i2) {
                    if (i2 == (ed.h > 2 ? 2 : (int)ed.h)) {
                        n2 = ((n)object).a();
                        continue;
                    }
                    ((n)object).a();
                }
                ed.e(n2);
                break;
            }
            case 18: {
                byte by2 = (byte)rpg.g.a(0, 18);
                n2 = rpg.g.a(0, 183);
                int n8 = n2 = n2 < 0 ? n2 + 256 : n2;
                if (by2 <= 15) {
                    if (n2 > 28) {
                        by2 = 20;
                        n2 = 6;
                    } else {
                        object = ba.a(by2, (byte)n2);
                        if (object instanceof bx) {
                            object = (bx)object;
                            if (((bx)object).d >= a.a() + 10) {
                                by2 = 20;
                                n2 = 6;
                            }
                        }
                    }
                } else if (by2 == 16) {
                    n2 = (byte)(n2 / 16);
                } else if (by2 == 17) {
                    n2 = (byte)(n2 / 12);
                } else if (by2 == 18) {
                    n2 = (byte)(n2 / 4);
                }
                object = ba.a(by2, (byte)n2);
                if (ed.a(((ba)object).a).a((ba)object, 1) > 0) break;
                eb.a(rpg.e.g.a(53));
                return false;
            }
            case 19: {
                ((n)object).a(b, 1);
                a.h((int)b[0]);
                break;
            }
            case 20: {
                n2 = 0;
                for (int i3 = 0; i3 < 3; ++i3) {
                    if (i3 == (ed.h > 2 ? 2 : (int)ed.h)) {
                        n2 = ((n)object).b();
                        continue;
                    }
                    ((n)object).b();
                }
                a.j(n2);
                break;
            }
            case 21: {
                ((n)object).a(b, 6);
                rpg.e.a().a(b);
                break;
            }
            case 22: {
                ce.a().g();
                break;
            }
            case 23: {
                ((n)object).a(ab, 4);
                int n9 = ab[0] < 0 ? 256 + ab[0] : ab[0];
                if (n9 == ed.a.b) {
                    eb.a(a, (short)(ab[1] << 4), (short)(ab[2] << 4));
                    h = 0;
                    eb.ab[0] = -1;
                }
                return false;
            }
            case 24: {
                ((n)object).a(b, 3);
                if (b[0] >= 0) {
                    bu bu2 = ed.a.a[b[0]];
                    bu2.g(b[1]);
                    a = bu2.a((int)b[1]) * b[2];
                    break;
                }
                i = b[1];
                j = 0;
                break;
            }
            case 25: {
                ((n)object).a(b, 2);
                g2.b(b[0], b[1]);
                break;
            }
            case 26: {
                ((n)object).a(b, 2);
                eb.a(b[0], b[1], (byte)1);
                break;
            }
            case 27: {
                ((n)object).a(b, 2);
                g2.a(b[1], b[0]);
                return true;
            }
            case 28: {
                ((n)object).a(b, 3);
                bu bu3 = ed.a.a[b[0]];
                eb.a(bu3, (short)(b[1] << 4), (short)(b[2] << 4));
                break;
            }
            case 30: {
                ((n)object).a(b, 2);
                this.a(b[0], b[1]);
                break;
            }
            case 31: {
                ((n)object).a(b, 4);
                n2 = 3;
                while (true) {
                    int n10 = n2;
                    n2 = n2 - 1;
                    if (n10 <= 0) break block0;
                    this.a(b[n2], b[3]);
                }
            }
            case 32: {
                ((n)object).a(b, 2);
                bu bu4 = g2.a[b[0]];
                if (b[1] == 0) {
                    boolean bl3 = false;
                    object = bu4;
                    bu4.m = bl3;
                    bu4.v();
                } else {
                    boolean bl4 = true;
                    object = bu4;
                    bu4.m = bl4;
                    bu4.a(((er)bu4).h, ((er)bu4).i);
                    bu4.u();
                }
                return true;
            }
            case 33: {
                ((n)object).a(b, 2);
                bu bu5 = g2.a[b[0]];
                bu5.d(b[1]);
                return true;
            }
            case 29: {
                ((n)object).a(b, 2);
                bu bu6 = g2.a[b[0]];
                bu6.b(b[1] == 0 ? -1 : 0);
                return true;
            }
            case 34: {
                break;
            }
            case 35: {
                ((n)object).a(b, 2);
                eu eu2 = b[0] == 0 ? g2.a[b[1]] : (b[0] == 1 ? g2.b[b[1]] : g2.c[b[1]]);
                boolean bl5 = false;
                object = eu2;
                eu2.m = bl5;
                break;
            }
            case 36: {
                break;
            }
            case 37: {
                ((n)object).a(b, 3);
                eu eu3 = null;
                if (b[0] == 0) {
                    eu3 = g2.a[b[1]];
                } else if (b[0] == 1) {
                    eu3 = g2.b[b[1]];
                } else if (b[1] < g2.c.length) {
                    eu3 = g2.c[b[1]];
                }
                if (eu3 != null) {
                    boolean bl6 = b[2] == 1;
                    object = eu3;
                    eu3.m = bl6;
                }
                return true;
            }
            case 38: {
                eb.h();
                a = new et(null);
                break;
            }
            case 39: {
                eb.h();
                a = new bi();
                break;
            }
            case 40: {
                eb.h();
                a = new dv(null);
                break;
            }
            case 41: {
                eb.h();
                a = new co(null);
                break;
            }
            case 42: {
                ((n)object).a(b, 1);
                if (b) break;
                i = 1;
                byte by3 = b[0];
                object = this;
                ((eb)object).a(by3, (byte)-1, (byte)0);
                break;
            }
            case 43: {
                ((n)object).a(b, 3);
                if (b) break;
                i = 0;
                this.a(b[2], b[0], b[1]);
                break;
            }
            case 44: {
                ((n)object).a(b, 1);
                if (b) break;
                i = 0;
                byte by4 = b[0];
                object = this;
                ((eb)object).a(by4, (byte)-1, (byte)0);
                break;
            }
            case 45: {
                ((n)object).a(b, 1);
                ed.a.e = b[0] == 1;
                break;
            }
            case 46: {
                ((n)object).a(b, 2);
                if (b) {
                    d = -1;
                    c = b[0] == 1 ? 255 : 0;
                    break;
                }
                d = 0;
                a = b[0] == 1;
                c = b[1];
                break;
            }
            case 47: {
                ((n)object).a(b, 1);
                if (!b) {
                    d = 0;
                }
                switch (b[0]) {
                    case 0: {
                        b = 0;
                        c = 255;
                        break;
                    }
                    case 1: {
                        b = 0xFFFFFF;
                        c = 0;
                        break;
                    }
                    case 2: {
                        b = 0;
                        c = 0;
                        break;
                    }
                    case 3: {
                        b = 0;
                        c = 255;
                        break;
                    }
                    case 4: {
                        b = 0;
                        c = 255;
                        if (b) {
                            d = -1;
                            break;
                        }
                        for (n2 = 0; n2 < c.length; n2 = (int)((byte)(n2 + 1))) {
                            eb.c[n2] = (byte)rpg.g.a(-5, 5);
                        }
                        break;
                    }
                }
                break;
            }
            case 48: {
                ((n)object).a(b, 2);
                int n11 = b = b[1] == 0 ? 0 : 0xFFFFFF;
                if (b) {
                    d = -1;
                    c = b[0] == 1 ? 255 : 0;
                    break;
                }
                a = b[0] == 1;
                d = 0;
                break;
            }
            case 49: {
                break;
            }
            case 50: {
                ((n)object).a(b, 2);
                if (b) break;
                cc.c();
                break;
            }
            case 51: {
                bu bu7;
                if (g2.a != null && (bu7 = g2.a()) != null) {
                    eb.a(bu7, ((er)eb.a).h, ((er)eb.a).i);
                    bu7.b(0);
                    break;
                }
                return true;
            }
            case 52: {
                ((n)object).a(b, 1);
                bu bu8 = g2.a();
                if (bu8 != null) {
                    boolean bl7 = b[0] == 1;
                    object = bu8;
                    bu8.m = bl7;
                }
                return true;
            }
            case 53: {
                ((n)object).a(b, 2);
                n2 = b[0];
                int n12 = n2 = n2 < 0 ? n2 + 256 : n2;
                if (b[1] == 0) {
                    ed.d(n2);
                } else {
                    ed.c(n2);
                }
                dw.b();
                return true;
            }
            case 54: {
                ((n)object).a(b, 2);
                ed.a((int)b[0], b[1]);
                b = false;
                dw.b();
                return true;
            }
            case 55: {
                ((n)object).a(b, 3);
                ed.a.a(b[0], b[1], b[2]);
                break;
            }
            case 56: {
                ((n)object).a(b, 3);
                if (b[2] == 0) {
                    int n13 = b[1] * g.c + b[0];
                    ed.a.a[n13] = (byte)(ed.a.a[n13] | 0xC0);
                    break;
                }
                int n14 = b[1] * g.c + b[0];
                ed.a.a[n14] = (byte)(ed.a.a[n14] & 0xFFFFFF3F);
                break;
            }
            case 57: {
                ((n)object).a(b, 1);
                ed.a.d = b[0] == 1;
                break;
            }
            case 58: {
                ((n)object).a(b, 4);
                ed.a((int)b[1], (int)b[2], (int)b[0]);
            }
        }
        return b;
    }

    private final void a(byte by2, byte by3) {
        bu bu2 = ed.a.a[by2];
        if (b) {
            ((er)bu2).h = (short)(((er)bu2).h + (rpg.d.U[bu2.c] * by3 << 4));
            ((er)bu2).i = (short)(((er)bu2).i + (rpg.d.V[bu2.c] * by3 << 4));
            eb.a(bu2, ((er)bu2).h, ((er)bu2).i);
            return;
        }
        a = (short)(((er)bu2).h + (rpg.d.U[bu2.c] * by3 << 4));
        b = (short)(((er)bu2).i + (rpg.d.V[bu2.c] * by3 << 4));
        ((l)bu2).a = (byte)(by3 << 1);
        eb.a(by2, bu2.c, (byte)2);
    }

    protected final void a(byte n2, byte[] byArray) {
        int n3 = n2 = n2 < 0 ? n2 + 256 : n2;
        if (byArray.length > 0) {
            b = false;
            a = new byte[byArray.length][];
            int n4 = byArray[0] < 0 ? 256 + byArray[0] : byArray[0];
            byte[] byArray2 = dw.a(n4);
            boolean bl2 = false;
            if (byArray2.length != rpg.d.a_.length) {
                bl2 = true;
            } else {
                for (n4 = rpg.d.a_.length - 1; n4 >= 0; --n4) {
                    if (byArray2[n4] == rpg.d.a_[n4]) continue;
                    bl2 = true;
                    break;
                }
            }
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                n4 = byArray[i2] < 0 ? 256 + byArray[i2] : byArray[i2];
                eb.a[i2] = dw.a(n4);
            }
            a = new cf(null, dw.a(n2), a, bl2);
            if (n2 == 17 && byArray[0] == 18 && byArray[1] == 24) {
                eb.a.g = 1;
            }
        }
    }

    private static void f() {
        int n2 = rpg.a.a;
        if (a == null) {
            a = cw.a(n2, 37);
        }
        dd dd2 = a.a();
        dd2.b(0, 0, n2, 37);
        dd2.a(0);
        if (i == 0) {
            dd2.a(3, 3, n2 - 6, 31);
            dd2.a(0x3F3F3F);
            dd2.d(0, 0, n2 - 1, 36);
            dd2.d(2, 2, n2 - 5, 32);
            dd2.a(10452799);
            dd2.d(1, 1, n2 - 3, 34);
            return;
        }
        dd2.a(0, 0, n2, 37);
    }

    private void a(int n2, byte by2, byte by3) {
        eb.f();
        e = by2;
        f = by3;
        d = dw.a(n2 < 0 ? n2 + 256 : n2);
        c = 0;
        e = 0;
        d = 0;
        f = (short)d.length;
        g = (short)-1;
        h = 0;
    }

    private static boolean h() {
        short s2;
        if (a == null) {
            return false;
        }
        dd dd2 = a.a();
        int n2 = 255;
        dd dd3 = dd2;
        dd3.b(n2);
        if (e == d) {
            c = (short)(c + e);
            d = 0;
            g = (short)(g + 1);
        }
        if (g >= h + 1) {
            return false;
        }
        if (d == 0) {
            d = (short)ah.a(d, c, rpg.a.a - 20, 2);
            e = 0;
        }
        if ((e = (short)ah.a(d, c, s2 = e)) > d) {
            e = (short)(e - (e - d));
        }
        dd2.b(0, 0, a.a(), a.b());
        dd2.a(0xFFFFFF);
        if (i == 0) {
            ah.a(dd2, 12, 7 + (g - h) * 14, rpg.a.a - 20, 1, d, (int)c, (int)s2, (int)e);
        } else {
            ah.a(dd2, rpg.a.a >> 1, 7 + (g - h) * 14, rpg.a.a - 20, d, c, (int)s2, (int)e, 1);
        }
        return true;
    }

    /*
     * Unable to fully structure code
     */
    public static final boolean c() {
        block22: {
            block20: {
                block21: {
                    if (!dw.a()) {
                        ed.c((byte)3);
                        return false;
                    }
                    if (eb.a != null || eb.ac != null) {
                        return true;
                    }
                    ed.c((byte)4);
                    if (eb.b) break block20;
                    if (eb.a == null) break block21;
                    v0 = true;
                    break block22;
                }
                switch (eb.b) {
                    case 0: {
                        ** GOTO lbl79
                    }
                    case 4: 
                    case 5: 
                    case 6: {
                        ** GOTO lbl79
                    }
                    case 7: {
                        if (eb.a.h == eb.a && eb.a.i == eb.b) ** GOTO lbl22
                        eb.a.b = (byte)2;
                        v0 = true;
                        break block22;
lbl22:
                        // 1 sources

                        eb.a.a((byte)1);
                        ** GOTO lbl79
                    }
                    case 42: 
                    case 43: 
                    case 44: {
                        if (eb.d == null) ** GOTO lbl79
                        eb.h();
                        v0 = true;
                        break block22;
                    }
                    case 46: {
                        if (eb.d < 0 || eb.d >= 16) ** GOTO lbl35
                        ++eb.d;
                        v0 = true;
                        break block22;
lbl35:
                        // 1 sources

                        eb.c = (byte)-1;
                        ** GOTO lbl79
                    }
                    case 47: {
                        if (eb.b[0] != 3) ** GOTO lbl45
                        if (eb.d < 0 || eb.d >= 8) ** GOTO lbl43
                        eb.c = ++eb.d % 2 == 0 ? 255 : 0;
                        v0 = true;
                        break block22;
lbl43:
                        // 1 sources

                        eb.c = 255;
                        ** GOTO lbl79
lbl45:
                        // 1 sources

                        if (eb.b[0] != 4) ** GOTO lbl79
                        if (eb.d < 0 || eb.d >= eb.c.length >> 1) ** GOTO lbl52
                        ed.a.b = eb.c[eb.d << 1];
                        ed.a.c = eb.c[(eb.d << 1) + 1];
                        ++eb.d;
                        v0 = true;
                        break block22;
lbl52:
                        // 1 sources

                        ed.a.b = 0;
                        ed.a.c = 0;
                        eb.c = 255;
                        ** GOTO lbl79
                    }
                    case 48: {
                        if (eb.d < 0 || eb.d >= 16) ** GOTO lbl79
                        eb.c = eb.a != false ? (eb.d << 4) - 1 : (16 - ++eb.d << 4) - 1;
                        if (eb.c < 0) {
                            eb.c = 0;
                        }
                        v0 = true;
                        break block22;
                    }
                    case 30: {
                        var0 = ed.a.a[eb.b[0]];
                        if (var0.h == eb.a && var0.i == eb.b) ** GOTO lbl69
                        var0.b = (byte)2;
                        v0 = true;
                        break block22;
lbl69:
                        // 1 sources

                        var0.a((byte)1);
                        ** GOTO lbl79
                    }
                    case 24: {
                        if (eb.a == 1 && eb.b[2] > 0) {
                            var0 = ed.a.a[eb.b[0]];
                            var0.a((byte)1);
                        }
                        ** GOTO lbl79
                    }
                    case 3: {
                        if (eb.a == 1 && eb.b[1] > 0) {
                            eb.a.a((byte)1);
                        }
                    }
lbl79:
                    // 15 sources

                    default: {
                        if (eb.a <= 0 || --eb.a == 0) break;
                        v0 = true;
                        break block22;
                    }
                }
            }
            eb.b = (byte)-1;
            v0 = false;
        }
        if (!v0 && !eb.a.b()) {
            eb.b = false;
            if (eb.h >= 0) {
                rpg.e.f = null;
                var0_1 = eb.h;
                eb.h = (byte)-1;
                eb.a((byte)-1, var0_1);
                ce.c = true;
                return true;
            }
            eb.e();
            ed.c((byte)3);
            eb.a.q();
        }
        if (eb.ab[0] != -1) {
            ed.b(eb.ab[0], eb.ab[1], eb.ab[2], eb.ab[3]);
            eb.d();
            dw.a();
            return false;
        }
        ed.a.d();
        eb.a.c();
        ce.c = true;
        return true;
    }

    public static void a(dd dd2) {
        int n2;
        int n3;
        if (b) {
            return;
        }
        if (a != null) {
            ce.a().f();
            a.c(dd2);
            return;
        }
        if (d != -2) {
            eb.g();
        }
        ed.a(false, false);
        if (c >= 0) {
            int n4 = 0;
            int n5 = 0;
            n3 = 0;
            n2 = 0;
            int n6 = rpg.a.b - 33;
            int n7 = n6 / 16;
            int n8 = rpg.a.a;
            int n9 = n8 / 16;
            switch (c) {
                case 0: {
                    n3 = rpg.a.a;
                    if (b[0] == 0) {
                        n2 = d * n7;
                        break;
                    }
                    n5 = d * n7;
                    n2 = rpg.a.b;
                    break;
                }
                case 1: {
                    n3 = rpg.a.a;
                    if (b[0] == 0) {
                        n2 = rpg.a.b;
                        n5 = n6 - d * n7;
                        break;
                    }
                    n2 = n6 - d * n7;
                    break;
                }
                case 2: {
                    n2 = rpg.a.b;
                    if (b[0] == 0) {
                        n3 = d * n9;
                        break;
                    }
                    n4 = d * n9;
                    n3 = rpg.a.a;
                    break;
                }
                case 3: {
                    n2 = rpg.a.b;
                    if (b[0] == 0) {
                        n3 = rpg.a.a;
                        n4 = n8 - d * n9;
                        break;
                    }
                    n3 = n8 - d * n9;
                }
            }
            eb.b(dd2);
            dd2.a(n4, n5, n3, n2);
        }
        dd dd3 = dd2;
        if (c == 0) {
            dd3.a(b);
            dd3.b(0, 0, ce.g, rpg.a.b);
            dd3.a(0, 0, ce.g, rpg.a.b);
        } else {
            n3 = 255;
            dd dd4 = dd3;
            dd4.b(n3);
            eb.b(dd3);
            if (i < 0) {
                ed.a.c();
            }
        }
        if (c > 0) {
            dd2.a(0);
            dd2.b(0, 0, rpg.a.a, rpg.a.b);
            if (i < 0) {
                dd2.a(0, rpg.a.b - 37, rpg.a.a, 37);
                eb.b(dd2);
            } else {
                dd2.a(0, 0, rpg.a.a, rpg.a.b);
                if (j >= rpg.e.a.a(i)) {
                    j = 0;
                    if (i == 1 || i == 3) {
                        i = (byte)(i + 1);
                    }
                }
                rpg.e.a.a(i, (byte)0, j, rpg.a.a >> 1, rpg.a.b + 50 >> 1);
                j = (byte)(j + 1);
            }
        }
        if (d != null) {
            dd3 = dd2;
            int n10 = rpg.a.c - (rpg.a.a >> 1);
            n3 = i == 0 ? (short)(rpg.a.b - 37) : (short)(rpg.a.b - 33 - 37 >> 1);
            if (i > 0) {
                dd3.a(0);
                dd3.b(0, 0, rpg.a.a, rpg.a.b);
                dd3.a(0, rpg.a.b - 37, rpg.a.a, 37);
            }
            dd3.b(0, 0, rpg.a.a, rpg.a.b);
            dd3.a(a, n10, n3, 20);
            if (e >= 0) {
                if (f != 0) {
                    dd3.a(rpg.e.f[e], n10 + a.a(), n3, 40);
                } else {
                    dd3.a(rpg.e.f[e], n10, n3, 36);
                }
            }
            if (!ed.d) {
                ed.d = true;
                rpg.b.a();
                ed.f = true;
                ed.a = rpg.e.a.a(14);
            }
        }
        if (a != null) {
            if (b != null) {
                int n11 = dd2.a();
                int n12 = dd2.b();
                n3 = dd2.c();
                n2 = dd2.d();
                dd2.b(0, 0, rpg.a.a, rpg.a.b);
                b.a(dd2);
                dd2.b(n11, n12, n3, n2);
            } else if (a != null) {
                a.a(dd2);
            }
        }
        if (!b && b == null && a == null) {
            dd2.b(0, 0, rpg.a.a, rpg.a.b);
            dd2.a(rpg.e.o, rpg.a.a - 1, rpg.a.b - 1, 40);
        }
        if (ac != null) {
            bz.a(dd2, rpg.a.a - 160 >> 1, rpg.a.b - 174 - 40 >> 1, ac, 2);
        }
        dd dd5 = dd2;
        if (c > 0 && c < 255) {
            n3 = 255 - c;
            dd dd6 = dd5;
            dd6.b(n3);
            dd5.a(b);
            dd5.b(0, 0, ce.g, rpg.a.b);
            dd5.a(0, 0, ce.g, rpg.a.b);
        }
    }

    public static final boolean a(ek ek2) {
        if (((er)ek2).k || ((er)ek2).l) {
            return false;
        }
        byte by2 = ed.a.a((int)ek2.s, (int)ek2.t);
        return eb.a((byte)0, by2);
    }

    static final boolean d() {
        if (((er)eb.a).k || ((er)eb.a).l) {
            return false;
        }
        byte by2 = ed.a.a(eb.a.s + rpg.d.U[((ar)eb.a).c], eb.a.t + rpg.d.V[((ar)eb.a).c]);
        return eb.a((byte)3, by2);
    }

    public static boolean e() {
        if (ed.a(253) || ed.a(254)) {
            eb.a((byte)-1, (byte)3);
            return false;
        }
        if (a.a()) {
            ed.c((byte)4);
            a = new cd(null, rpg.d.b_, '\u0000');
            return false;
        }
        return true;
    }

    public static boolean a(int n2, int n3) {
        if (ac != null) {
            if (n2 == 8 || n3 == 53) {
                ac = null;
                eb.e();
                eb.c();
            }
            return true;
        }
        if (a != null) {
            return a.a(n2, n3);
        }
        if (b != null) {
            if (n2 == -6) {
                if (rpg.c.a.a(0)) {
                    ey.h = (byte)(ey.h + 1);
                    Object object = ey.a();
                    if (object == null) {
                        ey.f = false;
                        a = new cd(null, rpg.d.x, 1);
                        ((ey)new cd(null, rpg.d.x, 1)).g = (byte)4;
                        b = null;
                        int[][] nArrayArray = new int[][]{{-1, -1, 1000}, {20, 2, 10}, {20, 3, 10}, {20, 1, 5}};
                        object = nArrayArray;
                        eb.a(nArrayArray);
                        cs.a(62, "SMS confirm yes");
                        cs.a(62, "Got unlock");
                        cs.a(63);
                    } else {
                        b = new aj(null, (byte[])object, 1, true);
                        new aj(null, (byte[])object, 1, true).g = (byte)2;
                    }
                    rpg.b.a();
                    if (ep.a != 0L) {
                        ep.a = (int)(System.currentTimeMillis() - ep.a);
                        cs.a(65, ep.a);
                    }
                    System.out.println("SMS_TOTAL_TIME=" + ep.a);
                } else {
                    a = new cd(null, rpg.d.w, 1);
                    ((ey)new cd(null, rpg.d.w, 1)).g = (byte)3;
                    b = null;
                }
                return true;
            }
            if (n2 == -7) {
                dw.a(1);
                b = null;
                a = null;
                cs.a(63);
                return true;
            }
        } else if (a != null) {
            if (n2 == 8 || n3 == 53 || n2 == -6) {
                if (a instanceof cf) {
                    if (ey.f && eb.a.g == 1 && a.a() == 0) {
                        byte[][] byArrayArray = new byte[2][];
                        byte[][] byArrayArray2 = byArrayArray;
                        byArrayArray[0] = rpg.d.o;
                        byArrayArray2[1] = rpg.d.p;
                        b = new aj(null, ey.a(), 1, true);
                        new aj(null, ey.a(), 1, true).g = (byte)2;
                        cs.a(61, "Unlock");
                        cs.a(62, "Confirm yes");
                        return true;
                    }
                    if (eb.a.g == 2) {
                        if (a.a() == 0) {
                            if (rpg.c.a.a(0)) {
                                ey.h = (byte)(ey.h + 1);
                                byte[] byArray = ey.a();
                                if (byArray == null) {
                                    ey.f = false;
                                    a = new cd(null, rpg.d.x, 1);
                                    ((ey)new cd(null, rpg.d.x, 1)).g = (byte)4;
                                } else {
                                    byte[][] byArrayArray = new byte[2][];
                                    byte[][] byArrayArray3 = byArrayArray;
                                    byArrayArray[0] = rpg.d.o;
                                    byArrayArray3[1] = rpg.d.p;
                                    a = new cf(null, byArray, byArrayArray3, true);
                                    ((ey)new cf(null, byArray, byArrayArray3, true)).g = (byte)2;
                                }
                                rpg.b.a();
                                if (ep.a != 0L) {
                                    ep.a = (int)(System.currentTimeMillis() - ep.a);
                                    cs.a(65, ep.a);
                                }
                                System.out.println("SMS_TOTAL_TIME=" + ep.a);
                            } else {
                                a = new cd(null, rpg.d.w, 1);
                                ((ey)new cd(null, rpg.d.w, 1)).g = (byte)3;
                            }
                            return true;
                        }
                        dw.a(a.a());
                    } else {
                        dw.a(a.a());
                    }
                } else if (eb.a.g == 3) {
                    eb.a.g = 0;
                    dw.a(1);
                } else if (eb.a.g == 4) {
                    eb.a.g = 0;
                    dw.a(0);
                } else {
                    if (a.a() == 0) {
                        a.p(50);
                    }
                    eb.e();
                    ed.c((byte)3);
                    a.q();
                }
                a = null;
                return true;
            }
            return a.a(n2, n3);
        }
        if (b) {
            return true;
        }
        if (n3 == -7) {
            c = 255;
            n3 = 255;
            Object object = dd.a();
            ((dd)object).b(n3);
            if (b != null || a != null) {
                return true;
            }
            if (ed.d) {
                b = true;
            }
            object = a;
            switch (b) {
                case 7: {
                    eb.a(a, a, b);
                    a.a((byte)1);
                    break;
                }
                case 30: {
                    object = ed.a.a[b[0]];
                    eb.a((ar)object, a, b);
                    ((bu)object).a((byte)1);
                }
            }
            b = (byte)-1;
            d = null;
            return true;
        }
        switch (b) {
            case 42: 
            case 43: 
            case 44: {
                if (!o.f(n2, n3)) break;
                if (e < d) {
                    while (eb.h()) {
                    }
                    break;
                }
                if (c >= f) {
                    d = null;
                    break;
                }
                if (g < h + 1) break;
                h = (short)(h + 1);
                eb.f();
            }
        }
        return true;
    }

    public static final boolean f() {
        ek ek2 = ed.a;
        if (((er)ek2).k || ((er)ek2).l) {
            return false;
        }
        byte by2 = ed.a.a((int)ek2.s, (int)ek2.t);
        if (eb.a((byte)1, by2)) {
            return true;
        }
        by2 = ed.a.a(ek2.s + rpg.d.U[((ar)ek2).c], ek2.t + rpg.d.V[((ar)ek2).c]);
        if (eb.a((byte)2, by2)) {
            return true;
        }
        if (g.c) {
            return false;
        }
        boolean bl2 = true;
        byte by3 = ((ar)ek2).c;
        er er2 = ek2;
        if ((er2 = er2.a((byte)0, by3, (byte)1)) != null && er2 instanceof bu) {
            by2 = ((bu)er2).b();
        }
        if (by2 > 0 && by2 <= 127 && eb.a((byte)2, by2)) {
            if (er2 != null) {
                by2 = rpg.d.aa[((ar)eb.a).c];
                a = (bu)er2;
                a.e(by2);
            }
            return true;
        }
        return false;
    }

    public static final boolean a(byte by2) {
        b = false;
        return eb.a((byte)-1, by2);
    }

    public static final boolean g() {
        if (g >= 0 || ed.a.a >= 0) {
            cc.c();
        }
        eb.d();
        if (ed.a.b == 60 || ed.a.b == 61) {
            rpg.e.a(ed.a.b - 60);
            i = 0;
            j = 0;
        }
        g = (byte)-1;
        boolean bl2 = eb.a((byte)-1, (byte)0);
        if (g >= 0 || ed.a.a >= 0) {
            cc.a = true;
            cc.b(g >= 0 ? g : ed.a.a, true);
        }
        g = (byte)-1;
        cc.a = 0L;
        return bl2;
    }

    private static final boolean a(byte by2, byte by3) {
        if (by3 < 0) {
            return false;
        }
        a = by2;
        if (a.a(by3)) {
            a.q();
            eb.c();
            return true;
        }
        return false;
    }

    private static void a(byte by2, byte by3, byte by4) {
        bu bu2 = ed.a.a[by2];
        if (by3 > 0) {
            bu2.c(by3);
        }
        if (by4 != 0) {
            bu2.a(by4);
        }
    }

    private static void a(int n2, int n3) {
        ed.a = -(n2 << 4) + rpg.a.c;
        ed.b = -(n3 << 4) + rpg.a.d;
    }

    private static void g() {
        if (d == -1) {
            ed.c();
            return;
        }
        bu bu2 = ed.a.a[d];
        ed.a = ce.i - ((er)bu2).h;
        ed.b = ce.j - ((er)bu2).i;
    }

    private static void a(ar ar2, short s2, short s3) {
        ar2.v();
        ar2.a((byte)1);
        ar2.a(s2, s3);
        ar2.E();
        ar2.u();
        ed.a.c(ar2);
    }

    private static void h() {
        b = false;
        c = 255;
        b = 0;
    }

    private static void b(dd dd2) {
        dd2.b(0, 0, rpg.a.a, rpg.a.b - 37);
    }

    public static void a(int[][] nArray) {
        if (nArray == null || nArray.length <= 0) {
            return;
        }
        try {
            byte[] byArray;
            int n2;
            int n3;
            Object object = rpg.b.b();
            if (object == null) {
                object = new byte[6];
                rpg.g.a(0, (byte[])object, 0);
                object[4] = 84;
                object[5] = 0;
                rpg.b.b((byte[])object);
            }
            int n4 = 0;
            int n5 = rpg.g.a((byte[])object, 0);
            n4 += 4;
            ++n4;
            int n6 = object[4];
            byte by2 = (byte)((n6 - 1) / 28 + 1);
            if (by2 <= 0) {
                by2 = 1;
            }
            bt[] btArray = new bt[by2];
            int n7 = 0;
            while (n6 > 0) {
                n3 = Math.min(28, n6);
                n6 -= n3;
                btArray[n7++] = new bt((byte)n3);
            }
            ++n4;
            n3 = object[5];
            n7 = 0;
            for (n2 = 0; n2 < n3; ++n2) {
                n6 = object[n4++];
                byArray = new byte[n6];
                System.arraycopy(object, n4, byArray, 0, n6);
                n4 += n6;
                ba ba2 = ba.a(byArray);
                if (ba2 == null) continue;
                btArray[n7].a(ba2, (int)ba2.c);
                if (btArray[n7].a() < btArray[n7].a) continue;
                ++n7;
            }
            block4: for (n2 = 0; n2 < nArray.length; ++n2) {
                if (nArray[n2][0] < 0) {
                    n5 += nArray[n2][2];
                    continue;
                }
                object = ba.a((byte)nArray[n2][0], (byte)nArray[n2][1]);
                for (n4 = 0; n4 < 3; ++n4) {
                    if (!btArray[n4].a((byte)nArray[n2][0], (byte)nArray[n2][1], nArray[n2][2])) continue;
                    btArray[n4].a((ba)object, nArray[n2][2]);
                    continue block4;
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            object = dataOutputStream;
            dataOutputStream.writeInt(n5);
            ((DataOutputStream)object).writeByte(84);
            n3 = 0;
            for (n4 = 0; n4 < 3; ++n4) {
                n3 = (byte)(n3 + btArray[n4].a());
            }
            ((DataOutputStream)object).writeByte(n3);
            for (n4 = 0; n4 < 3; ++n4) {
                int n8 = btArray[n4].a();
                for (n5 = 0; n5 < n8; ++n5) {
                    ba ba3 = btArray[n4].a(n5);
                    if (ba3 == null) continue;
                    byArray = ba.a(ba3);
                    ((DataOutputStream)object).writeByte(byArray.length);
                    ((OutputStream)object).write(byArray);
                }
            }
            rpg.b.b(byteArrayOutputStream.toByteArray());
            ((FilterOutputStream)object).close();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    static {
        a = (byte)-1;
        b = (byte)-1;
        a = new byte[5];
        b = new byte[9];
        a = 0;
        a = null;
        a = false;
        b = 0;
        c = 255;
        c = (byte)-1;
        d = -1;
        d = (byte)-1;
        c = new byte[6];
        d = null;
        c = 0;
        d = 0;
        e = 0;
        f = 0;
        e = 0;
        f = 0;
        g = 0;
        h = 0;
        i = 0;
        a = null;
        g = (byte)-1;
        h = (byte)-1;
        ab = new byte[4];
        b = false;
        ac = null;
        a = null;
        b = null;
        a = null;
        a = null;
        i = (byte)-1;
        j = (byte)-1;
        j = new byte[][]{{16, 17, 18, 19}, {20, 21, 22, 23}, {20, 21, 22, 23}, {20, 21, 22, 23}, {14, 15, 16, 17}, {19, 20, 21, 22}};
        a = null;
    }
}

