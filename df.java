/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class df
extends ac {
    private String a;

    public df() {
        el el2 = new el();
        this.a(el2);
    }

    public final String a() {
        return "TELT_NOTES";
    }

    final byte[] a() {
        Object object = ac.a();
        try {
            ac.a((DataOutputStream)object, 4, 0);
            ac.a((DataOutputStream)object, null, null);
        }
        catch (IOException iOException) {}
        object = ac.a.toByteArray();
        ac.c();
        return object;
    }

    final boolean a(byte[] object) {
        boolean bl2 = true;
        ac.a((byte[])object);
        object = ac.a();
        try {
            int n2 = ac.a((DataInputStream)object);
            byte[] byArray = new byte[n2];
            int n3 = ((DataInputStream)object).read(byArray);
            if (n3 == -1) {
                n3 = byArray.length;
            }
            this.a = new String(byArray, 0, n3);
            this.a((DataInputStream)object);
        }
        catch (IOException iOException) {
            bl2 = false;
        }
        ac.d();
        return bl2;
    }
}

