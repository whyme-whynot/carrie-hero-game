/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class z {
    private static z a = new z();
    private static byte a;
    private static byte b;
    public static ba a;
    public static int a;
    public static int b;
    public static boolean a;

    public static void a() {
        int n2;
        int n3 = cv.b();
        a = n2 = cv.a();
        String string = String.valueOf(n3);
        if (string.length() == 4) {
            a = (byte)Integer.valueOf(string.substring(0, 2)).intValue();
            b = (byte)Integer.valueOf(string.substring(2, 4)).intValue();
        }
        if (n3 != 0) {
            if (n3 == 1) {
                int[][] nArrayArray = new int[][]{{-1, -1, b * a}};
                eb.a(nArrayArray);
                a = true;
                return;
            }
            a = ba.a(a, b);
            int[][] nArrayArray = new int[][]{{a, b, a}};
            eb.a(nArrayArray);
        }
    }

    static {
        a = 1;
        b = 1000;
    }
}

