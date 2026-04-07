/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
package rpg;

import javax.microedition.rms.RecordStore;
import rpg.g;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b {
    private static final String[] a = new String[]{"HOL.gamedata1", "HOL.gamedata2", "HOL.gamedata3"};
    private static final String[] b = new String[]{"HOL.item1", "HOL.item2", "HOL.item3"};
    private static final String[] c = new String[]{"HOL.slot1", "HOL.slot2", "HOL.slot3"};
    private static final byte[][] a = new byte[][]{{54, 15, 39, 72, 95}, {46, 37, 30, 14, 62, 80}, {26, 27, 60, 58, 70}};
    private static final byte[][] b = new byte[][]{{62, 35, 7, 1, 85, 38, 41}, {2, 78, 24, 7, 16, 91}, {84, 87, 4, 57, 83}};

    public static final void a() {
        try {
            ed.m();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static final boolean a(byte[] byArray, byte by2) {
        return rpg.b.a(a[by2], byArray, a[by2]);
    }

    public static final byte[] a(byte by2) {
        return rpg.b.a(a[by2], a[by2]);
    }

    public static final boolean b(byte[] byArray, byte by2) {
        return rpg.b.a(b[by2], byArray, b[by2]);
    }

    public static final byte[] b(byte by2) {
        return rpg.b.a(b[by2], b[by2]);
    }

    public static final boolean c(byte[] byArray, byte by2) {
        return rpg.b.a(c[by2], byArray, b[by2]);
    }

    public static final byte[] c(byte by2) {
        return rpg.b.a(c[by2], b[by2]);
    }

    public static final boolean a(byte[] byArray) {
        return rpg.b.a("/d", byArray, b[0]);
    }

    public static final byte[] a() {
        return rpg.b.a("/d", b[0]);
    }

    public static final boolean b(byte[] byArray) {
        return rpg.b.a("HOL.storage", byArray, b[0]);
    }

    public static final byte[] b() {
        return rpg.b.a("HOL.storage", b[0]);
    }

    public static final boolean a() {
        byte[] byArray = new byte[16];
        byte[] byArray2 = byArray;
        byArray[0] = bh.g;
        byArray2[1] = bh.h;
        byArray2[2] = bh.i;
        byArray2[3] = bh.h ? (byte)1 : 0;
        byArray2[4] = bh.i ? (byte)1 : 0;
        byArray2[5] = bh.j ? (byte)1 : 0;
        byArray2[6] = ey.f ? (byte)1 : 0;
        byArray2[7] = ey.h;
        byArray2[8] = (byte)(ed.g ? 1 : 0);
        byArray2[9] = (byte)(ed.h ? 1 : 0);
        byArray2[10] = (byte)(ed.i ? 1 : 0);
        byArray2[11] = (byte)(ed.a ? 1 : 0);
        byArray2[12] = (byte)(ed.b ? 1 : 0);
        byArray2[13] = (byte)(ed.c ? 1 : 0);
        byArray2[14] = (byte)(ed.d ? 1 : 0);
        byArray2[15] = (byte)(ed.e ? 1 : 0);
        return rpg.b.a("HOL.gamestore", byArray2, b[0]);
    }

    public static final void b() {
        Object object = rpg.b.a("HOL.gamestore", b[0]);
        if (object == null) {
            rpg.b.a();
            return;
        }
        try {
            bh.g = object[0];
            bh.h = object[1];
            bh.i = object[2];
            bh.h = object[3] == 1;
            bh.i = object[4] == 1;
            bh.j = object[5] == 1;
            ey.f = object[6] == 1;
            ey.h = object[7];
            ed.g = object[8] == 1;
            ed.h = object[9] == 1;
            ed.i = object[10] == 1;
            ed.a = object[11] == 1;
            ed.b = object[12] == 1;
            ed.c = object[13] == 1;
            ed.d = object[14] == 1;
            ed.e = object[15] == 1;
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            rpg.b.a();
            return;
        }
    }

    private static final boolean a(String object, byte[] object2, byte[] byArray) {
        boolean bl2;
        br br2 = null;
        try {
            int n2;
            byte[] byArray2 = new byte[2 + ((byte[])object2).length + 5];
            byte[] byArray3 = byArray;
            byte[] byArray4 = new byte[((byte[])object2).length];
            int n3 = 0;
            for (n2 = 0; n2 < ((byte[])object2).length; ++n2) {
                if (++n3 == byArray3.length) {
                    n3 = 0;
                }
                byArray4[n2] = (byte)(object2[n2] ^ byArray3[n3]);
            }
            object2 = byArray4;
            g.a((short)(byArray2.length - 2), byArray2, 0);
            System.arraycopy(object2, 0, byArray2, 2, ((byte[])object2).length);
            object2 = rpg.b.a(object2, ((byte[])object2).length, byArray[0]);
            byArray2[byArray2.length - 5] = object2[0];
            byArray2[byArray2.length - 4] = object2[1];
            byArray2[byArray2.length - 3] = object2[2];
            byArray2[byArray2.length - 2] = object2[3];
            byArray2[byArray2.length - 1] = object2[4];
            br2 = new br((String)object, 0);
            n2 = byArray2.length;
            boolean bl3 = false;
            byArray3 = byArray2;
            object2 = br2;
            if (br2.a != null) {
                while (object2.a.startsWith("/")) {
                    object2.a = object2.a.substring(1);
                }
                while ((n3 = object2.a.indexOf("/")) > 0) {
                    object2.a = object2.a.substring(0, n3) + "." + object2.a.substring(n3 + 1);
                }
                if (byArray3 == null || n2 != byArray3.length) {
                    object2.a = new byte[n2];
                    System.arraycopy(byArray3, 0, object2.a, 0, n2);
                } else {
                    object2.a = byArray3;
                }
                try {
                    object = RecordStore.openRecordStore((String)object2.a, (boolean)true);
                    if (object.getNumRecords() == 0) {
                        object.addRecord(object2.a, 0, object2.a.length);
                    } else {
                        object.setRecord(1, object2.a, 0, object2.a.length);
                    }
                    object.closeRecordStore();
                }
                catch (Exception exception) {
                    object = exception;
                    exception.printStackTrace();
                }
            }
            object2 = br2;
            br2.a = null;
            br2 = null;
            bl2 = true;
        }
        catch (Exception exception) {
            bl2 = false;
            if (br2 != null) {
                try {
                    object2 = br2;
                    br2.a = null;
                }
                catch (Exception exception2) {}
            }
        }
        catch (Throwable throwable) {
            if (br2 != null) {
                try {
                    object2 = br2;
                    br2.a = null;
                }
                catch (Exception exception) {}
            }
            throw throwable;
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final byte[] a(String object, byte[] object2) {
        br br2 = null;
        Object object3 = null;
        try {
            br2 = new br((String)object, 1);
            object3 = new byte[2];
            br2.a((byte[])object3, 0, 2);
            object3 = new byte[(object3[0] & 0xFF) << 8 | object3[1] & 0xFF];
            br2.a((byte[])object3, 0, ((byte[])object3).length);
            Object by2 = object2[0];
            object = object3;
            int n2 = ((byte[])object3).length;
            byte[] byArray = rpg.b.a((byte[])object, n2 - 5, (byte)by2);
            object3 = !(object[n2 - 1] == byArray[4] && object[n2 - 2] == byArray[3] && object[n2 - 3] == byArray[2] && object[n2 - 4] == byArray[1] && object[n2 - 5] == byArray[0]) ? null : rpg.b.a(object3, (byte[])object2);
        }
        catch (Exception exception) {
            object3 = null;
            if (br2 == null) return object3;
            try {
                object2 = br2;
                br2.a = null;
                return object3;
            }
            catch (Exception exception2) {
                return object3;
            }
        }
        catch (Throwable throwable) {
            if (br2 == null) throw throwable;
            try {
                object2 = br2;
                br2.a = null;
                throw throwable;
            }
            catch (Exception exception) {}
            throw throwable;
        }
        try {
            object2 = br2;
            br2.a = null;
            return object3;
        }
        catch (Exception exception) {
            return object3;
        }
    }

    private static byte[] a(byte[] object, byte[] byArray) {
        if (((byte[])object).length <= 0) {
            return null;
        }
        int n2 = ((byte[])object).length - 5;
        byte[] byArray2 = new byte[n2];
        int n3 = 0;
        try {
            for (int i2 = 0; i2 < n2; ++i2) {
                if (++n3 == byArray.length) {
                    n3 = 0;
                }
                byArray2[i2] = (byte)(object[i2] ^ byArray[n3]);
            }
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return null;
        }
        return byArray2;
    }

    private static final byte[] a(byte[] byArray, int n2, byte by2) {
        byte[] byArray2 = new byte[]{0, 0, 0, 0, 0};
        byte[] byArray3 = byArray2;
        byArray2[2] = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            byArray3[0] = (byte)(byArray3[0] + byArray[i2]);
            byArray3[1] = (byte)(byArray3[1] + (byte)(byArray[i2] << 1));
            byArray3[3] = (i2 & 1) == 1 ? (byte)(byArray3[3] + byArray[i2]) : (byte)(byArray3[3] - byArray3[1]);
            byArray3[4] = (byte)(byArray3[4] + (byte)(byArray[i2] ^ by2));
        }
        return byArray3;
    }
}

