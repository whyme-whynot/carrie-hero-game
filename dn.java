/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class dn
extends db {
    private final byte[] a;
    private final byte[] b;
    private final byte[] c;
    private final byte[] d;
    private boolean a;
    private cq a = null;

    dn(ek ek2) {
        super(ek2);
        this.b = new byte[]{3, 0, 6};
        this.c = new byte[]{0, 0, 0, 0, 0, 0, 2};
        this.d = new byte[]{40, 45, 45, 40, 27, 27, 27, 27, 27, 27, 27, 27, 10, -2, 4};
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean a(byte by2, int n2) {
        int n3 = 0;
        int n4 = n2 == this.a[by2] ? 1 : 0;
        switch (by2) {
            case 0: 
            case 1: 
            case 2: {
                if (n2 == this.b[by2]) {
                    n3 = 1;
                    n4 = 1;
                }
            }
            case 3: {
                if (n4 == 0) return true;
                if (!this.a(this.c[(by2 << 1) + (n3 != 0 ? 1 : 0)], by2, -1, false, n3 != 0, false)) return false;
                dn dn2 = this;
                ek.h = (byte)-1;
                return true;
            }
            case 4: {
                dn dn3 = this;
                n3 = 1;
                switch (n2) {
                    case 0: {
                        dn3.a = false;
                        return n3 != 0;
                    }
                    case 2: 
                    case 5: {
                        n2 = dn3.a((byte)4, ((db)dn3).a.b((byte)1), true);
                        int n5 = n2 = rpg.g.a(0, 99) < n2 ? -100 : -2;
                        if (!((db)dn3).a.a((byte)4, (byte)2, (byte)11, n2)) {
                            n3 = 0;
                        }
                        dn3.a = ((db)dn3).a.g > 0;
                        return n3 != 0;
                    }
                    case 4: 
                    case 6: {
                        if (!dn3.a) return n3 != 0;
                        ((db)dn3).a.c(rpg.d.aa[((ar)((db)dn3).a).c]);
                        dn3.a = false;
                        return n3 != 0;
                    }
                }
                return n3 != 0;
            }
            case 5: {
                dn dn4 = this;
                switch (n2) {
                    case 4: {
                        cq cq2 = ((db)dn4).a.a();
                        if (cq2 != null && !cq2.b()) {
                            if (rpg.g.a(0, 99) < dn4.c((byte)5)) {
                                n4 = ((db)dn4).a.c(false);
                                cq2.c(75, n4);
                            } else {
                                cq2.D();
                            }
                        }
                    }
                    case 6: {
                        ed.a.c(2, n2);
                        return true;
                    }
                }
                return true;
            }
            case 6: {
                dn dn5 = this;
                n3 = 0;
                n4 = 0;
                if (n2 > 0 && n2 < 13) {
                    ed.a.c(dn5.d[n2 - 1] >> 1, 2);
                }
                switch (n2) {
                    case 1: {
                        dn5.a = ((db)dn5).a.a();
                        if (dn5.a == null) {
                            dn5.a = false;
                            return true;
                        }
                        n2 = dn5.a((byte)6, false);
                        dn dn6 = dn5;
                        dn5.a = dn5.a.a(((db)dn5).a, (byte)6, n2, false, ((ar)((db)dn5).a).c, (byte)2, false, true, true);
                        if (dn5.a) {
                            dn5.a.c(dn5.d);
                            return true;
                        }
                    }
                    case 2: {
                        if (dn5.a) return true;
                        ((ar)((db)dn5).a).d = 15;
                        return true;
                    }
                    case 3: {
                        ((db)dn5).a.c(true);
                        break;
                    }
                    case 8: 
                    case 12: {
                        n4 = 1;
                    }
                    case 5: {
                        n3 = 1;
                        break;
                    }
                    case 13: {
                        ((db)dn5).a.c(false);
                        if (dn5.a == null) break;
                        dn5.a = null;
                        break;
                    }
                    case 14: {
                        ed.a.c(2, 2);
                    }
                }
                if (n3 == 0) return true;
                if (dn5.a == null) return true;
                n2 = dn5.a((byte)6, n4 != 0);
                dn dn7 = dn5;
                dn5.a.a(((db)dn5).a, (byte)6, n2, false, ((ar)((db)dn5).a).c, (byte)2, false, true, true);
                return true;
            }
            case 7: {
                if (n4 == 0) return true;
                by2 = (byte)this.c((byte)7);
                dn dn8 = this;
                ((db)this).a.a((byte)7, by2, (byte)2, -2);
                return true;
            }
            case 8: {
                dn dn9 = this;
                n3 = n2 == 4 ? 1 : 0;
                switch (n2) {
                    case 1: 
                    case 4: {
                        n4 = dn9.a((byte)8, n3 != 0);
                        ed.a.a(new cl(((db)dn9).a, n2 == 4 ? (byte)1 : 0, 8, n4));
                        return true;
                    }
                }
                return true;
            }
            case 9: {
                dn dn10 = this;
                if (n2 != 5) return true;
                ((db)dn10).a.f((byte)10);
                g.a(1);
                for (n3 = 1; n3 <= 4; n3 = (int)((byte)(n3 + 1))) {
                    ((db)dn10).a.i((byte)n3);
                }
                n3 = dn10.c((byte)9);
                h.a(ed.a, (short)n3);
                return true;
            }
        }
        return true;
    }

    protected final byte a() {
        return 2;
    }

    public final boolean a(byte by2) {
        if (by2 == 7) {
            return true;
        }
        return this.a();
    }

    public final boolean b(byte by2) {
        switch (by2) {
            case 7: 
            case 9: 
            case 10: {
                return false;
            }
        }
        return true;
    }
}

