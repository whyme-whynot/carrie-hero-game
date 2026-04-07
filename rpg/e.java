/*
 * Decompiled with CFR 0.152.
 */
package rpg;

import java.io.IOException;
import java.io.InputStream;
import rpg.a;
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class e
implements d {
    private static e a = new e();
    public static cx a;
    public static cx b;
    public static cx c;
    public static cx d;
    public static cn a;
    public static t[] a;
    public static t a;
    public static cw[] a;
    public static cw[] b;
    public static cw[] c;
    public static cw[] d;
    public static cw[] e;
    public static cw[] f;
    public static cx e;
    public static cx f;
    public static cx g;
    public static cx h;
    public static cw a;
    public static cw b;
    public static cw c;
    public static cw d;
    public static cx i;
    public static cx j;
    public static cx k;
    private static String a;
    public static cw e;
    public static cw f;
    public static cw[] g;
    public static cw g;
    public static cw[] h;
    public static cw[] i;
    public static cw[] j;
    public static cw h;
    public static cw i;
    public static cw j;
    public static cw k;
    public static cw l;
    public static cw m;
    public static cw n;
    public static cw o;
    public static cw p;
    public static cw q;
    public static cw r;
    public static cw s;
    public static cw t;
    public static cw u;
    public static cw v;
    public static cw[] k;
    public static cw[] l;
    public static cw w;
    public static cw x;
    public static cw[] m;
    private static final byte[] a;

    public static e a() {
        return a;
    }

    public final void a() {
        ap ap2 = new ap("/img/sui");
        a = cw.a("/imgbox.png");
        b = ap2.a(3);
        k = ap2.a(4);
        c = ap2.a(5);
        d = ap2.a(6);
        if (q == null) {
            q = cw.a("/buttonBR.png");
        }
        if (r == null) {
            r = cw.a("/buttonLR.png");
        }
        rpg.a.c();
        i = new cx("/t/sm");
        rpg.a.c();
        a = t.a("/hero/hs", "/img/hs");
        rpg.a.c();
        e = cw.a("/title.png");
        rpg.a.c();
        if (h == null) {
            h = new cx("/t/nui");
        }
        ap2 = new ap("/img/gm");
        b = new cw[6];
        for (int i2 = 0; i2 < 6; ++i2) {
            rpg.e.b[i2] = ap2.a(i2);
        }
        rpg.a.c();
    }

    public final cn a() {
        byte[] byArray = rpg.e.a("/hero/h" + ed.b);
        cn cn2 = new cn();
        cn2.a(byArray, true);
        for (int i2 = 0; i2 <= 7; ++i2) {
            rpg.e.a(cn2, i2);
        }
        cn2.a();
        return cn2;
    }

    public final void b() {
        int n2;
        ap ap2 = new ap("/img/em");
        a = ap2.a();
        ap2 = new ap("/img/gm");
        c = new cw[2];
        for (n2 = 0; n2 < 2; ++n2) {
            rpg.e.c[n2] = ap2.a(n2 + 6);
        }
        rpg.a.c();
        rpg.e.c();
        rpg.a.c();
        h = new cw[8];
        i = new cw[4];
        j = new cw[2];
        ap2 = new ap("/img/etc");
        g = ap2.a(0);
        for (n2 = 0; n2 < 4; ++n2) {
            rpg.e.h[n2] = ap2.a(n2 + 1);
            rpg.e.i[n2] = cw.a("/miss" + n2 + ".png");
        }
        rpg.e.h[4] = cw.a("/yellowNum.png");
        rpg.e.h[5] = cw.a("/redNum.png");
        rpg.e.h[6] = cw.a("/yellowNumBig.png");
        rpg.e.h[7] = cw.a("/redNumBig.png");
        for (n2 = 0; n2 < 2; ++n2) {
            rpg.e.j[n2] = cw.a("/block" + n2 + ".png");
        }
        rpg.a.c();
        h = ap2.a(11);
        n = ap2.a(12);
        i = ap2.a(13);
        j = ap2.a(14);
        if (rpg.a.a > 120 && rpg.a.a <= 176) {
            k = ap2.a(15);
        }
        if (q == null) {
            q = cw.a("/buttonBR.png");
        }
        if (r == null) {
            r = cw.a("/buttonLR.png");
        }
        if (rpg.a.a == 320) {
            l = cw.a("/_imgSkull.png");
        }
        m = ap2.a(16);
        ap2.a(17);
        o = cw.a("/ff.png");
        p = cw.a("/minimap1.png");
        rpg.a.c();
        ap2 = new ap("/img/si");
        g = ap2.a();
        rpg.a.c();
        a = new t();
        a.a("/hero/target", "/img/et");
        rpg.a.c();
        cc.g();
        j = new cx("/t/qm");
        k = new cx("/t/qs");
    }

    public static void c() {
        ap ap2 = new ap("/img/sk");
        f = ap2.a(ed.b);
    }

    public final void d() {
        a = null;
        f = null;
        a = null;
        if (ed.a != null) {
            g.h();
        }
        eq.a();
        c = null;
        c = null;
        f = null;
        n = null;
        o = null;
        g = null;
        h = null;
        i = null;
        h = null;
        i = null;
        j = null;
        m = null;
        if (k != null) {
            k = null;
        }
        if (l != null) {
            l = null;
        }
        ca.a = null;
        if (q != null) {
            q = null;
        }
        if (r != null) {
            r = null;
        }
        g = null;
        ed.g();
        j = null;
        k = null;
    }

    private static void h() {
        f = null;
        f = new cw[24];
    }

    public final void a(byte[] byArray) {
        ap ap2 = null;
        if (f == null) {
            rpg.e.h();
        }
        int n2 = -1;
        for (int i2 = 0; i2 < 6; ++i2) {
            if (byArray[i2] < 0) continue;
            int n3 = byArray[i2];
            int n4 = n3 / 4;
            n3 -= n4 << 2;
            if (n4 != n2) {
                n2 = n4;
                ap2 = new ap("/img/f" + n4);
            }
            rpg.e.f[byArray[i2]] = ap2.a(n3);
        }
    }

    public static void a(byte by2, byte by3) {
        ap ap2 = new ap("/img/s");
        boolean bl2 = false;
        if (by2 >= 7 && by2 <= 17) {
            bl2 = true;
        }
        if (by3 >= 7 && by3 <= 17) {
            bl2 = true;
        }
        e = new cw[2];
        for (by2 = 0; by2 < 2; by2 = (byte)(by2 + 1)) {
            rpg.e.e[by2] = ap2.a(by2 + (bl2 ? 2 : 0));
        }
    }

    public static void a(int n2, int n3, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        if (n3 < 0) {
            n3 += 256;
        }
        eq.a((byte)n2, (short)n3, byArray, byArray2, byArray3);
    }

    public static void e() {
        ah.a();
        b = new cx("/t/com");
        c = new cx("/t/m");
        d = new cx("/t/c");
        a = new cx("/t/lot");
    }

    public static void f() {
        int n2;
        g = new cx("/t/it");
        rpg.a.c();
        e = new cx("/t/h");
        f = new cx("/t/a");
        rpg.a.c();
        ap ap2 = new ap("/img/glb");
        s = ap2.a(0);
        u = ap2.a(1);
        v = ap2.a(2);
        t = ap2.a(3);
        d = new cw[6];
        for (n2 = 0; n2 < 6; ++n2) {
            rpg.e.d[n2] = ap2.a(n2 + 4);
        }
        ap2 = new ap("/img/it");
        k = ap2.a();
        rpg.a.c();
        ap2 = new ap("/img/gt");
        cw[] cwArray = new cw[8];
        l = cwArray;
        cwArray[0] = rpg.e.a(rpg.d.z);
        rpg.e.l[1] = rpg.e.a(rpg.d.A);
        rpg.e.l[2] = rpg.e.a(rpg.d.B);
        rpg.e.l[3] = rpg.e.a(rpg.d.C);
        rpg.e.l[4] = rpg.e.a(rpg.d.D);
        rpg.e.l[5] = rpg.e.a(rpg.d.E);
        rpg.e.l[6] = rpg.e.a(rpg.d.F);
        rpg.e.l[7] = rpg.e.a(rpg.d.G);
        w = rpg.e.a(rpg.d.H);
        x = ap2.a(9);
        m = new cw[3];
        for (n2 = 0; n2 < 3; ++n2) {
            rpg.e.m[n2] = ap2.a(n2 + 10);
        }
    }

    private static cw a(byte[] byArray) {
        int n2 = ah.a(byArray) + 2;
        int n3 = ah.a + 2;
        int[] nArray = new int[n2 * n3];
        cw cw2 = cw.a(n2, n3);
        dd dd2 = cw2.a();
        dd2.a(0xFFFFFF);
        dd2.a(0, 0, n2, n3);
        dd2.a(0x3F1F3F);
        ah.a(dd2, 0, 0, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 0, 1, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 0, 2, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 1, 0, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 1, 2, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 2, 0, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 2, 1, n2, byArray, 0, 0, byArray.length, 20);
        ah.a(dd2, 2, 2, n2, byArray, 0, 0, byArray.length, 20);
        dd2.a(14597755);
        ah.a(dd2, 1, 1, n2, byArray, 0, 0, byArray.length, 20);
        cw2.a(nArray, 0, n2, 0, 0, n2, n3);
        for (int i2 = n2 * n3 - 1; i2 >= 0; --i2) {
            if (nArray[i2] != -1) continue;
            nArray[i2] = 0;
        }
        cw2 = cw.a(nArray, n2, n3, true);
        return cw2;
    }

    public static void g() {
        byte[] byArray;
        cc.b();
        cc.f();
        rpg.e.h();
        int n2 = ed.a;
        if (n2 < 0) {
            n2 += 256;
        }
        System.out.println("go to map : " + n2);
        if (g.a != null) {
            g.a = null;
        }
        if (ed.a != null) {
            ed.a = null;
        }
        ek ek2 = ed.a;
        ek2.d(true);
        ek2.a().a(true);
        g.e();
        if (ed.a != null) {
            ed.a.d(ek2);
            ek2.b = null;
            ek2.a = (byte)null;
            g.h();
            ed.a = null;
        }
        if (as.a == null) {
            as.a = null;
        }
        if (as.a != null) {
            as.a = null;
        }
        if (as.b != null) {
            as.b = null;
        }
        rpg.a.c();
        System.gc();
        Runtime.getRuntime().gc();
        if (n2 < 100) {
            byArray = rpg.e.a("/m/m/" + (n2 < 10 ? "0" : "") + n2 + ".m");
        } else {
            int n3 = n2 % 10;
            byte[] byArray2 = new byte[1];
            byte[] byArray3 = byArray2;
            byArray2[0] = 97;
            byArray3[0] = (byte)(byArray3[0] + ((n2 - n3) / 10 - 10));
            byArray = rpg.e.a("/m/m2/" + new String(byArray3) + n3 + ".m");
        }
        ed.a = new g(ed.a);
        ed.a.a(byArray);
        ed.a.b();
        ek2.m();
    }

    /*
     * Loose catch block
     */
    public static final byte[] a(String object) {
        InputStream inputStream;
        block21: {
            block22: {
                inputStream = null;
                inputStream = new Object().getClass().getResourceAsStream((String)object);
                if (inputStream != null) break block21;
                if (!an.a((String)object)) break block22;
                br br2 = new br((String)object, 1);
                Object object2 = br2;
                Object object3 = object = (Object)new byte[br2.a != null ? ((br)object2).a.length - ((br)object2).a : 0];
                object2 = br2;
                try {
                    System.arraycopy(((br)object2).a, ((br)object2).a, object3, 0, ((Object)object3).length);
                    ((br)object2).a += ((Object)object3).length;
                }
                catch (Exception exception) {
                    object2 = exception;
                    exception.printStackTrace();
                }
                v1.a = null;
                try {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Exception exception) {}
                return object;
            }
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
            return null;
        }
        object = new byte[inputStream.available()];
        inputStream.read((byte[])object);
        Object object4 = object;
        try {
            if (inputStream != null) {
                inputStream.close();
            }
        }
        catch (Exception exception) {}
        return object4;
        catch (IOException iOException) {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
            return null;
        }
        catch (Throwable throwable) {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
            throw throwable;
        }
    }

    public static final byte[] a(String object, int n2) {
        byte[] byArray = null;
        try {
            byte[] byArray2 = rpg.e.a((String)object);
            object = byArray2;
            byArray = rpg.e.a(byArray2, n2);
        }
        catch (Exception exception) {}
        return byArray;
    }

    public static final byte[] a(byte[] byArray, int n2) {
        short s2;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            s2 = rpg.g.b(byArray, n3);
            n3 += s2 + 2;
        }
        s2 = rpg.g.b(byArray, n3);
        byte[] byArray2 = new byte[s2];
        System.arraycopy(byArray, n3 += 2, byArray2, 0, s2);
        return byArray2;
    }

    public static final boolean a(byte[] byArray) {
        byte by2 = 0;
        int n2 = byArray.length - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            by2 = (byte)(by2 + byArray[i2]);
        }
        return by2 == byArray[n2];
    }

    public static final void a(int n2) {
        a.a(a + n2, a + "ed" + n2);
    }

    public static void a(cn cn2, int n2) {
        Object object = ed.a;
        byte by2 = 0;
        byte by3 = 0;
        int n3 = -1;
        if ((object = ((ek)object).a(a[n2])) != null) {
            by2 = ((ba)object).a;
            by3 = ((bx)object).g;
            n3 = ((bx)object).a;
            if (by3 < 0) {
                by3 = 0;
            }
        }
        switch (n2) {
            case 0: {
                object = "/hero/" + n2 + "/" + (by3 < 10 ? "0" : "") + by3;
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                object = "/hero/" + n2 + "/" + (ed.a() ? "" : "l") + (by3 < 10 ? "0" : "") + by3;
                break;
            }
            case 4: {
                object = "/hero/" + n2 + "/" + ed.b;
                break;
            }
            case 5: {
                object = "/hero/eh";
                break;
            }
            case 6: 
            case 7: {
                if (object == null) {
                    cn2.a(n2);
                    return;
                }
                object = "/hero/w/" + by2 + (by3 < 10 ? "0" : "") + by3;
                break;
            }
            default: {
                return;
            }
        }
        byte[] byArray = null;
        if (n3 >= 0) {
            byArray = rpg.e.a("/hero/h.p", n3);
        }
        cn2.a(n2, (String)object, byArray);
    }

    public static void a(byte[] byArray, byte by2, byte by3, byte[] byArray2) {
        byArray = rpg.e.a(byArray, (int)by2);
        as.a(byArray, by3, byArray2);
    }

    static {
        a = new t[11];
        h = null;
        a = "/img/ed/";
        q = null;
        r = null;
        a = new byte[]{1, 4, 0, 6, -1, -1, 3, 5};
    }
}

