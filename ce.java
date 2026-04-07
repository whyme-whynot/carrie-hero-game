/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import rpg.RPGHeroEx;
import rpg.a;
import rpg.c;
import rpg.d;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ce
extends a {
    private static byte b = (byte)-1;
    public static boolean b = false;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static boolean c;
    public static boolean d;
    public static boolean[] a;
    public static boolean e;
    private static ce a;
    int k = 0;
    private static int l;
    private static cq a;
    private static cw a;
    private cx a;
    private int m;
    private byte c;
    private boolean f = false;
    private int n = 0;
    private byte d;
    private static boolean g;
    private final int[] a;
    private final int[] b;
    private final int[] c;
    private final int[] d = (byte)2;

    public ce() {
        this.a = new int[]{9700099, 0xFF0303, 16740355, 11862787};
        this.b = new int[]{0xFFFF00};
        this.c = new int[]{51968, 0x99F900, 51968};
        this.d = new int[]{5747455, 3208959, 5747455};
        g = rpg.a.a;
        h = rpg.a.b - 33;
        i = g - 16 >> 1;
        j = h >> 1;
        if (b < 0) {
            b = 1;
            try {
                String string = RPGHeroEx.a.getAppProperty("EA-Porting-Test-Cheat-Enable");
                if (string != null && string.trim().equals("We.are.QA.need.CHEAT.PLEASE")) {
                    b = 0;
                }
                return;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
    }

    public static ce a() {
        if (a == null) {
            a = new ce();
        }
        return a;
    }

    public final void a() {
        this.d = (byte)2;
    }

    public final void b() {
        cc.a = 0L;
        if (ed.d == 2) {
            cc.a();
        }
        this.a(1, 53);
        ce.a();
        rpg.a.a = true;
        c = true;
        e = true;
        rpg.a.e = 3;
        this.d = (byte)2;
    }

    public static void e(dd dd2) {
        dd2.b(0, 0, g, h);
    }

    protected final void d(dd object) {
        rpg.a.a = object;
        ce ce2 = this;
        this.f = false;
        if (ce2.n != 0) {
            ce2.a(1, ce2.n);
            ce2.n = 0;
        }
        if (ed.f) {
            ey.f((dd)object, rpg.f.a, (rpg.f.b << 1) - 20, 160, 150);
            ((dd)object).a(15723216);
            ((dd)object).d(rpg.f.a, (rpg.f.b << 1) - 20, 159, 149);
            ((dd)object).a(3550755);
            if (ed.a != null) {
                ah.a((dd)object, rpg.f.a + 10, (rpg.f.b << 1) - 10, 150, 1, ed.a);
                ah.a((dd)object, rpg.a.c, rpg.a.b - 62, rpg.e.a.a(27), 0, 1);
            }
            return;
        }
        ed.a();
        if (ax.a()) {
            ax.a(rpg.a.a);
            return;
        }
        switch (ed.d) {
            case 1: {
                rpg.a.b(rpg.a.a);
                break;
            }
            case 2: {
                if (this.d > 0) {
                    rpg.a.a = true;
                    this.d = (byte)(this.d - 1);
                }
                i.a().c(rpg.a.a);
                break;
            }
            case 12: {
                ct.b(rpg.a.a, 0);
                break;
            }
            case 3: {
                this.d();
                break;
            }
            case 7: {
                ce2 = this;
                object = rpg.a.a;
                if (ce2.k < 5) {
                    int n2 = rpg.a.b / 5;
                    int n3 = n2 / 5;
                    for (int i2 = 0; i2 < 5; ++i2) {
                        ((dd)object).a(0, n2 * i2, rpg.a.a, n3 * ce2.k);
                    }
                } else {
                    rpg.a.a((dd)object, 0);
                    byte[] byArray = rpg.e.b.a(14);
                    int n4 = ah.a(byArray);
                    ((dd)object).a(0x5F3F3F);
                    ah.a((dd)object, rpg.a.c - n4 / 2 + 1, rpg.a.d - 20 + 1, 200, 1, byArray, 0, 0, ce2.k - 5 << 1);
                    ((dd)object).a(0xFF3F3F);
                    ah.a((dd)object, rpg.a.c - n4 / 2, rpg.a.d - 20, 200, 1, byArray, 0, 0, ce2.k - 5 << 1);
                    int n5 = ce2.k - 5;
                    if (n5 > 8) {
                        n5 = 8;
                    }
                    ek.a(rpg.a.c, rpg.a.d + 20, n5);
                    if (ce2.k > 43) {
                        rpg.e.a().d();
                        ce.a().a((byte)2, false);
                    }
                }
                ++ce2.k;
                break;
            }
            case 4: {
                if (!eb.c()) break;
                eb.a(rpg.a.a);
                break;
            }
            case 5: {
                this.a(bh.a());
                bh.a().e(rpg.a.a);
                break;
            }
            case 8: {
                this.a(null);
                ed.a.a(rpg.a.a);
                break;
            }
            case 10: {
                ce2 = this;
                object = rpg.a.a;
                rpg.a.a((dd)object, 0);
                if (ce2.m > 0) {
                    object = ce2;
                    ce2.a = null;
                    ed.a((byte)3, (byte)11, (byte)1);
                    break;
                }
                int n6 = ce2.m * 7;
                if (ce2.k < 3) {
                    ((dd)object).a(50 + 50 * ce2.k, 50 + 50 * ce2.k, 50 + 50 * ce2.k);
                } else if (ce2.k < 15) {
                    ((dd)object).a(0xFFFFFF);
                } else if (ce2.k < 18) {
                    ((dd)object).a(255 - 50 * (ce2.k - 15), 255 - 50 * (ce2.k - 15), 255 - 50 * (ce2.k - 15));
                } else {
                    ((dd)object).a(0);
                }
                int n7 = rpg.a.b - 84 >> 1;
                for (int i3 = 0; i3 < 7; ++i3) {
                    byte[] byArray = ce2.a.a(n6 + i3);
                    if (byArray == null) continue;
                    ah.a((dd)object, rpg.a.c, n7 + i3 * 15, byArray, 0, 1);
                }
                if (ce2.k < 20) {
                    ++ce2.k;
                    break;
                }
                if (ce2.m > 0) break;
                ++ce2.m;
                ce2.k = 0;
                break;
            }
            case 11: {
                object = rpg.a.a;
                ((dd)object).b(255);
                rpg.a.a((dd)object, 0);
                ((dd)object).a(0xFFFFFF);
                ah.a((dd)object, rpg.a.c, rpg.a.d - 20, rpg.e.b.a(ed.h > 0 ? 34 : 33), 0, 1);
                ah.a((dd)object, rpg.a.c, rpg.a.d + 10, rpg.e.b.a(32), 0, 1);
            }
        }
        rpg.c.e();
    }

    public final void d() {
        if (rpg.c.c > 0) {
            ed.c();
            ed.d();
            ed.a(true, true);
        } else {
            ed.d();
            ed.c();
        }
        ed.a.c();
        this.f();
    }

    public void run() {
        if (ed.d == 1) {
            e e2 = rpg.e.a();
            switch (((a)this).a) {
                case 2: {
                    ed.m();
                    i.a();
                    e2.a();
                    cc.b((byte)0, true);
                    ed.b();
                    break;
                }
                case 3: {
                    cc.f();
                    i.a();
                    rpg.e.a = e2.a();
                    e2.b();
                    ((a)this).a = (byte)4;
                }
                case 4: {
                    eb.d();
                    rpg.e.g();
                    ed.a((byte)2, ed.e, ed.f, ed.g);
                    cc.a = true;
                }
            }
            ((a)this).a = (byte)-1;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final boolean a(int n2, int n3) {
        int n4;
        if (rpg.c.a() == null) return true;
        if (rpg.c.d) {
            return true;
        }
        if (n4 == 35 && ed.f) {
            ed.f = false;
            return true;
        }
        if (ed.f) {
            return true;
        }
        if (n2 == 0) {
            int n5;
            this.f = true;
            void var1_2 = n4;
            switch (var1_2) {
                case -7: 
                case -6: {
                    int n6 = var1_2;
                    break;
                }
                default: {
                    int n6 = n5 = dm.a((int)var1_2);
                }
            }
            if (ax.a()) {
                ax.a(n5, n4);
                return true;
            }
            switch (ed.d) {
                case 3: {
                    int n7 = n4;
                    n4 = n5;
                    ce ce2 = this;
                    switch (n4) {
                        case 1: {
                            n7 = 50;
                            break;
                        }
                        case 6: {
                            n7 = 56;
                            break;
                        }
                        case 2: {
                            n7 = 52;
                            break;
                        }
                        case 5: {
                            n7 = 54;
                            break;
                        }
                        case 8: {
                            n7 = 53;
                            break;
                        }
                        case -7: {
                            if (ey.f) return true;
                            if (!ce.a()) return true;
                            ed.a((byte)6, (byte)3);
                            return true;
                        }
                        case -6: {
                            if (!ce.a()) return true;
                            ed.a((byte)6);
                            return true;
                        }
                    }
                    switch (n7) {
                        case 53: {
                            ek ek2 = ed.a;
                            switch (((ar)ek2).b) {
                                case 6: 
                                case 7: {
                                    return true;
                                }
                                case 2: {
                                    if (ed.c()) break;
                                    ed.e();
                                    break;
                                }
                            }
                            if (ed.a.a(ek2.s, ek2.t)) return true;
                            if (eb.f()) return true;
                            if (!g.c) return true;
                            ed.b(0);
                            return true;
                        }
                        case 50: {
                            ed.b((byte)1);
                            return true;
                        }
                        case 56: {
                            ed.b((byte)2);
                            return true;
                        }
                        case 52: {
                            ed.b((byte)3);
                            return true;
                        }
                        case 54: {
                            ed.b((byte)4);
                            return true;
                        }
                        case 49: {
                            ce.a(0);
                            return true;
                        }
                        case 51: {
                            ce.a(1);
                            return true;
                        }
                        case 55: {
                            ce.a(2);
                            return true;
                        }
                        case 57: {
                            ce.a(3);
                            return true;
                        }
                        case 48: {
                            d = ed.a.a(true);
                            return true;
                        }
                        case 35: {
                            if (b == 0) {
                                b = !b;
                            }
                            d = ed.a.a(false);
                            return true;
                        }
                        case 42: {
                            if (!ce.a()) return true;
                            if (rpg.c.d == 1) {
                                ed.a((byte)6, (byte)2);
                                return true;
                            }
                            if (rpg.c.d != 0) return true;
                            g = true;
                            ed.a((byte)3, (byte)8, (byte)3);
                            e = true;
                        }
                    }
                    return true;
                }
                case 5: {
                    bh.a().a(n5, n4);
                    return true;
                }
                case 4: {
                    eb.a(n5, n4);
                    return true;
                }
                case 2: {
                    i.a().a(n5, n4);
                    return true;
                }
                case 12: {
                    try {
                        ct.b(n5, n4);
                        return true;
                    }
                    catch (InterruptedException interruptedException) {
                        InterruptedException interruptedException2 = interruptedException;
                        interruptedException.printStackTrace();
                        return true;
                    }
                }
                case 8: {
                    if (n4 != -7) {
                        if (n5 != 8) {
                            if (n4 != -6) return true;
                        }
                        if (g) return true;
                    }
                    if (g) {
                        g = false;
                        ed.a((byte)3, (byte)3, (byte)1);
                    } else {
                        ed.a((byte)6);
                    }
                    c = true;
                    return true;
                }
                case 11: {
                    if (n5 != 8) {
                        if (n4 != 53) return true;
                    }
                    ed.a((byte)8, (byte)2);
                }
            }
            return true;
        }
        if (n2 != 1) return true;
        if (ed.d != 3) {
            return true;
        }
        if (this.f) {
            this.n = n4;
            return true;
        }
        if (((ar)ed.a).b == 2 && !ed.c()) {
            ed.e();
        }
        ed.a.e();
        return true;
    }

    private static boolean a() {
        if (ed.a == null || ((ar)ed.a).b == 1) {
            return true;
        }
        if (((ar)ed.a).b == 2 && !ed.c()) {
            ed.e();
            return true;
        }
        return false;
    }

    private static void a(int n2) {
        if (!g.c) {
            return;
        }
        switch (((ar)ed.a).b) {
            case 6: 
            case 7: 
            case 9: 
            case 10: {
                return;
            }
        }
        int n3 = ed.b[n2];
        if (n3 < 0) {
            return;
        }
        if (ed.a[n2] > 0) {
            return;
        }
        ed.b(ed.b(n2) ? n3 : n3 + 100);
    }

    public final void a(byte by2, boolean bl2) {
        ((a)this).a = by2;
        ed.d = 1;
        rpg.a.f = new Random().nextInt();
        rpg.a.f = Math.abs(rpg.a.f) % 11;
        rpg.a.a(false);
        new Thread(a).start();
    }

    public static void e() {
        rpg.a.a = true;
        c = true;
    }

    public final void f() {
        int n2;
        int n3;
        int n4;
        if (l > 0 && a != null && ((ar)ce.a).b != 7) {
            n4 = rpg.a.a - 80;
            rpg.a.a.a(a, n4, 0, 20);
            rpg.a.a.a(0xFF3F2F);
            rpg.a.a.a(n4 + 42 + 2, 24, 32 * (a.c() - 1) / a.d() - 1, 2);
            if (ed.d == 3) {
                --l;
            }
        } else {
            ce.h();
        }
        n4 = rpg.a.a - 120 >> 1;
        int n5 = rpg.a.b - 33;
        ek ek2 = ed.a;
        if ((ek2.a > 0 || ek2.b > 0) && ed.d == 3 && g.a <= 0) {
            this.c = (byte)(this.c + 1);
            if (this.c < 5) {
                ce.e(rpg.a.a);
                n3 = 0;
                n2 = n4 - 40;
                if (rpg.a.a < 240) {
                    n2 += 20;
                }
                if (ek2.a > 0) {
                    rpg.a.a.a(rpg.e.c[0], n2, n5 - 2, 36);
                    n3 = 12;
                }
                if (ek2.b > 0) {
                    rpg.a.a.a(rpg.e.c[1], n2 + n3, n5 - 2, 36);
                }
            }
            if (this.c >= 8) {
                this.c = 0;
            }
        }
        if (c) {
            rpg.a.a.b(0, n5, rpg.a.a, 33);
            rpg.a.a.a(0);
            rpg.a.a.a(0, n5, rpg.a.a, 33);
            if (rpg.e.r != null) {
                rpg.a.a.a(rpg.e.r, 0, n5, 20);
                if (rpg.a.a > 176) {
                    o.b(rpg.a.a, ed.a.a(), 40, n5 + 20, 4, 0);
                    o.b(rpg.a.a, ed.e, 17, n5 + 10, 4, 0);
                }
                if (ey.f) {
                    if (rpg.e.k != null) {
                        if (rpg.e.l != null) {
                            rpg.a.a.a(rpg.e.l, rpg.a.a - rpg.e.l.a(), n5, 20);
                        }
                        rpg.a.a.a(rpg.e.k, rpg.a.a - rpg.e.k.a(), n5, 20);
                    }
                } else {
                    if (rpg.e.l != null) {
                        rpg.a.a.a(rpg.e.l, rpg.a.a - rpg.e.l.a(), n5, 20);
                    }
                    rpg.a.a.a(rpg.e.q, rpg.a.a - rpg.e.q.a(), n5, 20);
                }
            }
            rpg.a.a.a(rpg.e.j, n4, n5, 20);
            if (rpg.a.a >= 360 && rpg.e.k != null) {
                rpg.a.a.a(rpg.e.k, n4 - 60, n5, 20);
                rpg.a.a.a(rpg.e.k, n4 + 120, n5, 20);
            }
        }
        if (c || d) {
            if (ce.a(true, n4 + 86, n5 + 16)) {
                o.b(rpg.a.a, 0, n4 + 83, n5 + 19, 4, 0);
                d = false;
            }
            if (ce.a(false, n4 + 104, n5 + 16)) {
                rpg.a.a(rpg.a.a);
                rpg.a.a.a(0xFFFFFF);
                ah.a(rpg.a.a, n4 + 102, n5 + 18, rpg.d.t, 0);
                d = false;
            }
        }
        if (c || a[0]) {
            n3 = n4 + 1;
            n2 = n5 + 10;
            ce.a(n4, n5, n3, n2, 118, 4, this.a, (byte)0, 4);
        }
        if (c || a[2]) {
            int n6 = n4 + 1;
            n3 = n5 + 33 - 1;
            ce.a(n4, n5, n6, n3, 118, 1, this.b, (byte)2, 4);
        }
        if (c || a[3]) {
            n3 = n4 + 79;
            n2 = n5 + 4;
            ce.a(n4, n5, n3, n2, 40, 3, this.c, (byte)3, 4);
        }
        if (c || a[1]) {
            n3 = n4 + 1;
            n2 = n5 + 4;
            ce.a(n4, n5, n3, n2, 40, 3, this.d, (byte)1, 8);
        }
        for (n2 = 0; n2 < 4; n2 = (int)((byte)(n2 + 1))) {
            int n7 = n5 + 17;
            n3 = n4 + 8 + n2 * 20;
            int n8 = n2;
            byte by2 = ed.b[n8];
            rpg.a.a.b(n3 - 5, n7, 17, 12);
            if (by2 < 0) {
                rpg.a.a.a(0);
                rpg.a.a.a(n3 - 5, n7, 17, 12);
                continue;
            }
            int n9 = ed.a[n8];
            int n10 = ed.b[n8];
            if (ed.b(n8)) {
                ce.a(by2, n3, n7);
            } else {
                rpg.a.a.a(rpg.e.g[by2], n3, n7, 20);
            }
            if (n9 > 0) {
                rpg.a.a.b(n3 - 5, n7, 5, 12);
                rpg.a.a.a(0);
                rpg.a.a.a(n3 - 5, n7, 5, 12);
                rpg.a.a.b(n3, n7, 12, n9 * 12 / n10);
                rpg.a.a.a(rpg.e.i, n3, n7, 20);
                continue;
            }
            if (n9 != 0) continue;
            rpg.a.a.b(n3 - 5, n7, 5, 12);
            rpg.a.a.a(rpg.e.j, rpg.a.a - 120 >> 1, rpg.a.b - 33, 20);
        }
        ce.e(rpg.a.a);
        c = false;
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, int[] nArray, byte by2, int n8) {
        ek ek2 = ed.a;
        int n9 = ek2.e(by2) * n6 / ek2.f(by2);
        rpg.a.a.b(n4, n5, n6, n7);
        rpg.a.a.a(rpg.e.j, n2, n3, 20);
        if (n9 > 0) {
            n2 = n8 == 4 ? n4 : n4 + n6 - n9;
            for (n3 = 0; n3 < n7; ++n3) {
                if (b && by2 == 0) {
                    rpg.a.a.a(0x7F7F7F);
                } else {
                    rpg.a.a.a(nArray[n3]);
                }
                rpg.a.a.e(n2, n5 + n3, n2 + n9, n5 + n3);
            }
        }
        ce.a[by2] = false;
    }

    private static boolean a(boolean bl2, int n2, int n3) {
        ba ba2 = ed.a(bl2);
        rpg.a.a.b(n2 - 3, n3, 17, 14);
        rpg.a.a.a(0);
        rpg.a.a.a(n2 - 3, n3, 17, 14);
        if (ba2 == null) {
            return false;
        }
        int n4 = ed.a[4];
        ba2.a(rpg.a.a, n2, n3, true, true);
        int n5 = ed.a(ba2.a).a(ba2.a, ba2.b);
        if (n5 > 1) {
            if (n5 > 99) {
                n5 = 99;
            }
            o.b(rpg.a.a, n5, n2 + 13, n3 + 7, 8, 0);
        }
        if (n4 > 0) {
            rpg.a.a.b(n2, n3, 12, n4 * 12 / 10);
            rpg.a.a.a(rpg.e.i, n2, n3, 20);
            return false;
        }
        return true;
    }

    public static final void a(int n2, int n3, int n4) {
        rpg.a.a.b(n3, n4, 12, 12);
        rpg.a.a.a(rpg.e.f, n3 - 12 * (n2 - 4), n4, 20);
    }

    private final void a(o o2) {
        if (rpg.a.a) {
            ed.a.c();
            this.f();
            if (o2 != null) {
                o2.e();
            }
            rpg.a.a = false;
        }
    }

    public final void g() {
        this.a = new cx("/t/stf");
        this.k = 0;
        this.m = 0;
        ed.a((byte)3, (byte)10, (byte)1);
    }

    public static final void a(cq object, boolean bl2) {
        l = 24;
        if (bl2 && a != null) {
            return;
        }
        if (a == object) {
            return;
        }
        a = object;
        a = cw.a(80, 34);
        object = a.a();
        ((dd)object).b(0, 0, 80, 34);
        ((dd)object).a(0);
        ((dd)object).a(0, 0, 80, 34);
        ((dd)object).a(0xFFFFFF);
        ah.a((dd)object, 40, 5, a.a(), 0, 1);
        ((dd)object).a(10159117);
        ((dd)object).d(1, 1, 77, 31);
        ((dd)object).d(42, 22, 33, 5);
        ((dd)object).a(rpg.e.l[0], 2, 17, 20);
        o.b((dd)object, a.a(), 39, 21, 8, 1);
    }

    public static void h() {
        a = null;
        a = null;
        l = 0;
    }

    static {
        g = false;
    }
}

