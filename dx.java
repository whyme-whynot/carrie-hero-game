/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import rpg.a;
import rpg.e;

final class dx
extends dz {
    private String b = null;
    protected int e = 0;
    public ba a = null;
    private String c = null;

    public dx(o o2, ba ba2) {
        super(o2, (byte)5);
        if (dz.a == null || this.f) {
            this.g();
        }
    }

    final boolean a(int n2, int n3) {
        if (this.b(n2, n3)) {
            return true;
        }
        if (o.g(n2, n3)) {
            this.c();
            ((o)this).a.c();
            return true;
        }
        if (o.f(n2, n3)) {
            switch (((o)this).a) {
                case 0: {
                    ((o)this).b = new do((o)this, 0, rpg.e.h.a(61));
                    break;
                }
                case 1: {
                    ((o)this).b = new bl(this, rpg.e.h.a(65));
                    break;
                }
                case 2: {
                    ((o)this).b = new ee((o)this, rpg.e.h.a(66, 67));
                    break;
                }
                case 3: {
                    ((o)this).b = new do((o)this, 1, rpg.e.h.a(63));
                    break;
                }
                case 4: {
                    ((o)this).b = this.b == null || this.b.length() == 0 ? new cd((o)this, rpg.e.h.a(38), '\u0000') : (this.e == 0 && this.a == null && (this.c == null || this.c.trim().length() == 0) ? new cd((o)this, rpg.e.h.a(26), '\u0000') : new cf((o)this, rpg.e.h.a(64), 3, false, true));
                }
            }
            return true;
        }
        return this.c(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(byte by2, byte by3) {
        byte[] byArray;
        block31: {
            this.c();
            if (by2 == 10) {
                switch (((o)this).a) {
                    case 0: {
                        this.b = dz.a;
                        break;
                    }
                    case 3: {
                        this.c = dz.a;
                        break;
                    }
                }
                dz.a = "";
            } else if (by2 == 6) {
                if (by3 == 0) {
                    ((o)this).b = new eg(this, 1);
                } else {
                    this.a = null;
                }
            }
            if (by2 != 3) return;
            if (by3 != 0) return;
            ((o)this).b = new cd((o)this, rpg.e.h.a(4));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            byArray = null;
            try {
                if (this.b == null) {
                    dataOutputStream.writeByte(0);
                } else {
                    byArray = this.b.getBytes();
                    dataOutputStream.writeByte(byArray.length);
                    ((OutputStream)dataOutputStream).write(byArray);
                }
                dataOutputStream.writeInt(this.e);
                if (this.a == null) {
                    dataOutputStream.writeLong(0L);
                } else {
                    dataOutputStream.writeLong(this.a.a);
                }
                if (this.c == null) {
                    dataOutputStream.writeByte(0);
                } else {
                    byArray = this.c.getBytes();
                    dataOutputStream.writeByte(byArray.length);
                    ((OutputStream)dataOutputStream).write(byArray);
                }
                byArray = byteArrayOutputStream.toByteArray();
            }
            catch (Exception exception) {
                byArray = null;
                try {
                    dataOutputStream.close();
                }
                catch (Exception exception2) {}
                try {
                    byteArrayOutputStream.close();
                }
                catch (Exception exception3) {}
                break block31;
            }
            catch (Throwable throwable) {
                try {
                    dataOutputStream.close();
                }
                catch (Exception exception) {}
                try {
                    byteArrayOutputStream.close();
                    throw throwable;
                }
                catch (Exception exception) {}
                throw throwable;
            }
            try {
                dataOutputStream.close();
            }
            catch (Exception exception) {}
            try {
                byteArrayOutputStream.close();
            }
            catch (Exception exception) {}
        }
        if (byArray == null) {
            this.c();
            return;
        }
        byArray = c.a((byte)24, byArray);
        this.a(byArray, false, false);
    }

    protected final void a(dd dd2) {
        this.a(dd2, rpg.e.h.a(2), true, false);
        int n2 = ((o)this).a + 4;
        int n3 = ((o)this).a + 22;
        int n4 = ((o)this).a + 68;
        int n5 = ((o)this).b + 18;
        o.a(dd2, n2, n5, 14, 12, ((o)this).a == 0 ? 0x660000 : 3550755, ((o)this).a == 0 ? 0xBD0000 : 7027456);
        o.a(dd2, n3, n5, 93, 12, ((o)this).a == 0 ? 0x660000 : 3550755, ((o)this).a == 0 ? 0xBD0000 : 7027456);
        if (this.b != null && this.b.length() != 0) {
            dd2.a(0xFFFFFF);
            ah.a(dd2, n4, n5, this.b.getBytes(), 0, 1);
        } else {
            dd2.a(((o)this).a == 0 ? 16775602 : 12630160);
            ah.a(dd2, n4, n5, rpg.e.h.a(57), 0, 1);
        }
        ah.a(dd2, ((o)this).a + 5, n5, rpg.e.h.a(46), 0);
        o.a(dd2, n2, n5 += 14, 14, 12, ((o)this).a == 1 ? 0x660000 : 3550755, ((o)this).a == 1 ? 0xBD0000 : 7027456);
        dd2.a(rpg.e.u, n2 + 7, n5 + 5, 3);
        o.a(dd2, n3, n5, 93, 12, ((o)this).a == 1 ? 0x660000 : 3550755, ((o)this).a == 1 ? 0xBD0000 : 7027456);
        if (this.e > 0) {
            o.b(dd2, this.e, n4, n5 + 2, 1, 0);
        } else {
            dd2.a(((o)this).a == 1 ? 16775602 : 12630160);
            ah.a(dd2, n4, n5, rpg.e.h.a(58), 0, 1);
        }
        o.a(dd2, n2, n5 += 14, 14, 14, ((o)this).a == 2 ? 0x660000 : 3550755, ((o)this).a == 2 ? 0xBD0000 : 7027456);
        o.a(dd2, n3, n5, 93, 12, ((o)this).a == 2 ? 0x660000 : 3550755, ((o)this).a == 2 ? 0xBD0000 : 7027456);
        if (this.a != null) {
            this.a.a(dd2, n2, n5 - 1, true, true);
            dd2.a(0xFFFFFF);
            ah.a(dd2, n4, n5, this.a.a, 0, 1);
        } else {
            dd2.a(((o)this).a == 2 ? 16775602 : 12630160);
            ah.a(dd2, n4, n5, rpg.e.h.a(59), 0, 1);
        }
        o.a(dd2, n3, n5 += 14, 93, 41, ((o)this).a == 3 ? 0x660000 : 3550755, ((o)this).a == 3 ? 0xBD0000 : 7027456);
        if (this.c != null && this.c.length() > 0) {
            dd2.a(0xFFFFFF);
            ah.a(dd2, n3 + 2, n5 + 2, 89, 0, this.c.getBytes());
        } else {
            dd2.a(((o)this).a == 3 ? 16775602 : 12630160);
            ah.a(dd2, n4, n5, rpg.e.h.a(60), 0, 1);
        }
        o.a(dd2, n2, n5 += 43, 111, 12, ((o)this).a == 4 ? 0x660000 : 3550755, ((o)this).a == 4 ? 0xBD0000 : 7027456);
        dd2.a(((o)this).a == 4 ? 16775602 : 12630160);
        ah.a(dd2, rpg.a.c, n5, rpg.e.h.a(2), 0, 1);
    }
}

