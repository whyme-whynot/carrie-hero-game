/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

final class ck
extends di {
    public ck(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2);
        switch (s4) {
            case 106: 
            case 129: {
                this.c = true;
                this.g = 0;
                break;
            }
            case 107: 
            case 130: {
                this.d = true;
                this.g = 1;
                break;
            }
            case 108: 
            case 131: {
                this.e = true;
                this.g = (byte)2;
            }
        }
        this.ab = rpg.e.a(ak.a, 11);
        this.a(this.ab);
        dk.a(this, this.g);
    }

    protected final void a() {
        switch (((ar)this).b) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 5: {
                this.h = (byte)(this.b() ? 2 : 0);
                break;
            }
            case 6: {
                this.h = 1;
                break;
            }
            case 7: {
                this.h = (byte)2;
            }
        }
        ((cq)this).g = ((cq)this).a.a(this.h);
    }

    public final void z() {
        this.h = (byte)3;
        this.a((byte)3);
    }

    public final void A() {
        this.h = (byte)(this.g + (this.b() ? 13 : 4));
        this.a((byte)3);
    }

    protected final boolean a(int n2) {
        if (this.h == 3 && n2 == 8) {
            g.a(1);
            new v((byte)(4 + this.g), (short)(((er)this).h + 5), (short)(((er)this).i + 5), ((cq)this).a, 12, true, this, this.a(), 0, 0);
        }
        return false;
    }

    protected final void b() {
    }

    protected final void a(byte by2) {
        super.a(by2);
        if (((ar)this).b == 6) {
            this.j = true;
            for (by2 = 1; by2 < 3; by2 = (byte)(by2 + 1)) {
                dk.a[(this.g + by2) % 3].a(this);
            }
        }
    }
}

