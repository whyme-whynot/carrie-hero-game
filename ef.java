/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import rpg.a;
import rpg.e;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class ef
extends dz {
    private Vector a;
    private cj a = null;

    public ef(o o2) {
        super(o2, (byte)6);
        boolean bl2 = true;
        ef ef2 = this;
        byte[] byArray = c.a((byte)20, null);
        ef2.a(byArray, true, false);
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            if (((o)this).a < this.a.size()) {
                cj cj2 = this.a = (cj)this.a.elementAt(((o)this).a);
                ((o)this).b = new ee((o)this, rpg.e.h.a(33, 35));
            }
            return true;
        }
        return this.c(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(byte by2, byte by3) {
        this.c();
        if (by2 != 6) {
            if (by2 != 3) return;
            if (by3 != 0) return;
            ef ef2 = this;
            byte[] byArray = new byte[8];
            g.a(0L, byArray, 0);
            byArray = c.a((byte)22, byArray);
            ef2.a(byArray, true, false);
            return;
        }
        ef ef3 = this;
        cj cj2 = ef3.a;
        if (by3 == 0) {
            ef3.k();
            return;
        }
        if (by3 != 1) return;
        ((o)ef3).b = new cf((o)ef3, rpg.e.h.a(45), 3, true, true);
    }

    private final void k() {
        byte[] byArray = new byte[8];
        g.a(0L, byArray, 0);
        byArray = c.a((byte)21, byArray);
        this.a(byArray, true, false);
    }

    protected final void a(dd dd2) {
        rpg.a.a(dd2, true);
        dd2.a(14597755);
        ah.a(dd2, rpg.a.c, rpg.a.d - 58, rpg.e.h.a(31), 0, 1);
        int n2 = this.a.size();
        int n3 = ((o)this).a / 6 * 6;
        int n4 = ((o)this).a % 6;
        for (int n5 = 0; n5 < 6; n5 = (int)((byte)(n5 + 1))) {
            int n6 = ((o)this).b + 16 + n5 * 13;
            o.a(dd2, ((o)this).a + 3, n6, 108, 12, n4 == n5 ? 0x660000 : 3550755, ((o)this).a == n5 ? 0xBD0000 : 7027456);
            if (n3 < n2) {
                boolean bl2 = n4 == n5;
                int n7 = n6;
                int n8 = ((o)this).a;
                dd dd3 = dd2;
                cj cj2 = (cj)this.a.elementAt(n3);
                cj2 = cj2;
                dd3.a(bl2 ? 0xFFFFFF : 12630160);
                ah.a(dd3, n8 + 24, n7, null, 0);
                ah.a(dd3, n8 + 109, n7, null, 0, 8);
            }
            ++n3;
        }
        this.a(dd2, rpg.a.c + 52, rpg.a.d - 55, ((o)this).a / 6 + 1, ((o)this).b / 6, 8);
        this.e(dd2, rpg.a.c + 54, rpg.a.d - 37, ((o)this).a / 6, ((o)this).b / 6);
    }
}

