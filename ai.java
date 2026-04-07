/*
 * Decompiled with CFR 0.152.
 */
import rpg.d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class ai
extends db {
    private cq a;
    private cq b;

    ai(ek ek2) {
        super(ek2);
    }

    public final boolean a(byte by2, int n2) {
        block53: {
            block0 : switch (by2) {
                case 0: {
                    ai ai2;
                    ai ai3 = this;
                    boolean bl2 = false;
                    boolean bl3 = false;
                    if (n2 == 0) {
                        bl2 = true;
                        n2 = 0;
                        ai2 = ai3;
                        ek.h = (byte)-1;
                    } else if (n2 == 2) {
                        bl3 = true;
                        bl2 = true;
                    }
                    if (!bl2) break;
                    ai2 = ai3;
                    ai3.a((byte)0, -1, (byte)4, bl3);
                    break;
                }
                case 4: {
                    ai ai4 = this;
                    boolean bl4 = false;
                    boolean bl5 = false;
                    ai ai5 = ai4;
                    byte by3 = 4;
                    switch (n2) {
                        case 2: {
                            if (((db)ai4).a.a((byte)3) != null) {
                                by3 = 12;
                            }
                        }
                        case 0: {
                            bl4 = true;
                            break;
                        }
                        case 6: {
                            if (((db)ai4).a.a((byte)5) != null) {
                                by3 = 13;
                            }
                        }
                        case 4: {
                            bl5 = true;
                            bl4 = true;
                        }
                    }
                    if (!bl4) break;
                    n2 = ai4.a((byte)4, ((db)ai4).a.a((byte)1), false);
                    ai4.a((byte)4, n2 += ((db)ai4).a.c(bl5), by3, bl5);
                    break;
                }
                case 5: {
                    ai ai6 = this;
                    switch (n2) {
                        case 0: {
                            ai6.b = ai6.a();
                            if (ai6.b != null) {
                                ai6.b.b(14);
                                ai6.b.a(new aq(14, 14));
                                break;
                            }
                            break block53;
                        }
                        case 9: {
                            g.a(1);
                            break;
                        }
                        case 10: {
                            ((db)ai6).a.m(-3);
                            if (ai6.b == null) break block0;
                            int n3 = ai6.b((byte)5, ((db)ai6).a.a(false), false);
                            ai ai7 = ai6;
                            ai6.b.a(((db)ai6).a, (byte)5, n3, false, ((ar)((db)ai6).a).c, (byte)4, false, false, false);
                            break;
                        }
                        case 12: {
                            ((db)ai6).a.m(1);
                        }
                    }
                    break;
                }
                case 6: {
                    int n4;
                    ai ai8 = this;
                    boolean bl6 = false;
                    switch (n2) {
                        case 1: {
                            ai8.b = ai8.a();
                            ((db)ai8).a.b(d.aa[((ar)((db)ai8).a).c]);
                        }
                        case 3: {
                            bl6 = true;
                        }
                        case 5: {
                            n4 = ai8.b((byte)6, ((db)ai8).a.a(bl6), bl6);
                            break;
                        }
                        default: {
                            break block0;
                        }
                    }
                    if (ai8.b == null) {
                        ai8.b = ai8.a();
                    }
                    if (ai8.b == null) break;
                    ai ai9 = ai8;
                    ((db)ai8).a.a(ai8.b, (byte)6, n4, ((ar)((db)ai8).a).c, (byte)4, false, false, false);
                    break;
                }
                case 7: {
                    ai ai10 = this;
                    boolean bl7 = false;
                    switch (n2) {
                        case 0: {
                            ai10.a();
                        }
                        case 4: 
                        case 8: 
                        case 12: {
                            break;
                        }
                        case 2: 
                        case 6: 
                        case 10: {
                            bl7 = true;
                            break;
                        }
                        default: {
                            break block0;
                        }
                    }
                    int n5 = ai10.a((byte)7, ((db)ai10).a.a(bl7), false);
                    if (n5 <= 0) break;
                    ai ai11 = ai10;
                    ((db)ai10).a.a((byte)7, n5, (byte)4, bl7, false);
                    break;
                }
                case 8: {
                    ai ai12 = this;
                    switch (n2) {
                        case 0: {
                            break;
                        }
                        case 2: {
                            g.a(1);
                            break;
                        }
                        case 5: {
                            ai12.a = ai12.a();
                            if (ai12.a == null) break;
                            ai12.a.b((byte)16, 1);
                        }
                    }
                    break;
                }
                case 9: {
                    ai ai13 = this;
                    switch (n2) {
                        case 0: {
                            ai13.b = ai13.a();
                            if (ai13.b != null) {
                                ai13.b.b(14);
                                ai13.b.a(new aq(14, 14));
                                break block0;
                            }
                            break block53;
                        }
                        case 11: {
                            ((db)ai13).a.m(-3);
                            break block0;
                        }
                        case 12: {
                            if (ai13.b != null) {
                                int n6;
                                if (ai13.b instanceof ak) {
                                    n6 = -90;
                                } else {
                                    int n7 = ai13.c((byte)9);
                                    n6 = rpg.g.a(0, 99) < n7 ? ai13.b.i + ai13.b.b() : ((db)ai13).a.c(false) << 1;
                                }
                                ai13.b.a(((db)ai13).a, (byte)9, n6, false, ((ar)((db)ai13).a).c, (byte)15, false, false, false);
                                break block0;
                            }
                            break block53;
                        }
                        case 13: {
                            ((db)ai13).a.m(1);
                        }
                    }
                }
            }
        }
        return true;
    }

    private int b(byte by2, int n2, boolean bl2) {
        int n3 = this.a(by2, n2, false);
        by2 = (byte)n3;
        int n4 = n3 + ((db)this).a.c(bl2);
        by2 = (byte)n4;
        return n4;
    }

    private cq a() {
        if (this.a != null && this.a.k()) {
            if (this.a.b()) {
                this.a = null;
            } else {
                int n2;
                int n3 = ((er)((db)this).a).h - ((er)this.a).h;
                int n4 = Math.abs(n3);
                if (n4 <= 96 && (n2 = Math.abs(n4 = ((er)((db)this).a).i - ((er)this.a).i)) <= 96) {
                    if (n4 > n3 || n3 == 0) {
                        ((ar)((db)this).a).c = (byte)(n4 > 0 ? 1 : 2);
                    } else if (n4 > n3 || n4 == 0) {
                        ((ar)((db)this).a).c = (byte)(n3 > 0 ? 3 : 4);
                    }
                    return this.a;
                }
            }
        }
        this.b = ((db)this).a.b();
        return this.b;
    }

    private boolean a(byte by2, int n2, byte by3, boolean bl2) {
        if (bl2 && !this.b()) {
            return false;
        }
        this.b = this.a();
        if (this.b != null) {
            return ((db)this).a.a(this.b, by2, n2, ((ar)((db)this).a).c, by3, false, bl2, false);
        }
        return false;
    }

    protected final byte a() {
        return 4;
    }

    public final boolean a(byte by2) {
        return this.a();
    }

    public final boolean b(byte by2) {
        return false;
    }
}

