/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.d;
import rpg.e;
import rpg.f;
import rpg.g;

final class bb
extends b {
    private byte f = 0;
    private byte[] a;

    public bb(o o2, byte by2) {
        super(o2, (byte)3);
        this.f = by2;
        block0 : switch (this.f) {
            case 0: {
                this.a = rpg.e.i.a(0);
                return;
            }
            case 1: {
                this.a = rpg.e.b.a(6);
                if (ed.j > 0) {
                    ((o)this).a = ed.j;
                }
                if (ed.a[((o)this).a] != null) break;
                ((o)this).a = 0;
                for (int n2 = 0; n2 < 3; n2 = (int)((byte)(n2 + 1))) {
                    if (ed.a[n2] == null) continue;
                    ((o)this).a = (byte)n2;
                    break block0;
                }
                return;
            }
            case 3: {
                if (ed.i) {
                    this.b = new cd((o)this, rpg.d.J, '\u0000');
                    ed.i = false;
                    rpg.b.a();
                }
                this.a = rpg.e.h.a(12);
            }
        }
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.a = this.f;
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            if (this.f == 1) {
                if (ed.a[((o)this).a] == null) {
                    this.b = new cd((o)this, rpg.e.i.a(5), '\u0000');
                } else {
                    ed.j = ((o)this).a;
                    byte[] byArray = ed.a[ed.j];
                    ed.b = byArray[13];
                    ed.h = byArray[16];
                    ed.k = byArray[17];
                    ed.a(1);
                }
            } else if (this.f == 0) {
                if (ed.a[((o)this).a] != null) {
                    this.b = new cf((o)this, rpg.e.i.a(8), 3, false, true);
                    this.b.a = 1;
                } else {
                    this.a();
                }
            } else if (this.f == 3 && ed.a[((o)this).a] != null) {
                ed.j = ((o)this).a;
                ed.f();
                ed.h();
                ed.a(false);
                this.b = new bg(this);
            }
            return true;
        }
        return this.c(n2, n3);
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 3 && by3 == 0) {
            if (this.f == 0) {
                ed.e = 0;
                this.a();
                return;
            }
            if (this.f == 3) {
                this.c();
                this.b = new cd((o)this, rpg.e.h.a(14));
                ed.f();
                ed.a(true);
                cc.d();
                ((o)this).a.c();
                ((o)this).a.b = new ay(((o)this).a);
            }
        }
    }

    private void a() {
        ed.j = ((o)this).a;
        this.b = new bo(this);
    }

    protected final void a(dd dd2) {
        int n2;
        byte by2;
        rpg.a.a(dd2, true);
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.f.b, this.a, 0, 1);
        for (by2 = 0; by2 < 3; by2 = (byte)(by2 + 1)) {
            int n3;
            dd dd3;
            n2 = this.b + 16 + by2 * 15;
            o.a(dd2, rpg.a.a - 160 >> 1, n2, 160, 14, ((o)this).a == by2 ? 0x660000 : 3550755, ((o)this).a == by2 ? 0xBD0000 : 7027456);
            if (by2 == ((o)this).a) {
                dd3 = dd2;
                n3 = 0xFFFFFF;
            } else {
                dd3 = dd2;
                n3 = ed.a[by2] == null ? 0x7F7F7F : 12630160;
            }
            dd3.a(n3);
            ah.a(dd2, rpg.a.c, n2 - 1, g.a(rpg.e.b.a(27), (" " + (by2 + 1)).getBytes()), 0, 1);
        }
        n2 = rpg.a.a - 160 >> 1;
        by2 = this.b + 68;
        o.a(dd2, n2, by2, 160, 70, 3550755, 7027456);
        this.b(dd2, n2, by2);
        if (this.b == null) {
            o.a(dd2, 3);
        }
    }

    private void b(dd dd2, int n2, int n3) {
        byte[] byArray = ed.a[((o)this).a];
        if (byArray == null) {
            dd2.a(12630160);
            ah.a(dd2, n2 + 4, n3 + 4, rpg.e.b.a(28), 0);
            return;
        }
        int n4 = ed.b = byArray[13];
        int n5 = n3 + 3;
        dd2.a(o.a[n4]);
        o.c(dd2, n2 += 3, n5, 22, 14);
        dd2.a(rpg.e.d[ed.b], n2 + 6, n5 + 1, 20);
        dd2.a(0xFFFFFF);
        ah.a(dd2, n2 + 26, n5 + 1, rpg.e.d.a(n4 + 1), 0);
        n4 = byArray[14];
        dd2.a(14597755);
        ah.a(dd2, n2 + 60 + 25, n5 + 1, rpg.e.d.a(10), 0);
        o.b(dd2, n4, n2 + 87 + 25, n5 + 5, 4, 0);
        n4 = byArray[15];
        o.d(dd2, n4, n2 + 100 + 25, n5 + 5);
        long l2 = ed.c = g.a(byArray, 18);
        n4 = (int)(ed.c % 60L);
        int n6 = (int)((l2 /= 60L) % 60L);
        int n7 = (int)(l2 / 60L);
        n5 = n3 + 30 + 5;
        dd2.a(0xFFFFFF);
        ah.a(dd2, n2 + 4, n5, rpg.e.i.a(6), 0);
        ah.a(dd2, n2 + 64 + 25, n5, ("" + n7 + ":" + n6 + ":" + n4).getBytes(), 0);
        n2 = byArray[26];
        byte[] byArray2 = new byte[n2];
        System.arraycopy(byArray, 27, byArray2, 0, byArray2.length);
        n5 = n3 + 15 + 5;
        ah.a(dd2, rpg.a.c, n5, byArray2, 0, 1);
        int n8 = ed.h = byArray[16];
        n4 = rpg.e.d.a();
        n6 = rpg.a.a - (n4 * ++n8 + (n8 - 1 << 1)) >> 1;
        n5 = n3 + 45 + 3;
        for (n3 = 0; n3 < n8; ++n3) {
            dd2.a(rpg.e.d, n6 + (n4 + 2) * n3, n5, 20);
        }
        ed.k = byArray[17];
    }
}

