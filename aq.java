/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class aq
extends bc {
    private static final byte[] a = new byte[]{17, 19, 8, 18, 17, 9, 16, 16, 17, 18, 19, 13};
    private byte c = 0;
    private byte d = 1;

    aq(byte by2) {
        super(by2);
        this.c = (byte)(((bc)this).a - 11);
        ((bc)this).c = ((bc)this).a = (int)e.a.a(a[this.c]);
    }

    aq(byte by2, int n2) {
        this(by2);
        ((bc)this).c = n2;
    }

    aq(byte by2, byte by3) {
        this(by2);
        if (((bc)this).a == 15) {
            this.d = by3;
        }
    }

    final void a(int n2, int n3) {
        e.a.a(a[this.c], this.d, this.b % ((bc)this).a, n2, n3);
    }

    final void a() {
        ++this.b;
        if (this.b >= ((bc)this).c) {
            ((bc)this).a = true;
        }
    }
}

