/*
 * Decompiled with CFR 0.152.
 */
import rpg.a;
import rpg.e;

public final class do
extends cd {
    private byte i;
    private static aa a = null;

    public do(o o2, byte by2, byte[] byArray) {
        super(o2, byArray, '\u0000');
        dz.a = "";
        this.i = by2;
        switch (this.i) {
            case 0: 
            case 2: {
                this.a(((ey)this).i + 2);
                return;
            }
            case 1: {
                this.a(((ey)this).i + 5);
            }
        }
    }

    protected final void a(dd dd2) {
        do do_ = this;
        if (a == null) {
            switch (do_.i) {
                case 0: 
                case 2: {
                    a = new aa(8);
                    break;
                }
                case 1: {
                    a = new aa(25);
                }
            }
        }
        if (a == null) {
            return;
        }
        super.a(dd2);
        int n2 = ((ey)this).e + 4;
        int n3 = ((ey)this).g - 8;
        int n4 = this.f + 38;
        o.a(dd2, n2 + 89, n4 - 11, 20, 12, 0x660000, 0xBD0000);
        dd2.a(0xFFFFFF);
        ah.a(dd2, n2 + 100, n4 - 11, a.a(), 0, 1);
        switch (this.i) {
            case 0: 
            case 2: {
                o.a(dd2, n2, n4, n3, 17, 0x660000, 0xBD0000);
                dd2.a(0xFFFFFF);
                dd2.a(a.a(), rpg.a.c, n4 + 1, 17);
                return;
            }
            case 1: {
                int n5 = n4;
                o.a(dd2, n2, n4, n3, 59, 0x660000, 0xBD0000);
                dd2.a(0xFFFFFF);
                String string = a.a();
                n3 = string.length();
                while (n3 > 0) {
                    while (by.a().a(string, 0, n3) >= 144) {
                        --n3;
                    }
                    String string2 = string.substring(0, n3);
                    dd2.a(string2, ((ey)this).e + 5, n5, 20);
                    n5 += 15;
                    string = string.substring(n3);
                    n3 = string.length();
                }
                break;
            }
        }
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3) && a.a().length() == 0) {
            if (this.i == 2) {
                dz.j();
                i.a().c();
                c.a(false);
            } else {
                a = null;
                ((o)this).a.c();
            }
            return true;
        }
        if (n2 == 8 && n3 != 53) {
            boolean bl2;
            String string;
            String string2 = string = a.a();
            if (string == null) {
                bl2 = false;
            } else if (string2.length() != 0) {
                for (int i2 = 0; i2 < string2.length(); ++i2) {
                    String string3 = string2.substring(i2, i2 + 1);
                    char c2 = string3.charAt(0);
                    if (c2 > '/' && c2 < ':' || c2 > '@' && c2 < '[') continue;
                    if (c2 > '`' && c2 < '{') {
                        bl2 = false;
                    } else {
                        if (c2 == ' ') continue;
                        if (c2 > '\u3130' && c2 < '\u3164') {
                            bl2 = false;
                        } else {
                            if (c2 > '\uabff' && c2 < '\ud789') continue;
                            bl2 = false;
                        }
                    }
                    break;
                }
            } else {
                bl2 = true;
            }
            if (bl2) {
                if (this.i == 0 || this.i == 2) {
                    if ((string = string.trim()).length() > 5) {
                        this.b = new cd((o)this, rpg.e.h.a(73), '\u0000');
                    } else if (string.length() > 0) {
                        dz.a = string;
                        a = null;
                        ((o)this).a.a((byte)10, ((o)this).a);
                    }
                } else {
                    dz.a = string;
                    a = null;
                    ((o)this).a.a((byte)10, ((o)this).a);
                }
            } else {
                this.b = new cd((o)this, rpg.e.h.a(62), '\u0000');
            }
            return true;
        }
        this.d();
        return a.a(n2, n3);
    }
}

