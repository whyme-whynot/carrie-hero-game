/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cv
extends ac {
    static int a;
    static int b;
    private static byte a;

    public cv() {
        dr dr2 = new dr();
        this.a(dr2);
        a = -1;
        b = -1;
        a = (byte)-1;
    }

    public static int a() {
        return b;
    }

    public static int b() {
        return a;
    }

    public final void b() {
        InputStream inputStream = this.a();
        if (inputStream != null) {
            try {
                inputStream = ac.a();
                a = ((DataInputStream)inputStream).readByte();
            }
            catch (IOException iOException) {}
            ac.d();
        }
    }

    public final void a() {
        DataOutputStream dataOutputStream = ac.a();
        try {
            dataOutputStream.writeByte(a);
        }
        catch (IOException iOException) {}
        this.e();
        ac.c();
    }

    public final String a() {
        return "TELEM_LOTTERY";
    }

    final byte[] a() {
        Object object = ac.a();
        try {
            ac.a((DataOutputStream)object, 2, 0);
            ac.a((DataOutputStream)object, null, null);
        }
        catch (IOException iOException) {}
        object = ac.a.toByteArray();
        ac.c();
        return object;
    }

    final boolean a(byte[] object) {
        boolean bl2 = true;
        ac.a((byte[])object);
        object = ac.a();
        try {
            ac.a((DataInputStream)object);
            a = ((DataInputStream)object).readInt();
            b = ((DataInputStream)object).readInt();
            this.a((DataInputStream)object);
        }
        catch (IOException iOException) {
            bl2 = false;
        }
        a = (byte)cv.c();
        au.b();
        ac.d();
        return bl2;
    }

    private static int c() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(5);
    }

    public static boolean a() {
        return a != cv.c() && cs.a.size() >= 2;
    }
}

