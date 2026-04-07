/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 *  javax.microedition.rms.RecordStoreFullException
 *  javax.microedition.rms.RecordStoreNotFoundException
 *  javax.microedition.rms.RecordStoreNotOpenException
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotFoundException;
import javax.microedition.rms.RecordStoreNotOpenException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ac {
    static ByteArrayOutputStream a = null;
    private static ByteArrayInputStream a = null;
    private static DataOutputStream a = null;
    private static DataInputStream a = null;
    private ab a;
    private static du a = new dc();
    private du b;
    private static ac[] a = new ac[6];

    public String a() {
        return "TELEM";
    }

    public void a() {
    }

    public void b() {
    }

    abstract byte[] a();

    abstract boolean a(byte[] var1);

    public static final int a(int n2, int n3) {
        return 0;
    }

    public static final int a(String string) {
        return Integer.parseInt(string);
    }

    static void a(byte[] byArray) {
        a = new ByteArrayInputStream(byArray);
    }

    static DataOutputStream a() {
        a = new ByteArrayOutputStream();
        a = new DataOutputStream(a);
        return a;
    }

    static DataInputStream a() {
        a = new DataInputStream(a);
        return a;
    }

    static void c() {
        try {
            if (a != null) {
                a.close();
            }
            if (a != null) {
                a.close();
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
        finally {
            a = null;
            a = null;
        }
    }

    static void d() {
        try {
            if (a != null) {
                a.close();
            }
            if (a != null) {
                a.close();
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
        finally {
            a = null;
            a = null;
        }
    }

    final void e() {
        byte[] byArray = a.toByteArray();
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)this.a(), (boolean)true);
            if (recordStore.getNumRecords() == 0) {
                recordStore.addRecord(byArray, 0, byArray.length);
            } else {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            }
        }
        catch (RecordStoreFullException recordStoreFullException) {
        }
        catch (RecordStoreNotFoundException recordStoreNotFoundException) {
        }
        catch (RecordStoreException recordStoreException) {}
        try {
            if (recordStore != null) {
                recordStore.closeRecordStore();
            }
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            return;
        }
        catch (RecordStoreException recordStoreException) {
            return;
        }
    }

    final ByteArrayInputStream a() {
        a = null;
        try {
            Object object = RecordStore.openRecordStore((String)this.a(), (boolean)false);
            object = object.getRecord(1);
            a = new ByteArrayInputStream((byte[])object);
        }
        catch (RecordStoreFullException recordStoreFullException) {
        }
        catch (RecordStoreNotFoundException recordStoreNotFoundException) {
        }
        catch (RecordStoreException recordStoreException) {}
        return a;
    }

    static void a(DataOutputStream dataOutputStream, int n2, int n3) {
        dataOutputStream.writeByte(n2);
        dataOutputStream.writeInt(n3);
    }

    static void a(DataOutputStream dataOutputStream, byte[] byArray, byte[][] byArray2) {
        dataOutputStream.writeByte(0);
    }

    static int a(DataInputStream dataInputStream) {
        dataInputStream.readByte();
        return dataInputStream.readInt();
    }

    public final void a(DataInputStream dataInputStream) {
        int n2 = dataInputStream.readByte();
        if (n2 != 0) {
            byte[][] byArrayArray = new byte[n2][];
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object;
                int n3 = dataInputStream.readByte();
                short s2 = dataInputStream.readShort();
                byArrayArray[i2] = new byte[s2];
                dataInputStream.read(byArrayArray[i2]);
                Object object2 = byArrayArray[i2];
                if (object2 == null || ((byte[])object2).length == 0) {
                    object = new String[]{};
                } else {
                    object2 = new String((byte[])object2);
                    int n4 = 0;
                    Vector<String> vector = new Vector<String>();
                    while (n4 < ((String)object2).length()) {
                        String string;
                        int n5 = ((String)object2).indexOf("|+]", n4);
                        if (n5 == -1) {
                            string = ((String)object2).substring(n4);
                            n4 = ((String)object2).length();
                        } else {
                            string = ((String)object2).substring(n4, n5);
                            n4 = n5 + "|+]".length();
                        }
                        vector.addElement(string);
                    }
                    object2 = new String[vector.size()];
                    for (n4 = 0; n4 < ((Object)object2).length; ++n4) {
                        object2[n4] = (String)vector.elementAt(n4);
                    }
                    object = object2;
                }
                object2 = object;
                a.a(n3, (String[])object2);
                if (this.b != null) {
                    this.b.a(n3, (String[])object2);
                }
                System.out.print("Action" + n3);
                System.out.print("(");
                for (n3 = 0; n3 < ((Object)object2).length; ++n3) {
                    System.out.print((String)object2[n3]);
                    if (n3 == ((Object)object2).length - 1) continue;
                    System.out.print(", ");
                }
                System.out.println(")");
            }
        }
    }

    public final void a(ab ab2) {
        this.a = ab2;
    }

    public final ab a() {
        return this.a;
    }

    public final void a(du du2) {
        this.b = du2;
    }

    public static ac a(int n2) {
        if (a[n2] == null) {
            switch (n2) {
                case 0: {
                    ac.a[n2] = new bw();
                    break;
                }
                case 1: {
                    ac.a[n2] = new cs();
                    break;
                }
                case 2: {
                    ac.a[n2] = new cv();
                    break;
                }
                case 4: {
                    ac.a[n2] = new df();
                }
            }
        }
        return a[n2];
    }
}

