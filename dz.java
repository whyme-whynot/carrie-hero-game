/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import rpg.b;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class dz
extends q
implements Runnable {
    public static String a = null;
    protected static boolean e = false;
    protected static int f = 0;
    protected static bt[] a = null;
    protected boolean f = true;
    protected static byte[] a = null;
    protected static byte[] b = null;

    public dz(o o2, byte by2) {
        super(o2, by2);
    }

    protected final void a() {
        long l2 = System.currentTimeMillis();
        ed.a[ed.j] = l2;
        ed.a = l2;
        ed.b = l2;
        ed.l();
    }

    public dz(o o2, byte by2, byte by3, byte by4) {
        super(o2, by2, by3, by4);
    }

    public final void run() {
        dz.h();
        ed.m();
    }

    protected final void a(byte[] byArray, boolean bl2, boolean bl3) {
        if (bl2) {
            this.c();
            ((o)this).b = new cd((o)this, rpg.e.h.a(4));
        }
    }

    public final void g() {
        byte[] byArray = c.a((byte)30, null);
        this.a(byArray, true, false);
    }

    protected static void h() {
        int n2;
        byte[] byArray = rpg.b.b();
        if (byArray == null) {
            byArray = new byte[6];
            f = 0;
            g.a(0, byArray, 0);
            byArray[4] = 84;
            byArray[5] = 0;
            rpg.b.b(byArray);
        }
        int n3 = 0;
        f = g.a(byArray, 0);
        n3 += 4;
        ++n3;
        int n4 = byArray[4];
        int n5 = (n4 - 1) / 28 + 1;
        if (n5 <= 0) {
            n5 = 1;
        }
        a = new bt[n5];
        n5 = 0;
        while (n4 > 0) {
            n2 = Math.min(28, n4);
            n4 -= n2;
            dz.a[n5++] = new bt((byte)n2);
        }
        ++n3;
        n2 = byArray[5];
        n5 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            n4 = byArray[n3++];
            byte[] byArray2 = new byte[n4];
            System.arraycopy(byArray, n3, byArray2, 0, n4);
            n3 += n4;
            ba ba2 = ba.a(byArray2);
            if (ba2 == null) continue;
            a[n5].a(ba2, (int)ba2.c);
            if (a[n5].a() < dz.a[n5].a) continue;
            ++n5;
        }
    }

    protected static void i() {
        try {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(f);
            dataOutputStream.writeByte(84);
            int n3 = 0;
            for (n2 = 0; n2 < 3; ++n2) {
                n3 += a[n2].a();
            }
            dataOutputStream.writeByte(n3);
            for (n2 = 0; n2 < 3; ++n2) {
                n3 = a[n2].a();
                for (int i2 = 0; i2 < n3; ++i2) {
                    Object object = a[n2].a(i2);
                    if (object == null) continue;
                    object = ba.a((ba)object);
                    dataOutputStream.writeByte(((Object)object).length);
                    ((OutputStream)dataOutputStream).write((byte[])object);
                }
            }
            rpg.b.b(byteArrayOutputStream.toByteArray());
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static final void j() {
        if (c.a()) {
            c.a(false);
        }
        ed.g();
        a = null;
        cc.e();
    }

    protected void b(dd dd2) {
    }
}

