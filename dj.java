/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
class dj
extends bc {
    protected byte c;
    protected t a;
    private byte d;
    private static final byte[] a = new byte[]{0, 0, 1, 0, 1, 0, 0, 0, 1, 2, 0, 0, 1, 0, 0, 0, 1};

    dj(byte by2, byte by3, int n2) {
        super(by2);
        ((bc)this).c = (byte)n2;
        this.c = a[by2 - 30];
        this.d = by3;
        this.a = e.a[this.d];
        ((bc)this).a = this.a.a(this.c);
        if (by2 == 41 || by2 == 37) {
            this.b = false;
        }
    }

    void a(int n2, int n3) {
        if (this.a == null) {
            ((bc)this).a = true;
            return;
        }
        this.a.a(this.c, (byte)1, this.b % ((bc)this).a, n2, n3);
    }
}

