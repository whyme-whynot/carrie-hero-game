/*
 * Decompiled with CFR 0.152.
 */
final class ag
extends db {
    private final byte[] a = new byte[]{2, 3, 1, 4};
    private final byte[] b = new byte[]{0, 3, 1, 1};

    ag(ek ek2) {
        super(ek2);
    }

    public final boolean a(byte by2, int n2) {
        switch (by2) {
            case 4: {
                if (n2 >= 2 && n2 <= 5) {
                    ((db)this).a.c(true);
                } else if (n2 == 7 || n2 == 9) {
                    ed.a.c(2, n2);
                    ((db)this).a.c(false);
                }
                if (n2 == 7) {
                    n2 = this.a((byte)4, false);
                    ((db)this).a.a(by2, n2, this.a(), false, false, false);
                    ag ag2 = this;
                    ek.h = (byte)-1;
                }
                return true;
            }
            case 5: {
                ag ag3 = this;
                if (n2 != 3) break;
                cq cq2 = ((db)ag3).a.a();
                if (cq2 != null && cq2.a(((db)ag3).a, (byte)5, -1, false, ((ar)((db)ag3).a).c, ag3.a(), false, true, false)) {
                    int n3 = ag3.c((byte)5);
                    cq2.c(n3);
                }
                int n4 = 5;
                ag ag4 = ag3;
                ek.h = (byte)-1;
                break;
            }
            case 6: {
                ag ag5 = this;
                if (n2 != 4) break;
                n2 = ag5.a((byte)6, false);
                ((db)ag5).a.a((byte)6, (byte)3, ag5.a(), n2);
                int n5 = 6;
                ag ag6 = ag5;
                ek.h = (byte)-1;
                break;
            }
            case 7: {
                ag ag7 = this;
                if (n2 == 4) {
                    n2 = ag7.c((byte)7);
                    for (byte by3 = 1; by3 <= 12; by3 = (byte)(by3 + 1)) {
                        cq cq3 = ((db)ag7).a.b(by3);
                        if (cq3 == null) continue;
                        if (rpg.g.a(0, 99) < n2) {
                            cq3.g(75);
                            cq3.a(((db)ag7).a, (byte)7, -1, false, ((ar)((db)ag7).a).c, (byte)1, false, true, false);
                            continue;
                        }
                        cq3.D();
                    }
                }
                return true;
            }
            case 8: {
                ag ag8 = this;
                if (n2 == 6) {
                    n2 = ((db)ag8).a.f((byte)0) / 10;
                    int n6 = ag8.a((byte)8, n2, false);
                    ((db)ag8).a.c(-n2);
                    ((db)ag8).a.h(n6);
                    ce.c = true;
                } else if (n2 == 4) {
                    g.a(1);
                }
                return true;
            }
            case 9: {
                if (n2 == 0 || n2 == 2 || n2 == 4) {
                    n2 = this.a((byte)9, false);
                    if (((db)this).a.a((byte)9, n2, this.a())) {
                        by2 = (byte)9;
                        ag ag9 = this;
                        ek.h = (byte)-1;
                    } else {
                        return false;
                    }
                }
                return true;
            }
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                if ((n2 = n2 == this.a[by2] ? 1 : 0) == 0) break;
                if (this.a(this.b[by2], by2, -1, false, false, false)) {
                    ag ag10 = this;
                    ek.h = (byte)-1;
                    break;
                }
                return false;
            }
        }
        return true;
    }

    protected final byte a() {
        int n2 = 1;
        bx bx2 = ((db)this).a.a((byte)3);
        if (bx2 != null && ((ba)bx2).a == 0) {
            n2 = 3;
        }
        return (byte)n2;
    }

    public final boolean a(byte by2) {
        switch (by2) {
            case 7: 
            case 8: {
                return true;
            }
        }
        return this.a();
    }

    public final boolean b(byte by2) {
        switch (by2) {
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return false;
            }
        }
        return true;
    }
}

