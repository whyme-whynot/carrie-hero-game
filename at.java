/*
 * Decompiled with CFR 0.152.
 */
final class at
extends dk {
    public at(short s2, short s3, short s4, byte by2) {
        super((short)1, (short)1, s4, by2);
    }

    protected final void a(int n2, int n3) {
    }

    protected final boolean a(int n2) {
        if (((ak)this).a == 3) {
            switch (n2) {
                case 9: {
                    g.a(1);
                    break;
                }
                case 10: {
                    ed.a.c(5, 2);
                    new v(0, 180, 170, ((cq)this).a, 11, false, null, 0, 0, 0);
                }
            }
            return n2 == 10;
        }
        return false;
    }

    protected final void b() {
        ar[] arArray = cq.a();
        for (int i2 = 0; i2 < 2; ++i2) {
            if (arArray[i2] == null || arArray[i2].t > this.t + 10) continue;
            this.b(arArray[i2], (int)this.a(), (byte)2);
            if (!arArray[i2].g()) continue;
            arArray[i2].b((byte)3);
        }
    }

    protected final void a() {
        switch (((ar)this).b) {
            case 3: {
                this.h = (byte)4;
                break;
            }
            case 6: {
                this.h = 1;
                break;
            }
            default: {
                this.h = 0;
            }
        }
        ((cq)this).g = ((cq)this).a.a(this.h);
    }
}

