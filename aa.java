/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class aa
extends ex {
    private int a;
    private int b;
    private final int[] a;
    private byte[][] a = new byte[][]{"[A]".getBytes(), "[a]".getBytes(), "[1]".getBytes()};

    public aa(int n2) {
        super("");
        this.a = n2;
        this.b = 0;
    }

    public final String a() {
        return super.a();
    }

    public final boolean a(int n2, int n3) {
        if (n2 == -6) {
            aa aa2 = this;
            this.b = (aa2.b + 1) % aa2.a.length;
        }
        return true;
    }

    public final byte[] a() {
        return this.a[this.b];
    }
}

