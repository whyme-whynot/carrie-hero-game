/*
 * Decompiled with CFR 0.152.
 */
import rpg.RPGHeroEx;
import rpg.a;
import rpg.d;
import rpg.e;
import rpg.f;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class i
extends o
implements f {
    private static i a = null;

    public static i a() {
        if (a == null) {
            a = new i();
        }
        return a;
    }

    public static void a() {
        if (a != null) {
            a = null;
        }
        ed.a = null;
        System.gc();
        Runtime.getRuntime().gc();
    }

    public i() {
        super(null, (byte)10);
        ((o)this).a = ed.i > 0 ? (byte)1 : 0;
        this.f();
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (this.d(n2, n3)) {
            while (((o)this).a == 1 && ed.i <= 0 || ((o)this).a == 2 && ey.f) {
                if (n2 == 5 || n3 == 54) {
                    ((o)this).a = (byte)(((o)this).a + 1);
                    continue;
                }
                ((o)this).a = (byte)(((o)this).a - 1);
            }
            this.f();
            return true;
        }
        if (o.f(n2, n3)) {
            n3 = ((o)this).a;
            i i2 = this;
            switch (n3) {
                case 0: 
                case 1: {
                    i2.b = new bb(i2, (byte)n3);
                    break;
                }
                case 4: {
                    i2.b = new bn((o)i2, false);
                    break;
                }
                case 5: {
                    i2.b = new s((o)i2, false);
                    break;
                }
                case 6: {
                    i2.b = new j(i2);
                    break;
                }
                case 7: {
                    RPGHeroEx.a.a("GameCenterUrl");
                    break;
                }
                case 8: {
                    i2.b = new cu(i2);
                    break;
                }
                case 3: {
                    i2.b = new bb(i2, (byte)n3);
                    break;
                }
                case 9: {
                    byte[] byArray = rpg.d.K;
                    v0.b = new cf((o)i2, byArray, 3, false, true);
                    break;
                }
                case 2: {
                    i2.b = new ci(i2);
                    ci.e = true;
                }
            }
            return true;
        }
        return false;
    }

    final void a(byte by2, byte by3) {
        this.c();
        if (by2 == 3 && by3 == 0) {
            switch (((o)this).a) {
                case 9: {
                    try {
                        int n2;
                        String string;
                        int n3;
                        cs.a(54);
                        long l2 = 0L;
                        for (by3 = 0; by3 < 3; by3 = (byte)(by3 + 1)) {
                            int n4;
                            byte[] byArray = ed.a[by3];
                            if (byArray == null) continue;
                            l2 += g.a(byArray, 18);
                            n3 = n4 = byArray[14];
                            string = "";
                            if (n3 > 0 && n3 <= 15) {
                                string = "1 to 15";
                            } else if (n3 >= 16 && n3 <= 30) {
                                string = "16 to 30";
                            } else if (n3 >= 31 && n3 <= 45) {
                                string = "31 to 45";
                            } else if (n3 >= 46 && n3 <= 60) {
                                string = "46 to 60";
                            } else if (n3 >= 61 && n3 <= 75) {
                                string = "61 to 75";
                            } else if (n3 >= 76 && n3 <= 99) {
                                string = "76 to 99";
                            }
                            cs.a(68, string);
                        }
                        by3 = (byte)(l2 % 60L);
                        int n5 = (int)((l2 /= 60L) % 60L);
                        n3 = n2 = (int)(l2 / 60L);
                        string = "";
                        if (n3 < 2) {
                            string = "Less than 2H";
                        } else if (n3 >= 2 && n3 < 10) {
                            string = "2H to 10H";
                        } else if (n3 >= 10 && n3 < 20) {
                            string = "11H to 20H";
                        } else if (n3 >= 20) {
                            string = "More than 20H";
                        }
                        cs.a(67, string);
                        System.out.println("playtime=" + n2 + ":" + n5 + ":" + by3);
                        au.b();
                    }
                    catch (Exception exception) {
                        Exception exception2 = exception;
                        exception.printStackTrace();
                    }
                    RPGHeroEx.a.destroyApp(true);
                }
            }
        }
    }

    protected final void a(dd dd2) {
        ce.a();
        rpg.a.c(dd2);
        if (!this.b) {
            this.b(dd2);
        }
    }

    protected final void b(dd dd2) {
        int n2;
        if (this.e < 8) {
            n2 = 30 * this.e;
            dd2.a(n2, n2, n2);
        } else {
            dd2.a(0xFFFFFF);
        }
        n2 = rpg.a.d + (rpg.a.d >> 1) - 3;
        dd2.a(rpg.e.a, rpg.a.c, n2, 17);
        ah.a(dd2, rpg.a.c, n2 + 3, rpg.e.c.a(((o)this).a), 0, 1);
    }

    protected final void b() {
        if (this.e > 8) {
            this.b = false;
        }
    }
}

