/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class dw {
    private static cp a = null;
    private static cp b = null;
    private static dt a = null;
    private static n a = null;
    private static byte[] a = null;
    private static int a = 0;
    private static byte[][] a = null;
    private static boolean a = false;

    public final int a(byte[] object, int n2) {
        dw.a();
        a = null;
        a = new dt(this);
        a = new cp(this);
        b = new cp(this);
        n2 = a.a((byte[])object, n2, 1);
        n2 = b.a((byte[])object, n2, 2);
        int n3 = object[n2] < 0 ? 256 + object[n2] : object[n2];
        ++n2;
        a = null;
        if (n3 > 0) {
            int n4;
            a = new byte[n3][];
            for (n4 = 0; n4 < n3; ++n4) {
                int n5 = object[n2] < 0 ? 256 + object[n2] : object[n2];
                ++n2;
                dw.a[n4] = new byte[n5];
            }
            for (n4 = 0; n4 < n3; ++n4) {
                System.arraycopy(object, n2, a[n4], 0, a[n4].length);
                n2 += a[n4].length + 1;
            }
        }
        object = a;
        a.a = 0;
        return n2;
    }

    public static void a() {
        a = null;
        b = null;
        a = null;
        a = null;
        a = null;
        a = 0;
        a = null;
        a = false;
    }

    protected static boolean a() {
        return a != null && b != null && a != null;
    }

    protected static void b() {
        a = true;
    }

    public static final byte[] a(int n2) {
        if (a == null) {
            return d.v;
        }
        if (n2 >= a.length) {
            return d.v;
        }
        return a[n2];
    }

    public static final void c() {
        a = null;
    }

    protected static final void a(int n2) {
        a.a(a);
        a = n.a(dw.b.a);
        int n3 = a;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 += a[i2] < 0 ? 256 + a[i2] : a[i2];
        }
        a.a(n3, n3 + (a[n2] < 0 ? 256 + a[n2] : a[n2]));
        a = null;
    }

    private final boolean a(n n2) {
        boolean bl2 = false;
        while (!n2.a()) {
            byte by2 = n2.a();
            if (by2 >= 0 && by2 < dw.b.a) {
                n n3 = n.a(dw.b.a);
                n3.a(dw.b.a[by2], (int)dw.b.a[by2 + 1]);
                a.a(n3);
                bl2 = true;
                continue;
            }
            if (by2 == -1) {
                int n4;
                int n5 = n2.a();
                byte[] byArray = new byte[n5];
                for (n4 = 0; n4 < n5; ++n4) {
                    byArray[n4] = n2.a();
                }
                n n6 = n.a(n2);
                int n7 = n2.a();
                int n8 = n2.a();
                for (n4 = 0; n4 < n5; ++n4) {
                    n8 += byArray[n4];
                }
                for (n4 = 0; n4 < n5; ++n4) {
                    n6.a(n7, n7 + byArray[n4]);
                    if (this.a(n6)) {
                        bl2 = true;
                        break;
                    }
                    n7 += byArray[n4];
                }
                n2.a(n8);
                continue;
            }
            if (this.a((byte)(-2 - by2), n2)) continue;
            return bl2;
        }
        return bl2;
    }

    public final boolean a(int n2) {
        if (a == null || b == null) {
            return false;
        }
        if (a != null) {
            return false;
        }
        if (n2 >= dw.a.a.length - 1 || n2 < 0) {
            return false;
        }
        n n3 = dw.a.a;
        n3.a(dw.a.a[n2], (int)dw.a.a[n2 + 1]);
        this.a(n3);
        return dw.a.a > 0;
    }

    public final boolean b() {
        if (a == null || b == null) {
            return false;
        }
        if (a != null) {
            return true;
        }
        do {
            boolean bl2;
            block13: {
                int n2;
                Object object;
                if (a == null) {
                    n n3;
                    object = a;
                    if (((dt)object).a > 0) {
                        n n4 = ((dt)object).a[0];
                        for (n2 = 1; n2 < ((dt)object).a; ++n2) {
                            ((dt)object).a[n2 - 1] = ((dt)object).a[n2];
                        }
                        ((dt)object).a[((dt)object).a - 1] = null;
                        --((dt)object).a;
                        n3 = n4;
                    } else {
                        n3 = a = null;
                    }
                }
                if (a == null) continue;
                object = this;
                byte by2 = 0;
                n n5 = a;
                while (!n5.a()) {
                    byte by3 = n5.a();
                    n2 = 0;
                    if (by3 == -1) {
                        by2 = n5.a();
                        n2 = n5.a();
                    }
                    if (n2 == 0) {
                        if (((dw)object).b(by3, n5)) continue;
                        bl2 = false;
                    } else {
                        byte[] byArray = new byte[n2];
                        a = new byte[n2];
                        int n6 = 0;
                        for (int i2 = 0; i2 < n2; ++i2) {
                            byArray[i2] = n5.a();
                            dw.a[i2] = n5.a();
                            n6 += a[i2] < 0 ? 256 + a[i2] : a[i2];
                        }
                        a = n5.a();
                        ((dw)object).a(by2, byArray);
                        n5.a(n5.a() + n6);
                        bl2 = false;
                    }
                    break block13;
                }
                a = null;
                bl2 = true;
            }
            if (bl2) continue;
            return true;
        } while (dw.a.a > 0);
        if (a) {
            a = false;
            return this.a(1);
        }
        return false;
    }

    protected abstract boolean a(byte var1, n var2);

    protected abstract boolean b(byte var1, n var2);

    protected abstract void a(byte var1, byte[] var2);
}

