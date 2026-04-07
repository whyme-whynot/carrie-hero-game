/*
 * Decompiled with CFR 0.152.
 */
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class av
extends db {
    private final byte[] a;
    private final byte[] b;
    private boolean a = false;

    av(ek ek2) {
        super(ek2);
        this.b = new byte[]{2, 1, 1, 4};
    }

    public final boolean a(byte by2, int n2) {
        int n3 = -1;
        byte by3 = n2 == this.a[by2] ? (byte)1 : 0;
        byte n4 = 0;
        av av2 = this;
        byte by4 = 1;
        switch (by2) {
            case 0: 
            case 1: 
            case 2: {
                if (by3 != 0) {
                    this.a = this.a(this.b[by2], by2, -1, false, false, false);
                    if (this.a) {
                        av av3 = this;
                        ek.h = (byte)-1;
                    } else {
                        return false;
                    }
                }
                return true;
            }
            case 3: {
                if (!this.a) {
                    ((db)this).a.b(0);
                    return true;
                }
                this.a(n2);
                if (by3 != 0) {
                    n4 = this.c();
                    this.a(this.b[by2], by2, -1, n4 != 0, false, false);
                }
                return true;
            }
            case 4: {
                cq cq2;
                this.a(n2);
                if (by3 != 0 && (cq2 = ((db)this).a.b()) != null) {
                    n3 = this.a((byte)4, false);
                    ((db)this).a.a(cq2, by2, n3, ((ar)((db)this).a).c, (byte)22, this.c(), false, false);
                    for (by3 = 1; by3 <= 8; by3 = (byte)(by3 + 1)) {
                        boolean bl2 = this.c();
                        n4 = 22;
                        int n5 = n3;
                        byte by5 = by3;
                        byte by6 = by2;
                        cq cq3 = cq2;
                        av av4 = this;
                        boolean bl3 = (cq3 = cq3.a(by5)) != null ? ((db)av4).a.a(cq3, by6, n5, ((ar)((db)av4).a).c, (byte)22, bl2, false, false) : false;
                    }
                }
                return true;
            }
            case 5: {
                if (by3 != 0) {
                    ((db)this).a.e((byte)3);
                } else if (n2 == 2 && ((db)this).a.a() != null) {
                    ((db)this).a.f((byte)6);
                }
                return true;
            }
            case 6: {
                this.a(n2);
                if (by3 == 0) break;
                n3 = this.a((byte)5, false);
                n4 = this.c();
            }
        }
        return by3 == 0 || ((db)this).a.a(by2, n3, by4, n4 != 0, false, false);
    }

    private void a(int n2) {
        if (n2 == 2) {
            ((db)this).a.m(5);
            return;
        }
        if (n2 == 4) {
            ((db)this).a.m(-3);
        }
    }

    protected final byte a() {
        return 1;
    }

    public final boolean a(byte by2) {
        return this.a();
    }

    private boolean c() {
        return g.a(1, 100) < this.c((byte)11);
    }

    public final boolean b(byte by2) {
        return by2 != 4;
    }
}

