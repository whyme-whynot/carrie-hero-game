/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class au {
    private static ch a;
    static au a;
    private int[] a;
    private int[] b;
    private boolean[] a;

    public static au a() {
        return a;
    }

    public au(ch ch2) {
        a = ch2;
        int n2 = k.a.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = k.a[i2];
            ac.a(n3);
        }
        a = this;
    }

    public static ac a(int n2) {
        if (n2 < 6) {
            return ac.a(n2);
        }
        return null;
    }

    public final void a() {
        Object object;
        if (bw.a == -1L) {
            object = this.a(new int[]{0});
        } else {
            object = this;
            object = ((au)object).a(k.a);
        }
        bd.a(k.b, 1, (byte[])object);
    }

    public static void b() {
        int n2 = k.a.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = k.a[i2];
            ac ac2 = ac.a(n3);
            if (ac2 == null) continue;
            ac2.a();
        }
    }

    private byte[] a(int[] nArray) {
        int n2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n3 = nArray.length;
        byte[][] byArrayArray = new byte[n3][];
        for (n2 = 0; n2 < n3; ++n2) {
            int n4 = nArray[n2];
            ac ac2 = ac.a(n4);
            if (ac2 == null) continue;
            byArrayArray[n2] = ac2.a();
        }
        au.a(byteArrayOutputStream, byArrayArray);
        for (n2 = 0; n2 < n3; ++n2) {
            if (byArrayArray[n2] == null) continue;
            byteArrayOutputStream.write(byArrayArray[n2], 0, byArrayArray[n2].length);
        }
        byte[] byArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        }
        catch (IOException iOException) {
        }
        catch (Throwable throwable) {
            throw throwable;
        }
        return byArray;
    }

    final boolean a(byte[] object) {
        boolean bl2 = true;
        object = new ByteArrayInputStream((byte[])object);
        object = new DataInputStream((InputStream)object);
        try {
            int n2;
            ((DataInputStream)object).readByte();
            int n3 = ((DataInputStream)object).readByte();
            this.a = new int[n3];
            this.b = new int[n3];
            this.a = new boolean[n3];
            int[] nArray = new int[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                nArray[n2] = ((DataInputStream)object).readInt();
                this.a[n2] = nArray[n2];
            }
            for (n2 = 0; n2 < n3; ++n2) {
                int n4;
                byte[] byArray = new byte[nArray[n2]];
                if (nArray[n2] == 0) continue;
                ((DataInputStream)object).read(byArray, 0, nArray[n2]);
                this.b[n2] = n4 = byArray[0];
                this.a[n2] = false;
                ac ac2 = au.a(n4);
                if (ac2 == null) continue;
                if (!ac2.a(byArray)) {
                    bl2 = false;
                    continue;
                }
                this.a[n2] = true;
            }
        }
        catch (IOException iOException) {
            bl2 = false;
        }
        return bl2;
    }

    private static void a(ByteArrayOutputStream outputStream, byte[][] byArray) {
        outputStream = new DataOutputStream(outputStream);
        try {
            ((DataOutputStream)outputStream).writeByte(0);
            ((DataOutputStream)outputStream).writeByte(byArray.length);
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                if (byArray[i2] == null) {
                    ((DataOutputStream)outputStream).writeInt(0);
                    continue;
                }
                ((DataOutputStream)outputStream).writeInt(byArray[i2].length);
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
        catch (Throwable throwable) {
            throw throwable;
        }
    }

    public au() {
    }

    public static void a(byte by2) {
        dm.a.vibrate(80);
    }
}

