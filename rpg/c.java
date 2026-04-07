/*
 * Decompiled with CFR 0.152.
 */
package rpg;

import rpg.RPGHeroEx;
import rpg.a;
import rpg.b;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c
implements Runnable {
    private static final byte[] a = new byte[]{6, 10, 14, 18};
    private static c a = new c();
    private dm a;
    private a a = dm.a();
    public static byte a = (byte)3;
    public static byte b = (byte)2;
    public static byte c = (byte)2;
    public static boolean a = true;
    private static byte e = 0;
    public static boolean b = false;
    private static boolean f = false;
    private static boolean g = true;
    public static byte d = 0;
    private static long a = 0L;
    public static boolean c = true;
    private static int a;
    private static int b;
    private static long b;
    public static boolean d;
    private static az a;
    public static ep a;
    public static boolean e;

    c() {
        a = new az();
        a = a[b];
        c c2 = this;
        rpg.c.a(a);
    }

    public static c a() {
        return a;
    }

    public final synchronized void a() {
        d = true;
        cc.b();
        c.a(true);
        if (this.a != null) {
            this.a.a();
        }
    }

    public final synchronized void b() {
        if (d) {
            d = false;
        }
        if (this.a != null) {
            this.a.b();
        }
    }

    public final void c() {
        rpg.e.e();
        this.a = ch.a();
        ch.a().a((byte)1);
        dm.a(this.a);
        new Thread(this).start();
        if (a == null) {
            a = new ep(RPGHeroEx.a);
        }
    }

    public final void d() {
        this.a = ce.a();
        ed.b();
        dm.a(this.a);
        ch.d();
    }

    public final void run() {
        if (!e) {
            e = true;
            while (e) {
                Exception exception;
                try {
                    if (f.a) {
                        dm.a.repaint();
                        try {
                            Thread.sleep(50L);
                        }
                        catch (InterruptedException interruptedException) {
                            exception = interruptedException;
                            interruptedException.printStackTrace();
                        }
                        continue;
                    }
                    f.a();
                    long l2 = System.currentTimeMillis() - b;
                    if (l2 < (long)b) {
                        try {
                            Thread.sleep((long)b - l2);
                        }
                        catch (InterruptedException interruptedException) {}
                    } else {
                        Thread.sleep(10L);
                    }
                    if (ek.c) {
                        ek.a -= System.currentTimeMillis() - b;
                        ek.c = false;
                    }
                    b = System.currentTimeMillis();
                    if (d) continue;
                    if (ax.a()) {
                        ax.a();
                    }
                    if (!ed.f) {
                        cc.a();
                    }
                    this.a.a(rpg.a.a, rpg.a.b);
                }
                catch (Exception exception2) {
                    exception = exception2;
                    exception2.printStackTrace();
                }
            }
        }
    }

    public static void e() {
        long l2 = System.currentTimeMillis() - b;
        if (l2 < (long)b) {
            try {
                Thread.sleep((long)b - l2);
                return;
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
        Thread.yield();
    }

    public static void a(int n2) {
        b = 1000 / n2;
    }

    public final void f() {
        rpg.c.a(a);
    }

    public final void g() {
        rpg.c.a(10);
    }

    public final void h() {
        rpg.c.a(20);
    }

    public static void a(byte by2) {
        b = by2;
        a = a[by2];
    }

    public final void i() {
        Object object = this;
        rpg.c.a(20);
        try {
            object = this;
            byte[] byArray = rpg.b.a();
            object = byArray;
            object = byArray;
            a = (byte)((byArray[0] & 0xF0) >> 4);
            f = (object[0] & 8) != 0;
            f = false;
            g = (object[0] & 4) != 0;
            b = (object[0] & 2) != 0;
            a = (object[0] & 1) != 0;
            b = (byte)((object[1] & 0xF0) >> 4);
            e = (byte)(object[1] & 0xF);
            c = (byte)object[2];
            a = rpg.g.a((byte[])object, 3);
            ed.f = rpg.g.a((byte[])object, 11);
            d = (byte)object[15];
            c = object[16] == true;
        }
        catch (Exception exception) {
            try {
                if (a == 0L) {
                    a = rpg.g.a();
                }
                this.j();
            }
            catch (Exception exception2) {}
        }
        rpg.c.a(b);
    }

    public final void j() {
        byte[] byArray = new byte[24];
        int n2 = 0 | (a & 0xF) << 4;
        if (f) {
            n2 |= 8;
        }
        if (g) {
            n2 |= 4;
        }
        if (b) {
            n2 |= 2;
        }
        if (a) {
            n2 |= 1;
        }
        byArray[0] = (byte)n2;
        byArray[1] = (byte)((b & 0xF) << 4 | e);
        byArray[2] = c;
        rpg.g.a(a, byArray, 3);
        rpg.g.a(ed.f, byArray, 11);
        byArray[15] = d;
        byArray[16] = (byte)(c ? 1 : 0);
        rpg.b.a(byArray);
    }

    public static final void k() {
        if (a) {
            a.a();
        }
    }

    static {
        a = null;
        e = false;
    }
}

