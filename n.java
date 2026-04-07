/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class n {
    private byte[] a;
    private int a = 0;
    private int b = 0;

    public static n a(n n2) {
        n n3 = n2;
        n2 = new n();
        new n().a = n3.a;
        n2.a = n3.a;
        n2.b = n3.b;
        return n2;
    }

    public static n a(byte[] object) {
        byte[] byArray = object;
        object = new n();
        new n().a = byArray;
        byArray = object;
        byArray.a(0, byArray.a != null ? byArray.a.length : 0);
        return object;
    }

    private n() {
    }

    public final void a(int n2) {
        this.a = n2;
    }

    public final void a(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public final int a() {
        return this.a;
    }

    public final void a(byte[] byArray, int n2) {
        if (this.a != null) {
            System.arraycopy(this.a, this.a, byArray, 0, n2);
            this.a += n2;
        }
    }

    public final byte a() {
        if (this.a != null) {
            return this.a[this.a++];
        }
        return 0;
    }

    public final short a() {
        short s2;
        if (this.a == null) {
            return 0;
        }
        if ((s2 = (short)this.a[this.a++]) < 0) {
            s2 = (short)(s2 + 256);
        }
        return (short)(s2 + (this.a[this.a++] << 8));
    }

    public final int b() {
        if (this.a == null) {
            return 0;
        }
        int n2 = this.a[this.a++];
        int n3 = this.a[this.a++];
        if (n2 < 0) {
            n2 += 256;
        }
        if (n3 < 0) {
            n3 += 256;
        }
        return n2 += n3 << 8;
    }

    public final boolean a() {
        return this.a >= this.b;
    }
}

