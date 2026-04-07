/*
 * Decompiled with CFR 0.152.
 */
import rpg.g;

final class d
extends db {
    private final byte[] a = new byte[]{1, 2, 2, 1, 0, 0, 0, 2, 0, 6};
    private final byte[] b = new byte[]{0, 0, 1, 0};

    d(ek ek2) {
        super(ek2);
    }

    public final boolean a(byte by2, int n2) {
        byte by3 = n2 == this.a[by2] ? (byte)1 : 0;
        switch (by2) {
            case 3: {
                if (n2 == 3) {
                    by3 = 1;
                }
            }
            case 0: 
            case 1: 
            case 2: {
                if (by3 == 0) break;
                if (this.a(this.b[by2], by2, -1, false, false, false)) {
                    d d2 = this;
                    ek.h = (byte)-1;
                    break;
                }
                return false;
            }
            case 4: {
                this.a(n2);
                n2 = by3;
                d d3 = this;
                if (n2 != 0) {
                    cq cq2 = ((db)d3).a.a();
                    return d3.a(cq2, (byte)4, d3.a());
                }
                return true;
            }
            case 5: {
                if (by3 == 0) break;
                by2 = (byte)this.a((byte)5, ((db)this).a.f((byte)0), false);
                ((db)this).a.c((int)by2);
                break;
            }
            case 6: {
                this.a(n2);
                n2 = by3;
                d d4 = this;
                if (n2 != 0) {
                    cq cq3 = ((db)d4).a.a();
                    if (d4.a(cq3, (byte)6, (byte)3)) {
                        cq3.c(30);
                    } else {
                        return false;
                    }
                }
                return true;
            }
            case 7: {
                if (by3 == 0) break;
                ((db)this).a.k();
                break;
            }
            case 8: {
                this.a(n2);
                n2 = by3;
                d d5 = this;
                if (n2 != 0) {
                    cq cq4 = ((db)d5).a.a();
                    if (d5.a(cq4, (byte)8, (byte)3)) {
                        by3 = ((ar)((db)d5).a).c;
                        cq4.b(by3);
                        ((db)d5).a.b(by3);
                    } else {
                        return false;
                    }
                }
                return true;
            }
            case 9: {
                if (by3 == 0) break;
                by2 = (byte)this.c(by2);
                ((db)this).a.b((byte)80, by2);
            }
        }
        return true;
    }

    private boolean a(cq cq2, byte by2, byte by3) {
        if (cq2 != null) {
            int n2;
            byte by4 = by2;
            d d2 = this;
            bx bx2 = ((db)d2).a.a((byte)5);
            int n3 = -2;
            if (bx2 != null) {
                int n4 = ((db)d2).a.a(true);
                n3 = n4 + bx2.b + (bx2.c - bx2.b) * g.a(1, 100) / 100;
                int n5 = d2.a(by4, n4, false);
                n3 += n5;
            }
            if (cq2.a(((db)this).a, by2, n2 = n3, true, ((ar)((db)this).a).c, by3, true, true, false)) {
                return true;
            }
        }
        return false;
    }

    private void a(int n2) {
        if (n2 == 0) {
            this.a(3, true);
            return;
        }
        if (n2 == 2) {
            this.a(1, false);
        }
    }

    private void a(int n2, boolean bl2) {
        if (((ar)((db)this).a).c <= 2) {
            ed.a.c(n2, bl2 ? 0 : 1);
            return;
        }
        ed.a.b(n2, bl2 ? 0 : 1);
    }

    protected final byte a() {
        int n2 = 2;
        bx bx2 = ((db)this).a.a((byte)3);
        if (bx2 != null && ((ba)bx2).a == 3) {
            n2 = 4;
        }
        return (byte)n2;
    }

    public final boolean a(byte by2) {
        switch (by2) {
            case 4: 
            case 6: 
            case 8: {
                return this.b();
            }
            case 5: 
            case 9: {
                return true;
            }
        }
        return this.a();
    }

    public final boolean b(byte by2) {
        switch (by2) {
            case 5: 
            case 7: 
            case 9: {
                return false;
            }
        }
        return true;
    }
}

