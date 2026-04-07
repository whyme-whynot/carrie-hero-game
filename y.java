/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class y
extends er {
    protected static byte a = (byte)2;
    protected static byte b = (byte)-5;
    public byte c;
    protected short a;
    protected int a;
    protected byte d;
    public boolean a;
    public boolean b;

    abstract void a(int var1, int var2);

    abstract void a();

    y(byte by2, byte by3, byte by4, byte by5, boolean bl2) {
        super((short)(by4 << 4), (short)(by5 << 4), (byte)8, (byte)(8 + a));
        this.b = true;
        this.c = by2;
        this.d = by3;
        this.a = -1;
        this.a = false;
    }

    y(byte by2, byte by3, short s2, short s3, boolean bl2) {
        super(s2, s3, (byte)8, (byte)(8 + (bl2 ? a : b)));
        this.b = bl2;
        this.c = by2;
        this.d = 1;
        this.a = -1;
        this.a = false;
    }

    public final void b(int n2, int n3) {
        y y2 = this;
        ++y2.a;
        y2.a();
        if (this.a) {
            ed.a.d(this);
            return;
        }
        this.a(n2, n3);
    }
}

