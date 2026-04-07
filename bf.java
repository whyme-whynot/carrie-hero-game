/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;
import rpg.f;

public final class bf
extends al {
    public final void a() {
        super.a();
        byte[] byArray = e.a.a(1);
        byte[] byArray2 = e.a.a(0);
        bf bf2 = this;
        super.a(byArray2, byArray);
    }

    public final void b() {
        super.b();
    }

    public final void a(byte[] byArray, byte[] byArray2) {
        super.a(byArray, byArray2);
    }

    public final void a(dd dd2) {
        super.a(dd2);
        dd2.a(3550755);
        if (this.a() == 1) {
            ah.a(dd2, f.a + 10, (a.b - ab.a >> 1) + 10, 150, 1, e.a.a(7));
            ab.a(dd2, ab.a);
            return;
        }
        if (this.a() == 0) {
            ah.a(dd2, f.a + 10, (a.b - ab.a >> 1) + 10, 150, 1, e.a.a(6));
        }
    }

    public final int a(long l2) {
        if (this.a() == 1) {
            byte[] byArray = e.a.a(1);
            byte[] byArray2 = e.a.a(0);
            bf bf2 = this;
            super.a(byArray2, byArray);
        }
        return super.a(l2);
    }

    /*
     * Unable to fully structure code
     */
    public final void b(int var1_1, int var2_2) {
        super.b(var1_1, var2_2);
        switch (var1_1) {
            case 2: {
                var2_2 = 52;
                break;
            }
            case 5: {
                var2_2 = 54;
                break;
            }
            case 8: {
                var2_2 = 53;
            }
        }
        block5 : switch (var2_2) {
            case -6: 
            case 53: {
                if (ab.a) {
                    switch (this.a()) {
                        case 1: {
                            this.a(2);
                            au.a().a();
                            break block5;
                        }
                        case 2: {
                            break block5;
                        }
                        case -1: 
                        case 0: {
                            ax.a();
                            ed.d = (byte)2;
                        }
                    }
                    return;
                }
                this.a(2);
                ** GOTO lbl33
            }
            case -7: {
                if (this.a() == 0) {
                    bd.a();
                } else if (this.a() == 1) {
                    this.a(2);
                }
lbl33:
                // 5 sources

                ax.a();
                ed.d = (byte)2;
            }
        }
    }
}

