/*
 * Decompiled with CFR 0.152.
 */
import rpg.b;
import rpg.e;
import rpg.f;

final class em
extends ea {
    private boolean h = false;

    public em(o o2) {
        super(o2, (byte)7, (byte)3, (byte)3);
        ea.g = true;
    }

    public static void g() {
        if (ea.b != null) {
            ea.b = null;
        }
        if (ea.a != null) {
            ea.a = null;
        }
        if (ea.d != null) {
            ea.d = null;
        }
        if (ea.e != null) {
            ea.e = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (this.h) {
            this.h = false;
            return true;
        }
        if (o.g(n2, n3)) {
            if (((o)this).a instanceof bh) {
                ((o)this).a.a = (byte)4;
            }
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            n3 = ((o)this).a;
            em em2 = this;
            Object object = ed.a.a((byte)n3);
            if (object == null) {
                if (((o)em2).a == 5) {
                    if (!ed.b()) {
                        em2.a(bh.a.a(38));
                        return true;
                    }
                    if (ed.b != 2 && ed.a.a((byte)3) == null) {
                        em2.a(bh.a.a(59));
                        return true;
                    }
                }
                byte[] byArray = ea.a[((o)em2).a];
                object = byArray;
                if (byArray != null) {
                    ((o)em2).b = new bv(em2, ((o)em2).a);
                    return true;
                }
                em2.a(bh.a.a(60));
                return true;
            }
            byte[] byArray = ea.a[((o)em2).a];
            object = byArray;
            if (byArray != null) {
                ((o)em2).b = new ee(em2, bh.a.a(65, 66), 1);
                return true;
            }
            ((o)em2).b = new cf((o)em2, bh.a.a(67), 3, true);
            return true;
        }
        if (n3 == 52) return this.a((byte)3);
        if (n2 == 2) {
            return this.a((byte)3);
        }
        if (n3 == 54) return this.a((byte)4);
        if (n2 == 5) {
            return this.a((byte)4);
        }
        if (n3 == 50) return this.b((byte)3);
        if (n2 == 1) {
            return this.b((byte)3);
        }
        if (n3 == 56) return this.b((byte)4);
        if (n2 != 6) return true;
        return this.b((byte)4);
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 6) {
            if (by3 == 0) {
                byte[] byArray = ea.a[((o)this).a];
                if (byArray != null) {
                    ((o)this).b = new bv(this, ((o)this).a);
                }
                return;
            }
            if (by3 == 1) {
                ((o)this).b = new cf((o)this, bh.a.a(67), 3, true, true);
                return;
            }
        } else if (by2 == 3 && by3 == 0) {
            by3 = ((o)this).a;
            em em2 = this;
            ek ek2 = ed.a;
            ek2.j(by3);
            ek2.i();
            by3 = ea.a[by3];
            if (by3 >= 0) {
                rpg.e.a(rpg.e.a, (int)by3);
            }
            ea.g = true;
            em2.a(bh.a.a(68));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean a(byte by2) {
        if (by2 == 4) {
            if (((o)this).a != 6) {
                if (((o)this).a % 3 == 2) {
                    ((o)this).a = (byte)(((o)this).a - 2);
                    return true;
                }
                ((o)this).a = (byte)(((o)this).a + 1);
                return true;
            }
        } else {
            if (((o)this).a == 6) {
                ((o)this).a = (byte)3;
                return true;
            }
            if (((o)this).a % 3 == 0) {
                ((o)this).a = (byte)(((o)this).a + 2);
                return true;
            }
        }
        ((o)this).a = (byte)(((o)this).a - 1);
        return true;
    }

    private boolean b(byte by2) {
        if (by2 == 4) {
            ((o)this).a = (byte)(((o)this).a + ((o)this).c);
            if (((o)this).a > 8) {
                ((o)this).a = 1;
            }
            if (((o)this).a > 6) {
                ((o)this).a = (byte)6;
            }
        } else {
            ((o)this).a = ((o)this).a == 6 ? (byte)4 : (byte)(((o)this).a - ((o)this).c);
            if (((o)this).a == -2) {
                ((o)this).a = (byte)6;
            } else if (((o)this).a < 0) {
                ((o)this).a = 1;
            }
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    protected final void a(dd dd2) {
        Object object;
        byte by2;
        block23: {
            if (!ed.c) {
                ed.c = true;
                rpg.b.a();
                this.h = true;
                ed.a = rpg.e.a.a(13);
                ey.f(dd2, rpg.f.a, rpg.f.b, 160, 174);
                dd2.a(15723216);
                dd2.d(rpg.f.a, rpg.f.b, 159, 173);
                dd2.a(3550755);
                if (ed.a != null) {
                    ah.a(dd2, rpg.f.a + 10, rpg.f.b + 10, 150, 1, ed.a);
                }
                return;
            }
            if (!ea.g) break block23;
            ea.b = new byte[7];
            for (int i2 = 0; i2 < 7; ++i2) {
                ea.b[i2] = -1;
            }
            ea.b = ed.a().b();
            em em2 = this;
            ea.a = new byte[7][];
            for (by2 = 0; by2 < 7; by2 = (byte)(by2 + 1)) {
                Object object2;
                block24: {
                    byte by3 = by2;
                    byte by4 = -1;
                    byte by5 = -1;
                    block0 : switch (by3) {
                        case 0: 
                        case 4: 
                        case 6: {
                            by4 = (byte)(by3 + 8);
                            if (!ed.a()) break;
                            by4 = (byte)(by4 + 1);
                            break;
                        }
                        case 1: {
                            by4 = 10;
                            break;
                        }
                        case 2: {
                            by4 = 11;
                            break;
                        }
                        case 3: {
                            switch (ed.b) {
                                case 0: {
                                    by4 = 0;
                                    by5 = 1;
                                    break block0;
                                }
                                case 1: 
                                case 5: {
                                    by4 = 4;
                                    break block0;
                                }
                                case 2: {
                                    by4 = 2;
                                    by5 = 3;
                                    break block0;
                                }
                                case 3: {
                                    by4 = 5;
                                    break block0;
                                }
                                case 4: {
                                    by4 = 6;
                                }
                            }
                            break;
                        }
                        case 5: {
                            switch (ed.b) {
                                case 1: {
                                    by4 = 4;
                                    break block0;
                                }
                                case 3: {
                                    by4 = 5;
                                    break block0;
                                }
                                case 2: {
                                    by4 = 7;
                                    break block0;
                                }
                            }
                            object2 = null;
                            break block24;
                        }
                    }
                    object = ed.a().a(by4, by5, true, ed.a.a());
                    object2 = object;
                }
                if (object2 == null) continue;
                ea.a[by2] = new byte[((ba)object).length];
                ea.a[by2] = (byte[])object;
            }
            this.a();
            ea.g = false;
        }
        by2 = ((o)this).a;
        object = ea.a(by2);
        this.a(dd2, by2, (ba)object, false, ((o)this).a == 5);
    }

    protected final void b(dd dd2) {
        int n2 = ((o)this).a / ((o)this).c;
        int n3 = ((o)this).a % ((o)this).c;
        int n4 = ((o)this).a + 19 + n3 * 15;
        n3 = ((o)this).b + 24 + n2 * 15 + (n3 == 1 ? -7 : 0);
        if (n2 == 2) {
            n4 = ((o)this).a + 19 + 15;
            n3 = ((o)this).b + 24 + 30 - 7;
        }
        if (!this.h) {
            this.a(dd2, n4, n3, 13, 13);
        }
    }

    public static boolean a(ba ba2) {
        switch (ba2.a) {
            case 8: 
            case 12: 
            case 14: {
                return !ed.a();
            }
            case 9: 
            case 13: 
            case 15: {
                return ed.a();
            }
            case 10: 
            case 11: {
                return true;
            }
        }
        switch (ed.b) {
            case 0: {
                if (ba2.a != 0 && ba2.a != 1) break;
                return true;
            }
            case 1: 
            case 5: {
                if (ba2.a != 4) break;
                return true;
            }
            case 2: {
                if (ba2.a != 2 && ba2.a != 3 && ba2.a != 7) break;
                return true;
            }
            case 3: {
                if (ba2.a != 5) break;
                return true;
            }
            case 4: {
                if (ba2.a != 6) break;
                return true;
            }
        }
        return false;
    }
}

