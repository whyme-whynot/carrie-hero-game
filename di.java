/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
class di
extends ak {
    protected byte[] ab = null;
    private byte[] ac = null;
    private byte o;
    private byte p;
    protected byte g;
    protected boolean j = false;
    private static byte v = (byte)8;
    private static byte w = (byte)13;

    public di(short s2, short s3, short s4, byte by2) {
        super(s2, s3, s4, by2, eq.a[dk.g].a);
        s2 = 1;
        switch (s4) {
            case 102: 
            case 125: {
                this.c = true;
                this.g = 0;
                this.o = (byte)19;
                this.p = (byte)41;
                break;
            }
            case 103: 
            case 126: {
                this.t = (byte)5;
                this.d = true;
                this.g = 1;
                this.o = (byte)7;
                this.p = (byte)26;
                break;
            }
            case 104: 
            case 127: {
                this.e = true;
                this.g = (byte)2;
                this.o = (byte)5;
                this.p = (byte)38;
                break;
            }
            default: {
                s2 = 0;
            }
        }
        if (s2 != 0) {
            this.ac = rpg.e.a(ak.a, 10);
            this.ab = rpg.e.a(ak.a, 5 + this.g);
            this.a(this.ab);
            dk.a(this, this.g);
        }
        this.c((byte)1);
        this.a((byte)1);
    }

    protected void a() {
        switch (((ar)this).b) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 5: {
                this.h = (byte)(this.g + (this.b() ? 4 : 1));
                break;
            }
            case 6: {
                this.h = (byte)(8 + this.g);
                break;
            }
            case 7: {
                this.h = (byte)(4 + this.g);
            }
        }
        ((cq)this).g = ((cq)this).a.a(this.h);
    }

    public void z() {
        this.h = (byte)(11 + this.g);
        this.a((byte)3);
    }

    public void A() {
        this.h = (byte)(this.g + (this.b() ? 18 : 15));
        this.a((byte)3);
    }

    public final void g() {
        this.j = true;
        this.a((byte)1);
    }

    protected final void k() {
    }

    protected final boolean b() {
        return this.j || this.c() <= 0;
    }

    protected boolean a(int n2) {
        if (this.h == (byte)(11 + this.g)) {
            if (n2 == 6) {
                g.a(1);
            } else if (n2 == 7) {
                new v(2, (short)(((er)this).h + this.o), (short)(((er)this).i + this.p), ((cq)this).a, 21, true, null, 0, 0, 0);
            }
            return n2 >= v && n2 <= w && n2 % 2 == 0;
        }
        return false;
    }

    protected void b() {
        int n2 = this.s + this.ac[this.g << 1];
        int n3 = this.s + this.ac[(this.g << 1) + 1];
        ar[] arArray = cq.a();
        for (int i2 = 0; i2 < 2; ++i2) {
            if (arArray[i2] == null || arArray[i2].s < n2 || arArray[i2].s > n3) continue;
            this.b(arArray[i2], (int)this.a(), (byte)2);
            if (!arArray[i2].g()) continue;
            arArray[i2].b((byte)2);
        }
    }

    protected final void m() {
        this.b(this.ab);
    }
}

