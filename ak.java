/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ak
extends cq {
    protected static byte[] a = null;
    protected ek a;
    protected boolean b;
    protected boolean c;
    protected boolean d;
    protected boolean e = false;
    protected byte a = null;
    protected byte[] b;
    protected int b = -1;
    protected byte[] c = null;
    protected byte[] d = null;
    public static int c = 0;
    public static boolean f = false;

    protected ak(short s2, short s3, short s4, byte by2, t t2) {
        super(s2, s3, s4, by2, t2, true);
        this.h = 0;
        this.a = ed.a;
        this.a((short)-1);
        if (a == null) {
            a = rpg.e.a("/t/bd");
        }
        g.f = true;
        c = s4;
        f = true;
        cs.a(57, ed.a(c));
    }

    public static final void a_() {
        a = null;
    }

    public final void c(int n2) {
    }

    protected final void a(byte[] byArray) {
        g g2 = ed.a;
        for (int i2 = 0; i2 < byArray.length; i2 += 2) {
            try {
                g2.a[this.t + byArray[i2 + 1]][this.s + byArray[i2]] = this;
                continue;
            }
            catch (Exception exception) {}
        }
    }

    protected final void o() {
    }

    protected final void p() {
        this.n = ((cq)this).a.d;
        short s2 = ((cq)this).a.d;
        this.h = s2;
        this.i = s2;
        ((cq)this).d = ((cq)this).a.b;
        ((cq)this).e = ((cq)this).a.c;
        ((cq)this).f = ((cq)this).a.e;
        this.g = ((cq)this).a.f;
    }

    protected final void q() {
    }

    protected final void b(byte[] byArray) {
        g g2 = ed.a;
        for (int i2 = 0; i2 < byArray.length; i2 += 2) {
            try {
                g2.a[this.t + byArray[i2 + 1]][this.s + byArray[i2]] = null;
                continue;
            }
            catch (Exception exception) {}
        }
    }

    protected final void a(int n2, int n3, boolean bl2) {
        if (!this.b) {
            super.a(n2, n3, bl2);
        }
    }

    protected final void b(byte by2) {
        if (this.b) {
            return;
        }
        super.b(by2);
    }

    protected final boolean c() {
        return true;
    }

    public final void c(int n2, int n3) {
    }

    protected final boolean a(byte by2, byte by3) {
        switch (((cq)this).c) {
            case 101: 
            case 102: 
            case 103: 
            case 104: 
            case 105: 
            case 106: 
            case 107: 
            case 108: 
            case 124: 
            case 125: 
            case 126: 
            case 127: 
            case 128: 
            case 129: 
            case 130: 
            case 131: {
                ed.a.b(this);
                break;
            }
            default: {
                ed.a.a(this);
            }
        }
        return true;
    }

    protected void a(ar ar2, int n2) {
        super.a(ar2, n2);
        if (this.d) {
            ar2.a(this, n2 / 5, (byte)0, (byte)2);
        }
    }

    protected final int a(int n2) {
        super.a(n2);
        return n2;
    }

    protected final void a(ak ak2) {
        this.c = this.c || ak2.c;
        this.d = this.d || ak2.d;
        this.e = this.e || ak2.e;
        ak2.e = false;
        ak2.d = false;
        ak2.c = false;
    }

    public boolean a(ek ek2, byte by2, int n2, boolean bl2, byte by3, byte by4, boolean bl3, boolean bl4, boolean bl5) {
        if (this.b) {
            return super.a(ek2, by2, n2, bl2, by3, by4, bl3, bl4, bl5);
        }
        return super.a(ek2, by2, bl5 ? -90 : n2, bl2, by3, by4, bl3, bl4, bl5);
    }

    protected void a(int n2, int n3) {
        if (((cq)this).a != null) {
            ((cq)this).a.a(this.h, ((ar)this).c, ((ar)this).d, n2, n3);
        }
    }

    protected void e() {
        this.a(this.c == null ? 0 : this.c[this.a]);
    }
}

