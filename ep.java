/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ep
implements Runnable {
    private static final String[] a = new String[]{"01", "06", "03", "03", "03", "15", "10", "10"};
    private static final byte[][] a;
    private static final byte[] a;
    private static final byte[][] b;
    private static int b;
    private boolean b;
    private String[] b;
    private String a;
    private String b = null;
    private static a a;
    private int c;
    private String c;
    private String d = null;
    private static MIDlet a;
    private static int d;
    public static long a;
    public static int a;
    private static int e;
    public static boolean a;
    private String e = "";
    private boolean c = false;

    public ep(MIDlet mIDlet) {
        a = mIDlet;
        a = new a(a);
        this.c = a.a();
        this.c = a.getAppProperty("EA-Porting-Test-SMS-Mode");
        if (this.c != null) {
            this.c = this.c.trim().length() <= 0 ? null : this.c.toLowerCase().trim();
        }
        this.d = a.getAppProperty("EA-Porting-Test-SMS-Phone");
        if (this.d != null) {
            if (this.d.trim().length() <= 0) {
                this.d = null;
                return;
            }
            this.d = this.d.toLowerCase().trim();
        }
    }

    public final byte[] a(int n2) {
        byte[] byArray = new byte[2];
        byte[] byArray2 = byArray;
        byArray[0] = a[n2];
        byArray2[1] = b[this.c][n2];
        return byArray2;
    }

    public final boolean a(int n2) {
        a = System.currentTimeMillis();
        e = n2;
        System.out.println("send pay : " + n2);
        this.c = false;
        if (this.c != null) {
            return !this.c.equals("false");
        }
        this.b = null;
        b = a[this.c][n2];
        this.a = a[n2];
        if (this.c == 0) {
            b = a[1][n2];
            ep ep2 = this;
            String string = a.a();
            String string2 = a.b();
            String string3 = a.d();
            String string4 = a.c();
            String string5 = a.e();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(" 146 ");
            stringBuffer.append("011 ");
            stringBuffer.append("Z600 ");
            stringBuffer.append(string + " ");
            stringBuffer.append(string2 + " ");
            stringBuffer.append(string3 + " ");
            stringBuffer.append(string4 + " ");
            stringBuffer.append(string5 + " ");
            stringBuffer.append(ep2.a + " ");
            stringBuffer.append(0);
            stringBuffer.append(b + " ");
            stringBuffer.append("Z600");
            ep2.b = stringBuffer.toString();
            this.b = a.a(a[this.c][n2]);
            this.b[0] = this.b[0] + this.b;
        } else if (this.c == 1) {
            this.b = a.a(b, Integer.parseInt("146"));
        }
        if (this.d != null) {
            this.b[1] = this.d;
        }
        this.b = false;
        a = false;
        new Thread(this).start();
        while (!a) {
            try {
                Canvas canvas = (Canvas)Display.getDisplay((MIDlet)a).getCurrent();
                canvas.repaint();
                canvas.serviceRepaints();
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                InterruptedException interruptedException2 = interruptedException;
                interruptedException.printStackTrace();
            }
        }
        return this.b;
    }

    private boolean a(String[] stringArray) {
        boolean bl2 = true;
        return bl2;
    }

    public final void run() {
        this.b = this.a(this.b);
        if (this.b) {
            d = a[0][e];
            if (this.c != 1 && d == 4) {
                d = 2;
            }
            cs.a(64, "" + d);
        }
        a = true;
    }

    static {
        byte[][] byArrayArray = new byte[][]{{4, 2, 2, 2, 2, 1, 1, 1}, {1, 2, 3, 3, 3, 4, 5, 5}};
        a = byArrayArray;
        a = byArrayArray[0];
        b = new byte[][]{{2, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1}};
        b = 1;
        a = null;
        d = 0;
        a = true;
    }
}

