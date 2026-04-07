/*
 * Decompiled with CFR 0.152.
 */
import rpg.b;
import rpg.d;
import rpg.e;
import rpg.g;

final class de
extends m {
    public de(o o2) {
        super(o2, (byte)2);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            if (this.b != null) {
                this.c();
            } else {
                this.a.a = (byte)3;
                this.a.c();
            }
            return true;
        }
        if (n2 == 8 || n3 == 53 || n3 == -6) {
            de de2 = this;
            switch (de2.a) {
                case 0: {
                    de2.b = new co(de2);
                    break;
                }
                case 1: {
                    if (!ed.e) {
                        byte[] byArray = rpg.e.a.a(28);
                        if (ed.i) {
                            byArray = g.a(rpg.d.J, byArray);
                            ed.i = false;
                            rpg.b.a();
                        }
                        de2.b = new cd((o)de2, byArray, '\u0000');
                        ((cd)de2.b).e = true;
                        break;
                    }
                    ed.k();
                    de2.b = new bg(de2);
                    break;
                }
                default: {
                    return false;
                }
            }
            de2.a = true;
            return true;
        }
        this.c(n2, n3);
        return true;
    }

    final void a(byte by2, byte by3) {
        if (by2 == 3 && by3 == 0) {
            ed.e = true;
            rpg.b.a();
            ed.k();
            this.c();
            this.b = new bg(this);
            return;
        }
        this.c();
    }

    protected final void a(dd dd2) {
        this.a(dd2, false, true, true, false);
        this.a(dd2, 71, 150, false);
    }
}

