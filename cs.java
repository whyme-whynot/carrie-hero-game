/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cs
extends ac {
    public static Vector a = new Vector();

    public cs() {
        eh eh2 = new eh();
        this.a(eh2);
    }

    public final String a() {
        return "TELEM_TELEM";
    }

    public final void b() {
        a.removeAllElements();
        InputStream inputStream = this.a();
        if (inputStream != null) {
            try {
                inputStream = ac.a();
                int n2 = ((DataInputStream)inputStream).readInt();
                for (int i2 = 0; i2 < n2; ++i2) {
                    dl dl2 = new dl();
                    new dl().a = ((DataInputStream)inputStream).readShort();
                    dl2.a = ((DataInputStream)inputStream).readInt();
                    short s2 = ((DataInputStream)inputStream).readShort();
                    byte[] byArray = new byte[s2];
                    ((DataInputStream)inputStream).read(byArray);
                    dl2.a = new String(byArray);
                    a.addElement(dl2);
                    System.out.println("Load Event" + dl2.a + " : " + dl2.a);
                }
            }
            catch (IOException iOException) {}
            ac.d();
        }
    }

    public final void a() {
        byte[][] byArrayArray = new byte[a.size()][];
        cs.a(byArrayArray);
        DataOutputStream dataOutputStream = ac.a();
        try {
            dataOutputStream.writeInt(byArrayArray.length);
            for (int i2 = 0; i2 < byArrayArray.length; ++i2) {
                ((OutputStream)dataOutputStream).write(byArrayArray[i2]);
            }
        }
        catch (IOException iOException) {}
        this.e();
        ac.c();
    }

    final byte[] a() {
        Object object;
        byte[][] byArrayArray = new byte[a.size()][];
        int n2 = cs.a(byArrayArray);
        n2 += 2;
        try {
            object = ac.a();
            ac.a((DataOutputStream)object, 1, n2);
            if (n2 > 0) {
                ((DataOutputStream)object).writeShort(byArrayArray.length);
                for (n2 = 0; n2 < byArrayArray.length; ++n2) {
                    ((OutputStream)object).write(byArrayArray[n2]);
                }
            }
            ac.a((DataOutputStream)object, null, null);
        }
        catch (IOException iOException) {}
        object = ac.a.toByteArray();
        ac.c();
        return object;
    }

    private static int a(byte[][] byArray) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n2 = 0;
        try {
            for (int i2 = 0; i2 < a.size(); ++i2) {
                Object object = (dl)a.elementAt(i2);
                dataOutputStream.writeShort(((dl)object).a);
                dataOutputStream.writeInt(((dl)object).a);
                if (((dl)object).a == null || ((dl)object).a.length() == 0) {
                    dataOutputStream.writeShort(0);
                } else {
                    object = ((dl)object).a.getBytes();
                    dataOutputStream.writeShort(((Object)object).length);
                    ((OutputStream)dataOutputStream).write((byte[])object);
                }
                byArray[i2] = byteArrayOutputStream.toByteArray();
                n2 += byArray[i2].length;
                byteArrayOutputStream.reset();
            }
        }
        catch (IOException iOException) {}
        try {
            dataOutputStream.close();
            byteArrayOutputStream.close();
        }
        catch (IOException iOException) {
        }
        catch (Throwable throwable) {
            throw throwable;
        }
        return n2;
    }

    final boolean a(byte[] object) {
        boolean bl2 = true;
        ac.a(object);
        object = ac.a();
        try {
            ac.a((DataInputStream)object);
            this.a((DataInputStream)object);
        }
        catch (IOException iOException) {
            bl2 = false;
        }
        return bl2;
    }

    public static void a(int n2) {
        cs.a(n2, null);
    }

    public static void a(int n2, int n3) {
        cs.a(65, "" + n3);
    }

    public static void a(int n2, String string) {
        dl dl2 = new dl();
        new dl().a = (short)n2;
        dl2.a = (int)(System.currentTimeMillis() - bw.b);
        dl2.a = string;
        a.addElement(dl2);
        if (a.size() > 200) {
            a.removeElementAt(0);
        }
        System.out.println("Add event id:" + n2 + " param:" + string);
    }

    public static void f() {
        a.removeAllElements();
    }
}

