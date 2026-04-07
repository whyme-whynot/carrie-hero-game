/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bx
extends ba {
    public byte d;
    public byte e;
    public byte f;
    public byte g;
    public short a;
    public short b;
    public short c;
    public short d;
    public byte h;
    private static byte[] d = new byte[]{5, 5, 5, 5, 50, 1, 8, 5, 1, 100, 8, 8, 8, 8, 1, 3};
    public byte[] c = new byte[]{-3, -3, -3, -3, -3, -3};
    public byte i;

    public bx(byte by2, byte by3) {
        super(by2, by3);
        this.e = by3 < 16 ? (byte)0 : 1;
        this.i = (byte)-1;
    }

    protected final byte a() {
        int n2 = super.a();
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            n2 += this.c[i2] << ((i2 & 1) == 0 ? 2 : 3);
        }
        return (byte)(n2 % 100);
    }

    protected final DataOutputStream a(DataOutputStream dataOutputStream) {
        dataOutputStream = super.a(dataOutputStream);
        dataOutputStream.writeShort(this.b);
        dataOutputStream.writeShort(this.c);
        dataOutputStream.writeShort(this.d);
        dataOutputStream.writeByte(this.h);
        ((OutputStream)dataOutputStream).write(this.c);
        dataOutputStream.write(this.i);
        return dataOutputStream;
    }

    protected final void a(DataInputStream dataInputStream) {
        super.a(dataInputStream);
        this.b = dataInputStream.readShort();
        this.c = dataInputStream.readShort();
        this.d = dataInputStream.readShort();
        this.h = dataInputStream.readByte();
        dataInputStream.read(this.c);
        this.i = dataInputStream.readByte();
    }

    protected final int a(byte[] byArray, int n2) {
        n2 = super.a(byArray, n2);
        this.d = byArray[n2++];
        this.e = byArray[n2++];
        this.f = byArray[n2++];
        this.g = byArray[n2++];
        this.a = rpg.g.b(byArray, n2);
        this.b = rpg.g.b(byArray, n2 += 2);
        this.c = rpg.g.b(byArray, n2 += 2);
        this.d = rpg.g.b(byArray, n2 += 2);
        n2 += 2;
        this.h = byArray[n2++];
        System.arraycopy(byArray, n2, this.c, 0, this.c.length);
        n2 += this.c.length;
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            if (this.c[i2] != 100) continue;
            this.c[i2] = (byte)rpg.g.a(0, 15);
        }
        return n2;
    }

    public final int a(int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            if (this.c[i2] != n2) continue;
            n3 += d[n2];
        }
        return n3;
    }

    public final int a() {
        int n2;
        for (n2 = 0; n2 < this.c.length && this.c[n2] != -3; ++n2) {
        }
        return n2;
    }
}

