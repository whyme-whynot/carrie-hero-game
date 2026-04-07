/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import rpg.a;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ba {
    private byte d;
    public long a;
    public byte a;
    public byte b;
    public byte c = 1;
    public int a;
    public byte[] a;
    public byte[] b = null;
    private boolean a = true;

    protected ba(byte by2, byte by3) {
        this.a = by2;
        this.b = by3;
        this.c = 1;
    }

    public static final synchronized ba a(byte by2, byte by3) {
        ba ba2 = by2 >= 0 && by2 <= 15 ? new bx(by2, by3) : (by2 == 18 ? new es(by2, by3) : (by2 == 17 ? new bk(by2, by3) : new ba(by2, by3)));
        byte[] byArray = e.a("/itm/" + (by2 < 10 ? "0" : "") + by2, (int)by3);
        if (!e.a(byArray)) {
            ba2 = null;
        } else {
            try {
                int n2 = ba2.a(byArray, 0);
                if (by2 == 19) {
                    ba2.a = byArray[n2] != 0;
                }
            }
            catch (Exception exception) {
                ba2 = null;
            }
        }
        return ba2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final ba a(byte[] byArray) {
        ba ba2;
        block16: {
            ba2 = null;
            ByteArrayInputStream byteArrayInputStream = null;
            FilterInputStream filterInputStream = null;
            try {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
                filterInputStream = new DataInputStream(byteArrayInputStream);
                byte by2 = ((DataInputStream)filterInputStream).readByte();
                byte by3 = ((DataInputStream)filterInputStream).readByte();
                ba2 = ba.a(by2, by3);
                if (ba2 != null) {
                    ba2.a((DataInputStream)filterInputStream);
                }
            }
            catch (Exception exception) {
                ba2 = null;
                try {
                    filterInputStream.close();
                }
                catch (Exception exception2) {}
                try {
                    byteArrayInputStream.close();
                }
                catch (Exception exception3) {}
                break block16;
            }
            catch (Throwable throwable) {
                try {
                    filterInputStream.close();
                }
                catch (Exception exception) {}
                try {
                    byteArrayInputStream.close();
                    throw throwable;
                }
                catch (Exception exception) {}
                throw throwable;
            }
            try {
                filterInputStream.close();
            }
            catch (Exception exception) {}
            try {
                byteArrayInputStream.close();
            }
            catch (Exception exception) {}
        }
        if (ba2 == null) return ba2;
        if (ba2.a() == ba2.d) return ba2;
        return null;
    }

    public static final byte[] a(ba ba2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        ba2.d = ba2.a();
        try {
            dataOutputStream = ba2.a(dataOutputStream);
            dataOutputStream.close();
            byteArrayOutputStream.close();
        }
        catch (Exception exception) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    protected byte a() {
        int n2 = 0 + ba.a(this.a, 10);
        n2 += ba.a(this.a, 100);
        n2 += ba.a(this.a, 100000);
        n2 += this.c << 3;
        n2 += this.a << 6;
        return (byte)((n2 += this.b << 3) % 100);
    }

    private static int a(long l2, int n2) {
        if (l2 == 0L) {
            return 0;
        }
        return (int)(l2 / (long)n2 % 10L);
    }

    protected DataOutputStream a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(this.a);
        dataOutputStream.writeByte(this.b);
        dataOutputStream.writeByte(this.c);
        dataOutputStream.writeLong(this.a);
        dataOutputStream.writeByte(this.d);
        return dataOutputStream;
    }

    protected void a(DataInputStream dataInputStream) {
        this.c = dataInputStream.readByte();
        this.a = dataInputStream.readLong();
        this.d = dataInputStream.readByte();
    }

    protected int a(byte[] byArray, int n2) {
        byte by2 = byArray[n2++];
        this.a = new byte[by2];
        System.arraycopy(byArray, n2, this.a, 0, by2);
        this.a = g.a(byArray, n2 += by2);
        n2 += 4;
        this.a = System.currentTimeMillis();
        by2 = byArray[n2++];
        this.b = new byte[by2];
        System.arraycopy(byArray, n2, this.b, 0, by2);
        return n2 += by2;
    }

    public final void a(int n2) {
        this.c = (byte)(this.c + n2);
    }

    public final void a(dd dd2, int n2, int n3) {
        this.a(dd2, n2, n3, false, true);
    }

    /*
     * WARNING - void declaration
     */
    public final void a(dd dd2, int n2, int n3, boolean bl2, boolean bl3) {
        void var5_6;
        if (bl2) {
            dd2.b(n2 + 1, n3 + 1, 12, 12);
        } else {
            dd2.b(n2, n3, 14, 14);
        }
        if (var5_6 != false) {
            dd2.a(e.k[29], n2, n3, 20);
        }
        int n4 = this.a + (this.a == 20 ? this.b : (byte)0);
        dd2.a(e.k[n4], n2 + 7, n3 + 7, 3);
        rpg.a.a(dd2);
    }

    public final boolean a() {
        return this.a == 20 && this.b >= 2;
    }

    public final boolean b() {
        return this instanceof bx;
    }

    public final boolean c() {
        return this instanceof bx && ((bx)this).i >= 0;
    }

    public final boolean d() {
        return this.a;
    }
}

