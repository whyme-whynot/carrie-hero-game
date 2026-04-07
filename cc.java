/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import rpg.c;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cc
implements d {
    private static int a = 10;
    public static long a;
    private static byte a;
    private static byte b;
    private static Player[] a;
    private static Player a;
    public static boolean a;
    private static byte c;
    private static final byte[] a;

    public static final void a() {
        if (!a) {
            return;
        }
        if (!rpg.c.b) {
            return;
        }
        if (a[14] == null) {
            return;
        }
        if (a == 14 && a[14].getState() == 400) {
            return;
        }
        if (a != 0L && a > System.currentTimeMillis()) {
            return;
        }
        try {
            Thread.sleep(250L);
        }
        catch (Exception exception) {}
        cc.a((byte)14, true);
        a = 0L;
    }

    public static final void b() {
        if (a == null || a.getState() != 400) {
            a = (byte)-1;
            return;
        }
        try {
            a.stop();
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
        a = (byte)-1;
    }

    public static final void c() {
        if (a == 14) {
            a = false;
            cc.b();
        }
    }

    public static final void d() {
        cc.c();
        a = System.currentTimeMillis() << 1;
    }

    public static final void e() {
        a = 0L;
        cc.a();
    }

    public static final void f() {
        cc.c();
        cc.k();
    }

    public static final void a(byte by2, boolean bl2) {
        try {
            cc.b();
            if (a != by2) {
                a = a[by2];
            } else if (a == null) {
                byte by3 = by2;
                if (by3 == 14) {
                    cc.a(b);
                } else {
                    cc.b(by3);
                }
                a = a[by3];
            }
            a = by2;
            if (a != null && a.getState() != 400) {
                a.setLoopCount(bl2 ? -1 : 1);
                a.start();
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
        a = System.currentTimeMillis() + 3000L;
    }

    public static final void b(byte by2, boolean bl2) {
        cc.c();
        cc.c();
        cc.k();
        cc.a(by2);
        if (bl2) {
            a = 0L;
            cc.a();
            return;
        }
        by2 = 0;
        by2 = (byte)14;
        cc.a((byte)14, false);
    }

    public static final void a(int n2) {
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > a) {
            n2 = a;
        }
        if (a != null) {
            try {
                VolumeControl volumeControl;
                if (a.getState() != 400 && (volumeControl = (VolumeControl)a.getControl("VolumeControl")) != null) {
                    volumeControl.setLevel(n2 * 100 / a);
                }
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static final void a(byte by2) {
        if (by2 >= 17) {
            return;
        }
        c = by2;
        try {
            Object object = e.a("/snd/b/" + by2);
            object = new ByteArrayInputStream((byte[])object);
            cc.a[14] = Manager.createPlayer((InputStream)object, (String)"audio/midi");
            a[14].realize();
            a[14].prefetch();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private static void k() {
        if (a[14] != null) {
            a[14].close();
            cc.a[14] = null;
        }
    }

    public static final void g() {
        cc.b(10);
        cc.b(11);
        cc.b(13);
        for (int i2 = 1; i2 <= 4; ++i2) {
            cc.b(i2);
        }
    }

    public static final void h() {
        for (int i2 = 0; i2 < 6; ++i2) {
            if (a[a[i2]] == null) continue;
            cc.a[cc.a[i2]] = null;
        }
        cc.b(a[ed.b]);
        try {
            Object object = e.a("/snd/e/" + (ed.a() ? 12 : 11));
            object = new ByteArrayInputStream((byte[])object);
            cc.a[11] = Manager.createPlayer((InputStream)object, (String)"audio/x-wav");
            a[11].realize();
            a[11].prefetch();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static final void b(int n2) {
        try {
            Object object = e.a("/snd/e/" + n2);
            object = new ByteArrayInputStream((byte[])object);
            cc.a[n2] = Manager.createPlayer((InputStream)object, (String)"audio/x-wav");
            a[n2].realize();
            a[n2].prefetch();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static void i() {
        if (a == 14) {
            cc.b();
            if (c >= 0) {
                cc.k();
            }
        }
    }

    public static void j() {
        if (c >= 0) {
            cc.a(c);
        }
    }

    static {
        a = (byte)-1;
        b = (byte)-1;
        a = new Player[15];
        a = true;
        c = (byte)-1;
        a = new byte[]{8, 5, 7, 9, 8, 6};
    }
}

