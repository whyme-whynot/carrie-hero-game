/*
 * Decompiled with CFR 0.152.
 */
final class eo
extends db {
    private final byte[] a = new byte[]{2, 2, -1, -1, 0, 10, 1, 0, 0, 1, 0, 3};
    private final byte[] b = new byte[]{0, 0, 0, 0, 0, 0, 0, 1, 2, 0, 2, 0};

    eo(ek ek2) {
        super(ek2);
    }

    public final boolean a(byte by2, int n2) {
        boolean bl2 = n2 == this.a[by2];
        block0 : switch (by2) {
            case 4: {
                eo eo2 = this;
                if (n2 == 0) {
                    n2 = ((db)eo2).a.f((byte)0) / 10;
                    ((db)eo2).a.c(-n2);
                    n2 = eo2.c((byte)4);
                    ((db)eo2).a.i(n2);
                }
                return true;
            }
            case 5: {
                eo eo3 = this;
                switch (n2) {
                    case 3: 
                    case 5: 
                    case 7: 
                    case 9: {
                        ed.a.c(2, 2);
                        break;
                    }
                    case 10: {
                        n2 = eo3.c((byte)5);
                        ((db)eo3).a.n(n2);
                    }
                }
                return true;
            }
            case 9: {
                if (n2 == 1) {
                    ed.a.c(3, 1);
                    break;
                }
                if (n2 != 3) break;
                ed.a.c(1, 2);
                break;
            }
            case 10: {
                switch (n2) {
                    case 0: 
                    case 1: 
                    case 2: 
                    case 3: {
                        bl2 = true;
                    }
                }
                break;
            }
            case 11: {
                switch (n2) {
                    case 2: {
                        g.a(1);
                        break block0;
                    }
                    case 3: 
                    case 4: 
                    case 5: {
                        ed.a.a(new cl(((db)this).a, 2, 11, -1));
                    }
                }
            }
        }
        if (bl2) {
            if (this.a(this.b[by2], by2, -1, false, false, false)) {
                eo eo4 = this;
                ek.h = (byte)-1;
            } else {
                return false;
            }
        }
        return true;
    }

    protected final byte a() {
        return 2;
    }

    public final boolean a(byte by2) {
        switch (by2) {
            case 4: 
            case 5: {
                return true;
            }
        }
        return this.a();
    }

    public final byte b() {
        return (byte)(((db)this).a.b > 0 ? 6 : 2);
    }

    public final boolean b(byte by2) {
        switch (by2) {
            case 4: 
            case 5: {
                return false;
            }
        }
        return true;
    }
}

