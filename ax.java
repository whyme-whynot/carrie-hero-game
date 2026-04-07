/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ax {
    private static Vector a = new Vector();
    static ab a;

    public static void a() {
        a.removeAllElements();
    }

    public static void a(ab ab2) {
        a.addElement(ab2);
    }

    private static ab a() {
        while (a.size() > 0) {
            if (a != null) {
                a = null;
                a.removeElementAt(0);
                continue;
            }
            return (ab)a.elementAt(0);
        }
        return null;
    }

    private static boolean b() {
        ab ab2;
        if (a != null) {
            a.b();
        }
        if ((ab2 = ax.a()) == null) {
            a = null;
            return false;
        }
        ab2.a();
        a = ab2;
        return true;
    }

    public static int a() {
        boolean bl2;
        int n2;
        if (a != null ? (n2 = a.a(System.currentTimeMillis())) == -1 && !ax.b() : !(bl2 = ax.b())) {
            return -1;
        }
        return 0;
    }

    public static void a(int n2, int n3) {
        if (a != null) {
            a.b(n2, n3);
        }
    }

    public static void a(dd dd2) {
        if (a != null) {
            a.a(dd2);
        }
    }

    public static boolean a() {
        return !a.isEmpty();
    }
}

