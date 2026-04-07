/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connection
 *  javax.microedition.io.Connector
 *  javax.microedition.io.HttpConnection
 */
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bd
implements Runnable {
    private static Thread a;
    private static String a;
    private static int a;
    private static int b;
    private static int c;
    private static byte[] a;
    private static ab a;

    public static int a() {
        return b;
    }

    public static int b() {
        return c;
    }

    public static void a(ab ab2) {
        a = ab2;
    }

    public static void a(String string, int n2, byte[] byArray) {
        if (b != 1) {
            if (ax.a != null && !(ax.a instanceof al)) {
                ax.a();
            }
            if (a == null) {
                a = new al();
            }
            "Network".getBytes();
            ax.a(a);
            b = 1;
            c = 0;
            a = string;
            a = byArray;
            a = 1;
            a = new Thread(new bd());
            a.start();
        }
    }

    public static byte[] a() {
        return a;
    }

    public static void a() {
        a.interrupt();
        b = 0;
    }

    public final void run() {
        ++c;
        if (a == 0) {
            bd bd2 = this;
            Connection connection = bd2.a(a);
            if (connection != null && connection instanceof HttpConnection) {
                a = bd2.a((HttpConnection)connection);
            }
        } else if (a == 1) {
            Object object = this;
            Connection connection = ((bd)object).a(a);
            ++c;
            if (connection != null && connection instanceof HttpConnection) {
                byte[] byArray = ((bd)object).b((HttpConnection)connection);
                object = byArray;
                if (byArray != null) {
                    a = (byte[])object;
                }
            }
        }
        if (b == 1 && b != 3) {
            b = 2;
        }
    }

    private Connection a(String string) {
        try {
            return Connector.open((String)string, (int)3, (boolean)true);
        }
        catch (Exception exception) {
            bd.a(0, exception.getMessage());
            return null;
        }
    }

    private byte[] a(HttpConnection httpConnection) {
        byte[] byArray = null;
        try {
            int n2 = httpConnection.getResponseCode();
            ++c;
            if (n2 != 200) {
                bd.a(1, "HTTP error code: " + n2);
                return null;
            }
            InputStream inputStream = httpConnection.openInputStream();
            ++c;
            int n3 = (int)httpConnection.getLength();
            if (n3 > 0) {
                int n4 = 0;
                byArray = new byte[n3];
                for (int i2 = 0; i2 != n3 && n4 != -1; i2 += n4) {
                    n4 = inputStream.read(byArray, i2, n3 - i2);
                }
            } else {
                int n5;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while ((n5 = inputStream.read()) != -1) {
                    byteArrayOutputStream.write(n5);
                }
                byArray = byteArrayOutputStream.toByteArray();
            }
            ++c;
        }
        catch (IOException iOException) {
            bd.a(2, iOException.getMessage());
        }
        return byArray;
    }

    private byte[] b(HttpConnection httpConnection) {
        try {
            httpConnection.setRequestMethod("POST");
            httpConnection.setRequestProperty("Content-Type", "application/octet-stream");
            httpConnection.setRequestProperty("Connection", "close");
            httpConnection.setRequestProperty("Content-Length", Integer.toString(a.length));
            httpConnection.setRequestProperty("User-Agent", "");
            OutputStream outputStream = httpConnection.openOutputStream();
            ++c;
            outputStream.write(a);
            ++c;
            outputStream.flush();
            ++c;
            return this.a(httpConnection);
        }
        catch (IOException iOException) {
            bd.a(3, iOException.getMessage());
            return null;
        }
    }

    private static void a(int n2, String string) {
        b = 3;
        String string2 = "OK";
        switch (n2) {
            case 0: {
                string2 = "Can not open " + a + " ! \n" + string;
                break;
            }
            case 1: {
                string2 = string;
                break;
            }
            case 2: {
                string2 = string;
                break;
            }
            case 3: {
                string2 = "Post fail " + a + " ! |" + string;
            }
        }
        a = string2.getBytes();
    }

    static {
        b = 0;
        a = null;
    }
}

