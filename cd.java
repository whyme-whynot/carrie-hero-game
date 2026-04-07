/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;

class cd
extends ey {
    private boolean g;
    private int j;
    private byte[] a;
    public boolean e = false;

    public cd(o o2, byte[] byArray, char c2) {
        super(o2, 0, 0, 0, (byte)1);
        this.a = byArray;
        this.a(ah.a(this.a, 144));
        this.g = false;
    }

    public cd(o o2, byte[] byArray, byte by2) {
        this(o2, byArray, '\u0000');
        this.f = by2;
    }

    protected final void a(int n2) {
        this.i = n2;
        ((ey)this).g = 160;
        this.h = 18 + this.i * 12 + (this.i - 1 << 1);
        ((ey)this).e = rpg.a.c - (((ey)this).g >> 1);
        this.f = rpg.a.d - (this.h >> 1);
    }

    public cd(o o2, byte[] byArray) {
        this(o2, byArray, '\u0000');
        ((ey)this).g = ah.a(byArray) + 16;
        ((ey)this).e = rpg.a.c - (((ey)this).g >> 1);
        this.g = true;
    }

    boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (this.e) {
            if (n2 == -6) {
                ((o)this).a.a((byte)3, (byte)0);
            } else if (n2 == -7) {
                ((o)this).a.a((byte)3, (byte)1);
            }
            return true;
        }
        if (this.g) {
            return true;
        }
        if (((o)this).a != null && (o.f(n2, n3) || o.g(n2, n3))) {
            ((o)this).a.a(this.f, (byte)-1);
        }
        return true;
    }

    protected void a(dd dd2) {
        dd2.a(7228201);
        dd2.d(((ey)this).e - 3, this.f - 3, ((ey)this).g + 5, this.h + 5);
        dd2.a(10646341);
        dd2.d(((ey)this).e - 2, this.f - 2, ((ey)this).g + 3, this.h + 3);
        ey.f(dd2, ((ey)this).e, this.f, ((ey)this).g, this.h);
        dd2.a(7228201);
        dd2.d(((ey)this).e - 1, this.f - 1, ((ey)this).g + 1, this.h + 1);
        int n2 = this.f + 9;
        dd2.a(3550755);
        if (this.g) {
            this.j = this.j > 100 ? 0 : ++this.j;
            int n3 = this.a.length - this.j % 4;
            byte[] byArray = new byte[n3];
            System.arraycopy(this.a, 0, byArray, 0, n3);
            ah.a(dd2, ((ey)this).e + 8, n2, byArray, 0);
            ((o)this).a = true;
            return;
        }
        if (this.i == 1) {
            ah.a(dd2, rpg.a.c, n2, this.a, 1, 1);
            return;
        }
        ah.a(dd2, ((ey)this).e + 8, n2, 144, 1, this.a);
    }
}

