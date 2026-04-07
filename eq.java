/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class eq
implements ev {
    public static eq[] a = null;
    t a;
    byte[] a;
    private byte k;
    byte a;
    private byte l;
    private byte[] c;
    private byte[] d;
    byte b;
    byte c;
    short a;
    short b;
    short c;
    byte d;
    short d;
    short e;
    short f;
    boolean a = null;
    boolean b;
    boolean c = new byte[4];
    byte e;
    public byte f;
    byte[] b;
    byte g;
    byte h;
    byte i;
    byte j;
    boolean d = new byte[6];

    public static final void a(int n2) {
        a = new eq[n2];
    }

    public static final void a(byte by2, short s2, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        byte[] byArray4 = rpg.e.a(byArray, (int)s2);
        if (!rpg.e.a(byArray4)) {
            eq.a[by2] = null;
            return;
        }
        eq eq2 = new eq();
        int n2 = byArray4[0];
        eq2.a = new byte[n2];
        System.arraycopy(byArray4, 1, eq2.a, 0, n2);
        int n3 = ++n2;
        eq2.k = byArray4[n3];
        int n4 = ++n2;
        eq2.a = byArray4[n4];
        int n5 = ++n2;
        eq2.l = byArray4[n5];
        System.arraycopy(byArray4, ++n2, eq2.c, 0, 4);
        System.arraycopy(byArray4, n2 += 4, eq2.d, 0, 6);
        n2 += 6;
        if (eq2.d[0] == 0 && eq2.d[1] == 0 && eq2.d[2] == 0 && eq2.d[3] == 0 && eq2.d[4] == 0 && eq2.d[5] == 0) {
            eq2.d = null;
        }
        eq2.b = byArray4[n2++];
        eq2.c = byArray4[n2++];
        eq2.a = rpg.g.b(byArray4, n2);
        eq2.b = rpg.g.b(byArray4, n2 += 2);
        eq2.c = rpg.g.b(byArray4, n2 += 2);
        n2 += 2;
        eq2.d = byArray4[n2++];
        eq2.d = rpg.g.b(byArray4, n2);
        eq2.e = rpg.g.b(byArray4, n2 += 2);
        eq2.f = rpg.g.b(byArray4, n2 += 2);
        n2 += 2;
        eq2.a = byArray4[n2++] == 1;
        eq2.b = byArray4[n2++] == 1;
        eq2.c = byArray4[n2++] == 1;
        eq2.e = byArray4[n2++];
        eq2.b = new byte[24];
        System.arraycopy(byArray4, n2, eq2.b, 0, 24);
        n2 += 24;
        eq2.g = byArray4[n2++];
        eq2.h = byArray4[n2++];
        eq2.i = byArray4[n2++];
        eq2.j = byArray4[n2++];
        if (eq2.a == 5) {
            eq2.j = 0;
        }
        eq2.d = byArray4[n2] == 0;
        eq.a[by2] = eq2;
        eq eq3 = eq2;
        if (eq3.l >= 0) {
            eq3.a = new t();
            byArray4 = rpg.e.a((eq3.k == 0 ? "/en/cif/h" : "/en/cif/a") + (eq3.l < 10 ? "0" : "") + eq3.l);
            eq3.a.a(byArray4, true);
        }
        if (eq2.a != null) {
            eq2.a(byArray2, byArray3);
            eq2.a.a = null;
        }
        eq2.d = null;
        eq2.c = null;
    }

    private void a(byte[] byArray, byte[] object) {
        if (this.d == null) {
            return;
        }
        byArray = this.k == 0 ? byArray : object;
        for (int i2 = 0; i2 < 6; ++i2) {
            if (this.d[i2] == 0) continue;
            object = "/en/";
            if (this.k == 0) {
                object = (String)object + i2 + "/";
            }
            object = (String)object + (this.d[i2] < 10 ? "0" : "") + this.d[i2];
            byte[] byArray2 = null;
            if (i2 < this.c.length && this.c[i2] > 0) {
                byArray2 = rpg.e.a(byArray, this.c[i2] - 1);
            }
            this.a.a(i2, (String)object, byArray2);
        }
    }

    public static final void a() {
        a = null;
        be.a = null;
        be.a = null;
        aw.a = null;
        dq.a = null;
    }
}

