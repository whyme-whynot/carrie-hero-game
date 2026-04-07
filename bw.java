/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bw
extends ac {
    public static long a = -1L;
    public static long b;
    private static byte a;
    private static byte b;
    private static byte c;

    public bw() {
        b = System.currentTimeMillis();
    }

    public static void a(byte by2, byte by3, byte by4) {
        a = by2;
        b = by3;
        c = by4;
    }

    public final String a() {
        return "TELEM_INFO";
    }

    public final void a() {
        DataOutputStream dataOutputStream = ac.a();
        try {
            dataOutputStream.writeLong(a);
            dataOutputStream.writeLong(b);
        }
        catch (IOException iOException) {}
        this.e();
        ac.c();
    }

    public final void b() {
        InputStream inputStream = this.a();
        if (inputStream != null) {
            try {
                inputStream = ac.a();
                a = ((DataInputStream)inputStream).readLong();
                b = ((DataInputStream)inputStream).readLong();
            }
            catch (IOException iOException) {}
            ac.d();
        }
    }

    public final byte[] a() {
        Object object = ac.a();
        int n2 = 0;
        n2 += 8;
        if (a == -1L) {
            n2 += 4;
            n2 += 4;
            ++n2;
            n2 += 3;
            ++n2;
            n2 += 8;
        }
        try {
            ac.a((DataOutputStream)object, 0, n2);
            ((DataOutputStream)object).writeLong(a);
            if (a == -1L) {
                ((DataOutputStream)object).writeInt(ac.a(0, 0));
                ((DataOutputStream)object).writeInt(7);
                ((DataOutputStream)object).writeByte(1);
                ((DataOutputStream)object).writeByte(a);
                ((DataOutputStream)object).writeByte(b);
                ((DataOutputStream)object).writeByte(c);
                ((DataOutputStream)object).writeByte(2);
                ((DataOutputStream)object).writeLong(b);
            }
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
            a = ((DataInputStream)object).readLong();
            ((DataInputStream)object).readByte();
            ((DataInputStream)object).readByte();
            ((DataInputStream)object).readByte();
            this.a((DataInputStream)object);
        }
        catch (IOException iOException) {
            bl2 = false;
        }
        ac.d();
        return bl2;
    }

    static {
        a = 1;
        b = 0;
        c = 0;
    }
}

