/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.b;
import rpg.c;
import rpg.d;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class ci
extends m {
    private static final cw b = cw.a("/mtx.png");
    private static cw[] a = new cw[6];
    public static boolean e = false;
    private ba a;
    private byte[] a = null;
    private static int e;
    private static int f;
    private static int g;

    public ci(o o2) {
        super(o2, (byte)6);
        e = false;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            if (((o)this).a == 6 && n2 == -7) {
                ed.d = (byte)3;
                bh.a().g();
                if (n2 == -7) {
                    ed.a.b();
                    bh.g = false;
                }
                cs.a(63);
            } else if ((((o)this).a == 7 || ((o)this).a == 8) && n2 == -7) {
                bh.g = false;
                ((o)this).a.a((byte)-1, (byte)-1);
            }
            return true;
        }
        if (o.g(n2, n3)) {
            if (((o)this).b != null) {
                this.c();
            } else if (bh.g) {
                bh.g = false;
                ed.a((byte)7, (byte)0);
            } else {
                ((o)this).a.c();
            }
            cs.a(63);
            e = 34;
            return true;
        }
        if (o.f(n2, n3)) {
            ci ci2 = this;
            switch (((o)ci2).a) {
                case 0: {
                    if (e) {
                        ((o)ci2).b = new cd((o)ci2, rpg.d.O, 1);
                        break;
                    }
                    ((o)ci2).b = new aj((o)ci2, ci2.a((byte)0, (byte)0), 3, true);
                    cs.a(62, "Buy money");
                    cs.a(62, "Confirm yes");
                    break;
                }
                case 1: {
                    if (bh.i) {
                        ((o)ci2).b = new cd((o)ci2, ci2.a((byte)1, (byte)1), 1);
                        break;
                    }
                    ((o)ci2).b = new aj((o)ci2, ci2.a((byte)0, (byte)1), 3, true);
                    cs.a(62, "Double EXP");
                    cs.a(62, "Confirm yes");
                    break;
                }
                case 2: {
                    if (bh.j) {
                        ((o)ci2).b = new cd((o)ci2, ci2.a((byte)1, (byte)2), 1);
                        break;
                    }
                    ((o)ci2).b = new aj((o)ci2, ci2.a((byte)0, (byte)2), 3, true);
                    cs.a(62, "Double money drop");
                    cs.a(62, "Confirm yes");
                    break;
                }
                case 3: {
                    if (bh.h) {
                        ((o)ci2).b = new cd((o)ci2, ci2.a((byte)1, (byte)3), 1);
                        break;
                    }
                    ((o)ci2).b = new aj((o)ci2, ci2.a((byte)0, (byte)3), 3, true);
                    cs.a(62, "Portable shop");
                    cs.a(62, "Confirm yes");
                    break;
                }
                case 4: {
                    if (e) {
                        ((o)ci2).b = new cd((o)ci2, rpg.d.O, 1);
                        break;
                    }
                    if (ed.a == null || ed.a.a() >= 99) {
                        ((o)ci2).b = new cd((o)ci2, rpg.d.Q, 1);
                        break;
                    }
                    ((o)ci2).b = new aj((o)ci2, ci2.a((byte)0, (byte)4), 3, true);
                    cs.a(62, "Directly level up");
                    cs.a(62, "Confirm yes");
                    break;
                }
                case 5: {
                    if (e) {
                        ((o)ci2).b = new cd((o)ci2, rpg.d.O, 1);
                        break;
                    }
                    ((o)ci2).b = new dv((o)ci2, true);
                    break;
                }
                default: {
                    return false;
                }
            }
            ((o)ci2).a = true;
            return true;
        }
        if (n3 == 50 || n2 == 1) {
            if (((o)this).a > 0) {
                ((o)this).a = (byte)(((o)this).a - 1);
            }
            if (e >= 34 - (6 - f) * 42 && ((o)this).a <= 6 - f) {
                e = -((o)this).a * 42 + 34;
            }
            return true;
        }
        if (n3 == 56 || n2 == 6) {
            if (((o)this).a < 5) {
                ((o)this).a = (byte)(((o)this).a + 1);
            }
            if (e > 34 - (6 - f) * 42) {
                e = -((o)this).a * 42 + 34;
            }
            return true;
        }
        return true;
    }

    private byte[] a(byte by2, byte by3) {
        if (by2 == 2) {
            return rpg.d.w;
        }
        if (by2 == 0) {
            byte[][] byArrayArray = new byte[4][];
            if (((o)this).a == 7) {
                by3 = 0;
            } else if (((o)this).a == 8) {
                by3 = (byte)5;
            }
            byArrayArray[0] = rpg.d.f[by3];
            Object object = rpg.c.a.a(by3 + 1);
            byArrayArray[1] = ("" + object[0]).getBytes();
            byArrayArray[2] = ("" + object[1]).getBytes();
            byArrayArray[3] = ("" + object[0] / object[1]).getBytes();
            if (((o)this).a == 5 || ((o)this).a == 8) {
                object = new byte[rpg.d.d.length][];
                for (int i2 = 1; i2 < ((byte[])object).length; ++i2) {
                    object[i2] = (byte)rpg.d.d[i2];
                }
                object[0] = (byte)rpg.d.P;
                byArrayArray[0] = this.a.a;
                if (((o)this).a == 8) {
                    byte[] byArray = ci.a((byte[][])object, byArrayArray);
                    return rpg.g.a(rpg.d.S, byArray);
                }
                return ci.a((byte[][])object, byArrayArray);
            }
            if (((o)this).a == 7) {
                return rpg.g.a(rpg.d.R, ci.a(rpg.d.d, byArrayArray));
            }
            return ci.a(rpg.d.d, byArrayArray);
        }
        if (by2 == 3) {
            if (((o)this).a == 5) {
                return this.a;
            }
            if (((o)this).a == 4) {
                byte[][] byArrayArray = new byte[1][];
                byte[][] byArrayArray2 = byArrayArray;
                byArrayArray[0] = ("" + (ed.a.a() + 5 > 99 ? 99 : ed.a.a() + 5)).getBytes();
                byte[] byArray = ci.a(rpg.d.i, byArrayArray2);
                return byArray;
            }
            if (((o)this).a == 7) {
                by3 = 0;
            } else if (((o)this).a == 8) {
                return this.a;
            }
            byte[][] byArrayArray = new byte[1][];
            byte[][] byArrayArray3 = byArrayArray;
            byArrayArray[0] = rpg.d.f[by3];
            byte[] byArray = ci.a(rpg.d.e, byArrayArray3);
            return byArray;
        }
        if (by2 == 1) {
            byte[][] byArrayArray = new byte[1][];
            byte[][] byArrayArray4 = byArrayArray;
            byArrayArray[0] = rpg.d.f[by3];
            return ci.a(rpg.d.b, byArrayArray4);
        }
        return null;
    }

    public final void a(byte[] byArray, int n2, ba ba2) {
        this.c();
        if (n2 == 0) {
            ((o)this).b = new cd((o)this, byArray, 1);
            return;
        }
        if (n2 == 1) {
            this.a = ba2;
            this.a = byArray;
            ((o)this).b = new aj((o)this, this.a((byte)0, (byte)5), 3, true);
            cs.a(62, "Directly combination");
            cs.a(62, "Confirm yes");
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 3 && by3 == 0) {
            by2 = ((o)this).a;
            if (((o)this).a == 7) {
                by2 = 0;
            } else if (((o)this).a == 8) {
                by2 = (byte)5;
            }
            if (!rpg.c.a.a(by2 + 1)) {
                ((o)this).b = new cd((o)this, this.a((byte)2, ((o)this).a), 1);
                return;
            }
            ((o)this).b = new cd((o)this, this.a((byte)3, ((o)this).a), 1);
            switch (((o)this).a) {
                case 0: {
                    ed.e += 20000;
                    ed.l();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got money");
                    cs.a(63);
                    break;
                }
                case 1: {
                    bh.i = true;
                    rpg.b.a();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got double exp");
                    cs.a(63);
                    break;
                }
                case 2: {
                    bh.j = true;
                    rpg.b.a();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got double money drop");
                    cs.a(63);
                    break;
                }
                case 3: {
                    bh.h = true;
                    rpg.b.a();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got portable shop");
                    cs.a(63);
                    break;
                }
                case 5: {
                    ed.a(this.a.a).a(this.a, 1);
                    ed.l();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got directly combination");
                    cs.a(63);
                    break;
                }
                case 4: {
                    ed.a.g();
                    ed.k();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got directly level up");
                    cs.a(63);
                    break;
                }
                case 6: {
                    ed.d = (byte)3;
                    bh.a().g();
                    ed.a.d();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got resurrect");
                    cs.a(63);
                    break;
                }
                case 7: {
                    ed.e += 20000;
                    ed.l();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got virtual currency");
                    cs.a(63);
                    break;
                }
                case 8: {
                    ed.a(this.a.a).a(this.a, 1);
                    ed.l();
                    cs.a(62, "SMS confirm yes");
                    cs.a(62, "Got directly combination");
                    cs.a(63);
                    break;
                }
            }
            if (ep.a != 0L) {
                ep.a = (int)(System.currentTimeMillis() - ep.a);
                cs.a(65, ep.a);
            }
            System.out.println("SMS_TOTAL_TIME=" + ep.a);
            return;
        }
        if (by2 == 1 && (((o)this).a == 7 || ((o)this).a == 8)) {
            ((o)this).a.a((byte)-2, (byte)-2);
            return;
        }
        if (((o)this).a != 6) return;
        if (by2 != 1) return;
        ((o)this).b = new aj((o)this, this.a((byte)0, (byte)6), 3, true);
    }

    public final void a() {
        ((o)this).a = (byte)6;
        ((o)this).b = new aj((o)this, this.a((byte)0, (byte)6), 3, true);
        cs.a(61, "Resurrect");
        cs.a(62, "Confirm yes");
        ek.d = false;
    }

    public final void g() {
        ((o)this).a = (byte)7;
        ((o)this).b = new aj((o)this, this.a((byte)0, (byte)7), 3, true);
    }

    public final void a(byte[] byArray, ba ba2) {
        ((o)this).a = (byte)8;
        this.a = ba2;
        this.a = byArray;
        ((o)this).b = new aj((o)this, this.a((byte)0, (byte)8), 3, true);
        cs.a(62, "Directly combination");
        cs.a(62, "Confirm yes");
    }

    protected final void a(dd dd2) {
        if (((o)this).a < 6) {
            int n2;
            int n3;
            dd2.a(0);
            dd2.b(0, 0, rpg.a.a, rpg.a.b);
            dd2.b(255);
            dd2.a(0, 0, rpg.a.a, rpg.a.b);
            if (rpg.e.k != null) {
                n3 = rpg.e.k.a();
                g = rpg.e.k.b();
                for (n2 = 0; n2 < rpg.a.a; n2 += n3) {
                    dd2.a(rpg.e.k, n2, 1, 20);
                    dd2.a(rpg.e.k, n2, rpg.a.b - 1, 36);
                }
            }
            n3 = e;
            n2 = n3 + 21;
            int n4 = rpg.a.a - 48 - 8;
            dd2.b(0, 34, rpg.a.a, rpg.a.b - 68);
            for (int i2 = 0; i2 < 6; ++i2) {
                int n5;
                dd2.a(b, 0, n3, 20);
                dd2.a(a[i2], 24, n2, 3);
                if (i2 == ((o)this).a) {
                    dd2.b(40);
                    dd2.a(0xFFFF00);
                    dd2.a(0, n3, rpg.a.a, 42);
                    dd2.b(255);
                }
                dd2.a(0xFFFFFF);
                ah.a(dd2, 48, n3 + 6, n4, rpg.d.g[i2], 0, 0, rpg.d.g[i2].length, 4);
                int n6 = i2;
                switch (n6) {
                    case 1: {
                        if (bh.i) {
                            n5 = 1;
                            break;
                        }
                        n5 = 0;
                        break;
                    }
                    case 2: {
                        if (bh.j) {
                            n5 = 1;
                            break;
                        }
                        n5 = 0;
                        break;
                    }
                    case 3: {
                        if (bh.h) {
                            n5 = 1;
                            break;
                        }
                        n5 = 0;
                        break;
                    }
                    case 5: {
                        n5 = 0;
                        break;
                    }
                    case 4: {
                        if (e || ed.a != null && ed.a.a() < 99) {
                            n5 = 0;
                            break;
                        }
                        n5 = 1;
                        break;
                    }
                    default: {
                        n5 = n6 = 0;
                    }
                }
                if (n5 == 0) {
                    dd2.a(65535);
                    Object object = rpg.c.a.a(i2 + 1);
                    object = "" + object[0];
                    byte[][] byArrayArray = new byte[1][];
                    byte[][] byArrayArray2 = byArrayArray;
                    byArrayArray[0] = object.getBytes();
                    object = ci.a(rpg.d.h, byArrayArray2);
                    ah.a(dd2, rpg.a.a - 2 - ah.b(object, 0, n4), n3 + 42 - ah.a - 4, n4, object, 0, 0, ((byte[])object).length, 4);
                } else {
                    dd2.a(0x888888);
                    ah.a(dd2, rpg.a.a - 2 - ah.b(rpg.d.y, 0, n4), n3 + 42 - ah.a - 4, n4, rpg.d.y, 0, 0, rpg.d.y.length, 4);
                }
                n3 += 42;
                n2 += 42;
            }
            if (f != 6) {
                dd2.a(16765952);
                if (e == 34) {
                    dd2.b(rpg.a.c - 8, rpg.a.b - g, 16, 8);
                    dd2.a(rpg.a.c - 8, rpg.a.b - g, rpg.a.c + 8, rpg.a.b - g, rpg.a.c, rpg.a.b - g + 8);
                } else if (e < 34 && e > 34 - (6 - f) * 42) {
                    dd2.b(rpg.a.c - 8, g - 8, 16, 8);
                    dd2.a(rpg.a.c - 8, g, rpg.a.c + 8, g, rpg.a.c, g - 8);
                    dd2.b(rpg.a.c - 8, rpg.a.b - g, 16, 8);
                    dd2.a(rpg.a.c - 8, rpg.a.b - g, rpg.a.c + 8, rpg.a.b - g, rpg.a.c, rpg.a.b - g + 8);
                } else if (e == 34 - (6 - f) * 42) {
                    dd2.b(rpg.a.c - 8, g - 8, 16, 8);
                    dd2.a(rpg.a.c - 8, g, rpg.a.c + 8, g, rpg.a.c, g - 8);
                }
                dd2.b(0, 0, rpg.a.a, rpg.a.b);
            }
        } else {
            rpg.a.a = true;
        }
        o.a(dd2, 3);
    }

    public static byte[] a(byte[][] byArray, byte[][] byArray2) {
        if (byArray == null || byArray2 == null || byArray.length != byArray2.length + 1) {
            return null;
        }
        byte[] byArray3 = byArray[0];
        for (int i2 = 0; i2 < byArray2.length; ++i2) {
            if (byArray2[i2] != null) {
                byArray3 = rpg.g.a(byArray3, byArray2[i2]);
            }
            if (byArray[i2 + 1] == null) continue;
            byArray3 = rpg.g.a(byArray3, byArray[i2 + 1]);
        }
        return byArray3;
    }

    static {
        for (int i2 = 0; i2 < 6; ++i2) {
            ci.a[i2] = cw.a("/mtx" + i2 + ".png");
        }
        e = 34;
        f = (rpg.a.b - 68) / 42;
    }
}

