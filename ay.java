/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.g;

final class ay
extends dz {
    private boolean g = false;
    private static byte f = (byte)5;
    private byte[] c = new byte[]{0, 2, 31, 29, 1, 30};

    public ay(o o2) {
        super(o2, f);
        ((o)this).a = 0;
        this.f();
        boolean bl2 = false;
        ay ay2 = this;
        if (ay2.g) {
            ((o)ay2).a = 0;
            ay2.g = false;
            f = (byte)5;
            if (ay2.g) {
                f = (byte)(f + 1);
            }
            ((o)ay2).b = f;
        }
        new Thread(this).start();
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            dz.j();
            i.a().c();
            cc.e();
            return true;
        }
        if (o.f(n2, n3)) {
            switch (((o)this).a) {
                case 3: {
                    ((o)this).b = new cf((o)this, rpg.e.h.a(70), 11, false, true);
                    break;
                }
                case 4: {
                    byte[] byArray = c.a((byte)50, null);
                    this.a(byArray, true, false);
                    break;
                }
                case 0: {
                    ((o)this).b = new bg(this);
                    break;
                }
                case 1: {
                    ((o)this).b = new dx((o)this, null);
                    break;
                }
                case 2: {
                    ((o)this).b = new ef(this);
                    break;
                }
                case 5: {
                    ((o)this).b = new cf((o)this, rpg.e.h.a(86), 13, false, true);
                }
            }
            return true;
        }
        return this.c(n2, n3);
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (dz.e && by2 == 3) {
            if (by3 == 0) {
                i i2 = i.a();
                i2.c();
                i2.b = new ay(i2);
                return;
            }
            dz.j();
            i.a().c();
            return;
        }
        if (by2 == 13) {
            if (by3 == 0) {
                byte[] byArray = c.a((byte)61, null);
                this.a(byArray, true, false);
                return;
            }
        } else if (by2 == 11) {
            if (((o)this).a == 3 && by3 == 0) {
                byte[] byArray = new byte[2 + (null).length + 2 + (null).length];
                short s2 = (short)(null).length;
                rpg.g.a(s2, byArray, 0);
                System.arraycopy(null, 0, byArray, 2, s2);
                by3 = (byte)(s2 + 2);
                s2 = (short)(null).length;
                rpg.g.a(s2, byArray, (int)by3);
                by3 = (byte)(by3 + 2);
                System.arraycopy(null, 0, byArray, by3, s2);
                byArray = c.a((byte)60, byArray);
                this.a(byArray, true, false);
                return;
            }
            if (((o)this).a == 5 && by3 == 0) {
                byte[] byArray = c.a((byte)62, null);
                this.a(byArray, true, false);
                return;
            }
        } else if (by2 == 10) {
            byte[] byArray = dz.a.getBytes();
            byte[] byArray2 = new byte[1 + byArray.length];
            byte[] byArray3 = byArray2;
            byArray2[0] = (byte)byArray.length;
            System.arraycopy(byArray, 0, byArray3, 1, byArray3[0]);
            byArray3 = c.a((byte)3, byArray3);
            this.a(byArray3, true, false);
        }
    }

    protected final void a(dd dd2) {
        rpg.a.a(dd2, true);
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.a.d - 58, rpg.e.b.a(9), 0, 1);
        for (byte by2 = 0; by2 < f; by2 = (byte)(by2 + 1)) {
            int n2 = ((o)this).b + 16 + by2 * 13;
            o.a(dd2, ((o)this).a + 3, n2, 113, 12, ((o)this).a == by2 ? 0x660000 : 3550755, ((o)this).a == by2 ? 0xBD0000 : 7027456);
            dd2.a(((o)this).a == by2 ? 0xFFFFFF : 12630160);
            ah.a(dd2, rpg.a.c, n2, rpg.e.h.a(this.c[by2]), 0, 1);
        }
    }
}

