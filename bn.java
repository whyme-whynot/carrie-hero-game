/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.c;
import rpg.e;
import rpg.f;

final class bn
extends m {
    private boolean e;

    bn(o o2, boolean bl2) {
        super(o2, (byte)7);
        this.e = bl2;
        this.b = true;
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.f(n2, n3) || o.g(n2, n3)) {
            if (n2 == -7) {
                try {
                    rpg.c.a().j();
                }
                catch (Exception exception) {}
                o.c = false;
                this.a.a = (byte)(this.e ? 1 : 4);
                this.a.c();
            }
            return true;
        }
        if (o.h(n2, n3)) {
            switch (this.a) {
                case -100: {
                    rpg.c.a = bn.a(rpg.c.a, (byte)10);
                    break;
                }
                case 2: {
                    rpg.c.b = bn.a(rpg.c.b, (byte)4);
                    break;
                }
                case 3: {
                    rpg.c.c = bn.a(rpg.c.c, (byte)4);
                    break;
                }
                case 5: {
                    rpg.c.d = bn.a(rpg.c.d, (byte)2);
                }
            }
            this.c(this.a);
            return true;
        }
        if (o.i(n2, n3)) {
            switch (this.a) {
                case -100: {
                    byte by2 = rpg.c.a;
                    n3 = 10;
                    n2 = by2;
                    rpg.c.a = (byte)((by2 + 1) % n3);
                    cc.a((int)rpg.c.a);
                    break;
                }
                case 2: {
                    byte by3 = rpg.c.b;
                    n3 = 4;
                    n2 = by3;
                    rpg.c.b = (byte)((by3 + 1) % n3);
                    break;
                }
                case 3: {
                    byte by4 = rpg.c.c;
                    n3 = 4;
                    n2 = by4;
                    rpg.c.c = (byte)((by4 + 1) % n3);
                    break;
                }
                case 5: {
                    byte by5 = rpg.c.d;
                    n3 = 2;
                    n2 = by5;
                    rpg.c.d = (byte)((by5 + 1) % n3);
                }
            }
            this.c(this.a);
            return true;
        }
        if (this.c(n2, n3)) {
            if (this.a == 1) {
                return this.c(n2, n3);
            }
            return true;
        }
        return false;
    }

    private static byte a(byte by2, byte by3) {
        return (byte)((by2 + by3 - 1) % by3);
    }

    private void c(byte by2) {
        switch (by2) {
            case 0: {
                if (rpg.c.b = !rpg.c.b) break;
                cc.b();
                return;
            }
            case 1: {
                return;
            }
            case 4: {
                rpg.c.a = !rpg.c.a;
                rpg.c.k();
                return;
            }
            case -100: {
                cc.a((int)rpg.c.a);
                if (rpg.c.a == 0) {
                    cc.b();
                    return;
                }
                if (rpg.c.b) {
                    cc.a = 0L;
                    cc.a();
                    break;
                }
                cc.a((byte)0, false);
                cc.a = System.currentTimeMillis() + 3000L;
                return;
            }
            case 2: {
                rpg.c.a(rpg.c.b);
                return;
            }
            case 6: {
                rpg.c.c = !rpg.c.c;
            }
        }
    }

    protected final void a(dd dd2) {
        int n2 = rpg.a.d;
        if (this.e) {
            this.a(dd2, false, false, true, false);
            n2 = this.a(dd2, -1, 158, false, 1);
        } else {
            rpg.a.a(dd2, true);
            n2 = rpg.a.b <= 208 ? (n2 -= 60) : (n2 -= 32);
        }
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, f.b, rpg.e.b.a(7), 0, 1);
        int n3 = rpg.a.c - 50;
        dd2.a(0xFFFFFF);
        int n4 = 0;
        int n5 = n2;
        while (n4 < 7) {
            if (n4 == 1) {
                n5 -= 15;
            } else {
                ah.a(dd2, n3, n5, rpg.e.b.a(n4 + 16), 0);
            }
            ++n4;
            n5 += 15;
        }
        n3 = rpg.a.c + 24 + 5 + 8;
        this.a(dd2, n3, n2, rpg.c.b, (byte)0);
        dd2.a(this.a == 2 ? 0xFFFFFF : 12630160);
        ah.a(dd2, n3, n2 + 1 + 28 + 2 - 15, rpg.e.b.a(23 + rpg.c.b), 0, 1);
        int n6 = n2 + 1 + 42 + 2 - 15;
        int n7 = n3;
        dd dd3 = dd2;
        bn bn2 = this;
        if (rpg.c.c == 0) {
            int n8 = 3;
            n7 = n6;
            bn bn3 = bn2;
            dd3.a(bn3.a == 3 ? 0xFFFFFF : 12630160);
            ah.a(dd3, rpg.a.c + 24 + 5, n7 + 1, rpg.e.b.a(38), 0);
        } else {
            dd3.a(bn2.a == 3 ? 0xFFFFFF : 12630160);
            ah.a(dd3, n7, n6, ("" + rpg.c.c).getBytes(), 0, 1);
        }
        this.a(dd2, n3, n2 + 56 + 4 - 15, rpg.c.a, (byte)4);
        dd2.a(this.a == 5 ? 0xFFFFFF : 12630160);
        ah.a(dd2, n3, n2 + 70 + 6 - 15, rpg.e.b.a(35 + rpg.c.d), 0, 1);
        dd2.a(this.a == 6 ? 0xFFFFFF : 12630160);
        ah.a(dd2, n3, n2 + 84 + 6 - 15, rpg.e.b.a(rpg.c.c ? 37 : 38), 0, 1);
        o.a(dd2, 2);
    }

    protected final void b(dd dd2) {
        int n2 = rpg.a.d + 4 + 15 * (this.a - 3) + (this.e ? -24 : 14);
        if (rpg.a.b <= 208 && !this.e) {
            n2 -= 28;
        }
        if (this.a > 1) {
            n2 -= 15;
        }
        o.a(dd2, rpg.a.c + 6, n2, 60, 0xFFFFFF, false);
    }

    private void a(dd dd2, int n2, int n3, boolean bl2, byte by2) {
        dd2.a(this.a == by2 ? 0xFFFFFF : 12630160);
        ah.a(dd2, n2, n3 + 1, rpg.e.b.a(bl2 ? 37 : 38), 0, 1);
    }
}

