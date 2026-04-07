/*
 * Decompiled with CFR 0.152.
 */
import rpg.RPGHeroEx;
import rpg.a;
import rpg.b;
import rpg.c;
import rpg.d;
import rpg.e;
import rpg.f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ch
extends a {
    private byte b = 0;
    private static ch a;
    private cw a;
    private int g;
    private static boolean b;
    private static cw b;
    private static long a;
    private au a;

    public static ch a() {
        if (a == null) {
            a = new ch();
        }
        return a;
    }

    public final void a() {
    }

    public final void b() {
        rpg.a.e = 3;
        if (this.b == 2) {
            cc.a = 0L;
            cc.a();
        }
    }

    public static void d() {
        if (a != null) {
            a = null;
        }
    }

    protected final boolean a(int n2, int n3) {
        if (n2 != 0) {
            return true;
        }
        n2 = dm.a(n3);
        switch (this.b) {
            case 1: {
                break;
            }
            case 4: {
                switch (n2) {
                    case 2: {
                        n3 = 52;
                        break;
                    }
                    case 5: {
                        n3 = 54;
                        break;
                    }
                    case 8: {
                        n3 = 53;
                    }
                }
                switch (n3) {
                    case -6: 
                    case 53: {
                        if (b) {
                            rpg.c.a = (byte)3;
                            rpg.c.b = true;
                            cc.b((byte)0, true);
                        } else {
                            rpg.c.a = 0;
                            rpg.c.b = false;
                            cc.a((byte)0);
                        }
                        this.b((byte)2);
                        break;
                    }
                    case 52: {
                        b = !b;
                        break;
                    }
                    case 54: {
                        b = !b;
                        break;
                    }
                    case -7: {
                        rpg.c.a = 0;
                        rpg.c.b = false;
                        cc.a((byte)0);
                        this.b((byte)2);
                    }
                }
                break;
            }
            case 2: {
                rpg.c.a().d();
            }
        }
        return true;
    }

    protected final void d(dd object) {
        rpg.a.a = object;
        switch (this.b) {
            case 3: {
                if (b != null) {
                    if (a == 0L) {
                        a = System.currentTimeMillis();
                    }
                    rpg.a.a.a(16683008);
                    rpg.a.a.b(0, 0, rpg.a.a, rpg.a.b);
                    rpg.a.a.a(0, 0, rpg.a.a, rpg.a.b);
                    rpg.a.a.a(b, rpg.a.c, rpg.a.d, 3);
                    break;
                }
                rpg.a.b(rpg.a.a);
                break;
            }
            case 1: {
                if (b != null) {
                    b = null;
                }
                dd dd2 = rpg.a.a;
                object = this;
                rpg.a.a(dd2, 0);
                rpg.a.a.b(((ch)object).g < 25 ? ((ch)object).g * 10 : 255);
                dd2.a(((ch)object).a, rpg.a.c, rpg.a.d, 3);
                ++((ch)object).g;
                if (((ch)object).g <= 50) break;
                super.b((byte)4);
                break;
            }
            case 4: {
                dd dd3 = rpg.a.a;
                object = this;
                rpg.a.c(dd3);
                ey.f(dd3, rpg.f.a, rpg.a.d + 15, 160, 70);
                dd3.a(15723216);
                dd3.d(rpg.f.a, rpg.a.d + 15, 159, 69);
                dd3.a(0);
                ah.a(dd3, rpg.a.c, rpg.a.d + 25, rpg.e.a.a(26), 0, 1);
                object = dd3;
                int n2 = rpg.a.d + 58;
                ((dd)object).a(0x660000);
                if (b) {
                    ((dd)object).a(rpg.a.c - 50 - 25, n2, 50, 20);
                    ((dd)object).a(0xFFFFFF);
                    ah.a((dd)object, rpg.a.c - 50, n2 + 4, rpg.e.a.a(0), 0, 1);
                    ((dd)object).a(0);
                    ah.a((dd)object, rpg.a.c + 50, n2 + 4, rpg.e.a.a(1), 0, 1);
                    break;
                }
                ((dd)object).a(rpg.a.c + 25, n2, 50, 20);
                ((dd)object).a(0);
                ah.a((dd)object, rpg.a.c - 50, n2 + 4, rpg.e.a.a(0), 0, 1);
                ((dd)object).a(0xFFFFFF);
                ah.a((dd)object, rpg.a.c + 50, n2 + 4, rpg.e.a.a(1), 0, 1);
                break;
            }
            case 2: {
                dd dd4 = rpg.a.a;
                object = this;
                rpg.a.c(dd4);
                if (((ch)object).g % 10 < 8) {
                    dd4.a(0xFFFFFF);
                    ah.a(dd4, rpg.a.c, rpg.a.d + (rpg.a.d >> 1), rpg.d.u, 0, 1);
                }
                ++((ch)object).g;
                if (((ch)object).g <= 124) break;
                ((ch)object).g = 1;
            }
        }
        rpg.c.e();
    }

    public final void run() {
        if (this.b == 3) {
            switch (((a)this).a) {
                case 1: {
                    rpg.c.a().i();
                    rpg.b.b();
                    rpg.a.c();
                    String string = "/ealogo.png";
                    Object object = this;
                    this.a = cw.a(string);
                    object = this;
                    this.a = new au((ch)object);
                    int n2 = k.a.length;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        int n3 = k.a[i2];
                        ac ac2 = ac.a(n3);
                        if (ac2 == null) continue;
                        ac2.b();
                    }
                    bf bf2 = new bf();
                    bd.a(bf2);
                    object = new ca((ch)object);
                    au.a(2).a((ab)object);
                    byte by2 = 1;
                    byte by3 = 0;
                    int n4 = 0;
                    String string2 = RPGHeroEx.a.getAppProperty("MIDlet-Version");
                    if (string2 != null && !string2.equals("")) {
                        int n5 = string2.indexOf(".", 0);
                        by2 = (byte)Integer.parseInt(string2.substring(0, n5));
                        n4 = n5 + 1;
                        n5 = string2.indexOf(".", n4);
                        by3 = (byte)Integer.parseInt(string2.substring(n4, n5));
                        n4 = n5 + 1;
                        n4 = (byte)Integer.parseInt(string2.substring(n4));
                    }
                    bw.a(by2, by3, (byte)n4);
                    ed.j = true;
                    cs.a(53);
                    rpg.a.c();
                    rpg.e.a().a();
                    rpg.a.c();
                    cc.b(0);
                    rpg.a.c();
                    rpg.e.f();
                    rpg.a.c();
                    ed.m();
                    rpg.a.c();
                    a = System.currentTimeMillis() - a;
                    if (a < 2000L) {
                        try {
                            Thread.sleep(2000L - a);
                        }
                        catch (Exception exception) {
                            Exception exception2 = exception;
                            exception.printStackTrace();
                        }
                    }
                    this.b((byte)1);
                }
            }
            ((a)this).a = (byte)-1;
        }
    }

    public final void a(byte by2) {
        ((a)this).a = 1;
        this.b((byte)3);
        new Thread(a).start();
    }

    private void b(byte by2) {
        this.b = by2;
        this.g = 0;
        switch (this.b) {
            case 3: {
                rpg.a.a(false);
                return;
            }
        }
        rpg.c.a().h();
    }

    static {
        b = true;
        b = cw.a("/qq.png");
        a = 0L;
    }
}

