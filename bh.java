/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.c;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bh
extends m {
    private static bh a;
    public static cx a;
    public static byte f;
    public static cx b;
    public static cx c;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static byte g;
    public static byte h;
    public static byte i;

    public static bh a() {
        if (a == null) {
            a = new bh();
        }
        return a;
    }

    public bh() {
        super(null, (byte)10);
        if (ey.f && ((o)this).a == 0) {
            ((o)this).a = 1;
        }
    }

    public final void a() {
        if (a == null) {
            a = new cx("/t/gm");
        }
        e = ed.h > 0 || ed.a(4) == 2;
        rpg.c.a().h();
        f = false;
        g = false;
    }

    public final void c(byte by2) {
        switch (by2) {
            case 1: {
                ((o)this).a = (byte)4;
                this.d((byte)4);
                f = false;
                g = false;
                return;
            }
            case 2: {
                ((o)this).a = (byte)9;
                this.d((byte)9);
                ((ec)((o)this).b).a();
                f = true;
                g = false;
                return;
            }
            case 3: {
                ((o)this).a = 0;
                this.d((byte)0);
                g = true;
            }
        }
    }

    public final void g() {
        ((o)this).a = 0;
        a = null;
        a = null;
        if (b != null) {
            b = null;
        }
        if (c != null) {
            c = null;
        }
        em.g();
        if (((o)this).b != null) {
            ((o)this).b = null;
        }
        System.gc();
        Runtime.getRuntime().gc();
        rpg.c.a().f();
        ce.c = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (n3 >= 48 && n3 <= 57) {
            if (n3 == 55 && !e) {
                this.a(a.a(69));
                return true;
            }
            if (ey.f && n3 == 49) {
                this.a(a.a(69));
                return true;
            }
            if (!h && n3 == 52) {
                this.a(a.a(69));
                return true;
            }
            ((o)this).a = n3 == 48 ? (byte)9 : (byte)(n3 - 49);
            this.d(((o)this).a);
        } else if (o.g(n2, n3)) {
            ed.a((byte)7, (byte)0);
        } else if (o.f(n2, 49)) {
            this.d(((o)this).a);
        } else if (this.c(n2, 49)) {
            if (!e && ((o)this).a == 6) {
                ((o)this).a = n2 == 6 ? (byte)(((o)this).a + 1) : (byte)(((o)this).a - 1);
            } else if (ey.f && ((o)this).a == 0) {
                this.c(n2, 49);
            } else if (!h && ((o)this).a == 3) {
                this.c(n2, 49);
            }
        }
        return true;
    }

    private final void d(byte by2) {
        f = by2;
        switch (by2) {
            case 1: {
                ((o)this).b = new dy(this);
                return;
            }
            case 2: {
                ((o)this).b = new ds(this, 0);
                return;
            }
            case 4: {
                ((o)this).b = new em(this);
                return;
            }
            case 5: {
                ((o)this).b = new ad(this);
                return;
            }
            case 6: {
                ((o)this).b = new cr(this);
                return;
            }
            case 7: {
                ((o)this).b = new ao(this);
                return;
            }
            case 9: {
                ((o)this).b = new ec(this);
                return;
            }
            case 8: {
                ed.a((byte)3, (byte)8, (byte)3);
                ce.e = true;
                return;
            }
            case 3: {
                ((o)this).b = new de(this);
                return;
            }
            case 0: {
                ((o)this).b = new ci(this);
                if (ek.d) break;
                cs.a(61, "Game store");
            }
        }
    }

    public final void e(dd dd2) {
        this.d(dd2);
    }

    protected final void a(dd dd2) {
        if (f || g) {
            return;
        }
        if (rpg.a.a > 120) {
            dd2.a(0);
            dd2.b((rpg.a.a - 160 >> 1) - 2, ((o)this).b - 2, 164, 178);
            dd2.a((rpg.a.a - 160 >> 1) - 2, ((o)this).b - 2, 164, 178);
        }
        dd2.b(rpg.a.a - 160 >> 1, ((o)this).b, 160, 174);
        o.b(dd2, rpg.a.a - 160 >> 1, ((o)this).b, 172, 174);
        int n2 = rpg.a.a - 151 >> 1;
        int n3 = ((o)this).b + 5 + 9;
        dd2.a(15723216);
        dd2.d(n2 + 1, n3 + 1, 151, 152);
        dd2.a(0);
        dd2.d(n2, n3, 151, 152);
        ah.a(dd2, rpg.a.c, ((o)this).b, a.a(40), 0, 1);
        this.a(dd2, 0, 150, true);
        o.a(dd2, 3);
    }

    static {
        e = false;
        f = false;
        g = false;
        h = false;
        i = false;
        j = false;
        g = 0;
        h = 0;
        i = 0;
    }
}

