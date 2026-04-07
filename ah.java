/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ah {
    private static boolean b = false;
    public static boolean a = true;
    private static byte[] a;
    private static final byte[] b;
    private static final int[] a;
    private static byte[] c;
    private static byte[] d;
    private static byte[] e;
    private static byte[] f;
    private static byte[] g;
    private static byte[] h;
    private static byte[] i;
    public static int a;
    private static int b;
    private static String a;
    private static int c;
    private static byte[][] a;
    private static int d;
    private static int[] b;
    private static byte[] j;
    private static byte[] k;
    private static int e;

    public static void a(dd dd2, int n2, int n3, byte[] byArray, int n4) {
        ah.a(dd2, n2, n3, 1000, n4, byArray, 0, 0, byArray.length);
    }

    public static void a(dd dd2, int n2, int n3, int n4, int n5, byte[] byArray) {
        ah.a(dd2, n2, n3, n4, n5, byArray, 0, 0, byArray.length);
    }

    public static void a(dd dd2, int n2, int n3, byte[] byArray, int n4, int n5) {
        byte[] byArray2 = byArray;
        int n6 = ah.b(byArray, 0, 0);
        switch (n5) {
            case 4: {
                n6 = 0;
                break;
            }
            case 1: {
                n6 /= 2;
            }
        }
        ah.a(dd2, n2 - n6, n3, 1000, n4, byArray, 0, 0, byArray.length);
    }

    public static void a(dd dd2, int n2, int n3, int n4, int n5, byte[] byArray, int n6, int n7, int n8) {
        ah.a(dd2, n2, n3, n4, byArray, n6, n7, n8, 4);
    }

    public static void a(dd dd2, int n2, int n3, int n4, byte[] byArray, int n5, int n6, int n7, int n8) {
        try {
            int n9;
            int n10;
            int n11;
            int n12;
            if (!b) {
                return;
            }
            int n13 = n5;
            int n14 = n2;
            switch (n8) {
                case 4: {
                    n14 = n2;
                    break;
                }
                case 1: {
                    n14 = n2 - (ah.b(byArray, n5, n4) >> 1);
                }
            }
            byte[] byArray2 = new byte[32];
            int n15 = 0;
            for (n12 = 0; n12 < n5; ++n12) {
                if ((byArray[n12] & 0x80) != 0) {
                    ++n12;
                    continue;
                }
                n11 = ah.a(byArray[n12]);
                if (n11 == -1 || !a) continue;
                dd2.a(n11);
            }
            while (n13 < n5 + n6) {
                if ((byArray[n13] & 0xF0) == 240) {
                    if (n15 + b > n4) {
                        n15 = 0;
                        n3 += a + 2;
                        switch (n8) {
                            case 4: {
                                n14 = n2;
                                break;
                            }
                            case 1: {
                                n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                            }
                        }
                        continue;
                    }
                    n13 += 2;
                    n15 += b + 1;
                    continue;
                }
                if ((byArray[n13] & 0x80) != 0) {
                    if (n15 + 8 > n4) {
                        n15 = 0;
                        n3 += 12;
                        switch (n8) {
                            case 4: {
                                n14 = n2;
                                break;
                            }
                            case 1: {
                                n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                            }
                        }
                        continue;
                    }
                    n13 += 2;
                    n15 += 9;
                    continue;
                }
                n10 = ah.a(byArray[n13]);
                if (n10 != -1 && a) {
                    dd2.a(n10);
                    ++n13;
                    continue;
                }
                if (n15 == 0 && byArray[n13] == 32) {
                    ++n13;
                    continue;
                }
                n9 = b >> 2;
                n12 = a.indexOf((char)byArray[n13]);
                if (n12 >= 0 && n12 < j.length) {
                    n9 = j[n12];
                }
                if (n15 + n9 > n4 || byArray[n13] == 59) {
                    n15 = 0;
                    n3 += a + 2;
                    if (byArray[n13] == 59) {
                        ++n13;
                    }
                    switch (n8) {
                        case 4: {
                            n14 = n2;
                            break;
                        }
                        case 1: {
                            n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                        }
                    }
                    continue;
                }
                ++n13;
                n15 += n9;
            }
            n14 += n15;
            while (n13 < byArray.length && n13 < n5 + n7) {
                int n16;
                int n17;
                int n18;
                int n19;
                n10 = n14;
                n9 = n3;
                if ((byArray[n13] & 0xF0) == 240) {
                    if (n15 + b > n4) {
                        n15 = 0;
                        n3 += a + 2;
                        switch (n8) {
                            case 4: {
                                n14 = n2;
                                break;
                            }
                            case 1: {
                                n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                            }
                        }
                        continue;
                    }
                    n12 = byArray[n13++] & 0xF;
                    if ((n12 = (n12 << 8) + (n6 = byArray[n13++] & 0xFF)) < c) {
                        n11 = 0;
                        n19 = 0;
                        n18 = 0;
                        while (n18 < a[n12].length) {
                            n17 = 7;
                            n16 = b;
                            while (n16 > 0) {
                                if (n17 < 0) {
                                    ++n18;
                                    n17 = 7;
                                }
                                if ((a[n12][n18] & 1 << n17) != 0) {
                                    dd2.e(n14 + n19, n3 + n11, n14 + n19, n3 + n11);
                                }
                                ++n19;
                                --n16;
                                --n17;
                            }
                            ++n18;
                            ++n11;
                            n19 = 0;
                        }
                    }
                    n14 += b + 1;
                    n15 += b + 1;
                    continue;
                }
                if ((byArray[n13] & 0x80) != 0) {
                    if (n15 + 8 > n4) {
                        n15 = 0;
                        n3 += 12;
                        switch (n8) {
                            case 4: {
                                n14 = n2;
                                break;
                            }
                            case 1: {
                                n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                            }
                        }
                        continue;
                    }
                    n6 = (byte)byArray[n13++] - -80;
                    n12 = (byte)byArray[n13++] - -95;
                    n11 = n6 * 188 + (n12 << 1);
                    try {
                        n12 = (a[n11] & 0xFF) << 8 | a[n11 + 1] & 0xFF;
                    }
                    catch (Exception exception) {
                        Exception exception2 = exception;
                        exception.printStackTrace();
                        n12 = 20;
                    }
                    n16 = 0;
                    n19 = f[0 + ((n12 & 0x7C00) >> 10)];
                    n18 = f[31 + ((n12 & 0x3E0) >> 5)];
                    n17 = f[62 + (n12 & 0x1F)];
                    if (n17 != 0) {
                        n16 = 1;
                    }
                    n11 = i[n18];
                    n6 = h[n16 * 20 + n19];
                    n16 = g[n16 * 22 + n18];
                    System.arraycopy(c, n16 * 20 * 10 + n19 * 10, byArray2, 0, 10);
                    if (n18 != 0) {
                        n6 = n6 * 22 * 10 + n18 * 10;
                        for (n12 = 0; n12 < 10; ++n12) {
                            int n20 = n12;
                            byArray2[n20] = (byte)(byArray2[n20] | d[n6 + n12]);
                        }
                    }
                    if (n17 != 0) {
                        n6 = n11 * 28 * 10 + n17 * 10;
                        for (n12 = 0; n12 < 10; ++n12) {
                            int n21 = n12;
                            byArray2[n21] = (byte)(byArray2[n21] | e[n6 + n12]);
                        }
                    }
                    for (n6 = 0; n6 < 10; ++n6) {
                        for (n12 = 0; n12 < 8; ++n12) {
                            n11 = byArray2[n6] << n12 & 0x80;
                            if (n11 != 0) {
                                dd2.e(n10, n9, n10, n9);
                            }
                            ++n10;
                        }
                        n10 = n14;
                        ++n9;
                    }
                    n14 += 9;
                    n15 += 9;
                    continue;
                }
                n12 = ah.a(byArray[n13]);
                if (n12 != -1 && a) {
                    dd2.a(n12);
                    ++n13;
                    continue;
                }
                if (n15 == 0 && byArray[n13] == 32) {
                    ++n13;
                    continue;
                }
                n6 = b >> 2;
                n12 = a.indexOf((char)byArray[n13]);
                if (n12 >= 0 && n12 < j.length) {
                    n6 = j[n12];
                }
                if (n15 + n6 > n4 || byArray[n13] == 59) {
                    n15 = 0;
                    n3 += a + 2;
                    if (byArray[n13] == 59) {
                        ++n13;
                    }
                    switch (n8) {
                        case 4: {
                            n14 = n2;
                            break;
                        }
                        case 1: {
                            n14 = n2 - (ah.b(byArray, n13, n4) >> 1);
                        }
                    }
                    continue;
                }
                if (n12 >= 0 && n12 < e) {
                    n11 = 0;
                    n19 = 0;
                    n18 = 0;
                    while (n18 < a[n12].length) {
                        n17 = 7 - k[n12];
                        n16 = j[n12];
                        while (n16 > 0) {
                            if (n17 < 0) {
                                ++n18;
                                n17 = 7;
                            }
                            if ((a[n12][n18] & 1 << n17) != 0) {
                                dd2.e(n14 + n19, n3 + n11, n14 + n19, n3 + n11);
                            }
                            ++n19;
                            --n16;
                            --n17;
                        }
                        n18 += n18 + 1 & 1;
                        ++n18;
                        ++n11;
                        n19 = 0;
                    }
                }
                n14 += n6;
                n15 += n6;
                ++n13;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception3 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static final int a(byte[] byArray, int n2, int n3, int n4) {
        int n5 = n2;
        int n6 = 0;
        int n7 = 0;
        while (n6 < n4 && n2 < byArray.length) {
            if (byArray[n2] == 32 && n7 == 0) {
                ++n2;
                continue;
            }
            if ((byArray[n2] & 0xF0) == 240) {
                if (n7 + b > n3) {
                    ++n6;
                    n7 = 0;
                    continue;
                }
                n7 += b + 1;
                n2 += 2;
                continue;
            }
            if ((byArray[n2] & 0x80) != 0) {
                if (n7 + 8 > n3) {
                    ++n6;
                    n7 = 0;
                    continue;
                }
                n7 += 9;
                n2 += 2;
                continue;
            }
            if (ah.a(byArray[n2])) {
                if (byArray[n2] == 59) {
                    ++n6;
                    n7 = 0;
                }
                ++n2;
                continue;
            }
            int n8 = b >> 2;
            int n9 = a.indexOf((char)byArray[n2]);
            if (n9 >= 0 && n9 < j.length) {
                n8 = j[n9];
            }
            if (n7 + n8 > n3) {
                ++n6;
                n7 = 0;
                continue;
            }
            n7 += n8;
            ++n2;
        }
        return n2 - n5;
    }

    public static final int a(byte[] byArray, int n2, int n3) {
        n3 = n2 + n3;
        boolean bl2 = false;
        while (n3 < byArray.length) {
            if (byArray[n3] == 32 || ah.a(byArray[n3])) {
                ++n3;
                continue;
            }
            if ((byArray[n3] & 0x80) != 0) {
                if (bl2) {
                    return n3 + 2 - n2;
                }
                bl2 = true;
                n3 += 2;
                continue;
            }
            if (bl2) {
                return n3 + 1 - n2;
            }
            bl2 = true;
            ++n3;
        }
        return byArray.length - n2;
    }

    public static final int a(byte[] byArray, int n2) {
        int n3 = 0;
        int n4 = ah.a(byArray, 0, n2, 0);
        while (n4 < byArray.length) {
            n4 = ah.a(byArray, 0, n2, ++n3);
        }
        return n3;
    }

    public static final int a(byte[] byArray) {
        return ah.b(byArray, 0, 0);
    }

    public static final int b(byte[] byArray, int n2, int n3) {
        int n4 = 1;
        while (n2 < byArray.length) {
            int n5 = n4;
            if ((byArray[n2] & 0xF0) == 240) {
                n4 += b + 1;
                n2 += 2;
            } else if ((byArray[n2] & 0x80) != 0) {
                n4 += 9;
                n2 += 2;
            } else {
                if (byArray[n2] == 59) break;
                if (ah.a(byArray[n2])) {
                    ++n2;
                } else {
                    int n6 = b >> 2;
                    int n7 = a.indexOf((char)byArray[n2]);
                    if (n7 >= 0 && n7 < j.length) {
                        n6 = j[n7];
                    }
                    n4 += n6;
                    ++n2;
                }
            }
            if (n3 <= 0 || n4 <= n3) continue;
            return n5;
        }
        if (n4 == 1) {
            return 0;
        }
        return n4;
    }

    private static final boolean a(byte by2) {
        if (by2 == 59) {
            return true;
        }
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (by2 != b[i2]) continue;
            return true;
        }
        return false;
    }

    private static final int a(byte by2) {
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (by2 != b[i2]) continue;
            return a[i2];
        }
        return -1;
    }

    public static final void a() {
        int n2;
        Object object;
        if (b) {
            return;
        }
        try {
            object = new DataInputStream("".getClass().getResourceAsStream("/dotFontSmall.dat"));
            e = ((DataInputStream)object).readInt();
            j = new byte[e];
            k = new byte[e];
            a = ((DataInputStream)object).readUTF();
            c = a.length();
            a = a.substring(0, e);
            n2 = ((DataInputStream)object).readInt() - 2;
            b = ((DataInputStream)object).readByte();
            a = ((DataInputStream)object).readByte();
            b = new int[b * a];
            d = (b >> 3) + ((b & 7) == 0 ? 0 : 1);
            int n3 = a * d;
            if (n3 * c != n2) {
                System.out.println("************************************\n");
                System.out.println("       DOT FONT LOAD ERROR!!!");
                System.out.println("\n************************************");
            } else {
                a = new byte[c][n3];
                for (n2 = 0; n2 < c; ++n2) {
                    ((DataInputStream)object).read(a[n2]);
                }
                for (n2 = 0; n2 < e; ++n2) {
                    int n4;
                    int n5;
                    int n6;
                    int n7 = 0;
                    for (n3 = 0; n3 < a[n2].length; ++n3) {
                        n6 = 7;
                        n5 = b;
                        while (n5 > 0) {
                            if (n6 < 0) {
                                ++n3;
                                n6 = 7;
                            }
                            ah.b[n7] = (a[n2][n3] & 1 << n6) != 0 ? 1 : 0;
                            ++n7;
                            --n5;
                            --n6;
                        }
                    }
                    n7 = 0;
                    n3 = b - 1;
                    for (n6 = 0; n6 < b; ++n6) {
                        n5 = 0;
                        for (n4 = 0; n4 < b.length; n4 += b) {
                            if (b[n6 + n4] != 1) continue;
                            n5 = 1;
                            break;
                        }
                        if (n5 == 0) continue;
                        n7 = n6;
                        break;
                    }
                    for (n6 = b - 1; n6 >= 0; --n6) {
                        n5 = 0;
                        for (n4 = 0; n4 < b.length; n4 += b) {
                            if (b[n6 + n4] != 1) continue;
                            n5 = 1;
                            break;
                        }
                        if (n5 == 0) continue;
                        n3 = n6;
                        break;
                    }
                    ah.k[n2] = (byte)n7;
                    ah.j[n2] = (byte)(n3 - n7 + 2);
                    if (k[n2] + j[n2] > b) {
                        ah.j[n2] = (byte)(b - k[n2]);
                    }
                    if (a.substring(n2, n2 + 1).equals(".")) {
                        int n8 = n2;
                        k[n8] = (byte)(k[n8] - 1);
                        int n9 = n2;
                        j[n9] = (byte)(j[n9] + 3);
                        continue;
                    }
                    if (!a.substring(n2, n2 + 1).equals(" ")) continue;
                    ah.k[n2] = 0;
                    ah.j[n2] = 6;
                }
            }
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        a = rpg.e.a("/ftd/table");
        object = rpg.e.a("/ftd/kor");
        c = new byte[1600];
        d = new byte[880];
        e = new byte[1120];
        System.arraycopy(object, 0, c, 0, c.length);
        n2 = 0 + c.length;
        System.arraycopy(object, n2, d, 0, d.length);
        System.arraycopy(object, n2 += d.length, e, 0, e.length);
        rpg.e.a("/ftd/eng7");
        rpg.e.a("/ftd/eng5");
        try {
            object = new ByteArrayInputStream(rpg.e.a("/ftd/etc"));
            ((InputStream)object).read(f);
            ((InputStream)object).read(g);
            ((InputStream)object).read(h);
            ((InputStream)object).read(i);
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        b = true;
    }

    static {
        b = new byte[]{38, 124, 36, 123, 125, 94, 92};
        a = new int[]{0xFFFFFF, 0xFFFF00, 1630207, 0xFF9F3F, 14597755, 65280, 0x7F7F7F};
        f = new byte[93];
        g = new byte[44];
        h = new byte[40];
        i = new byte[22];
        e = 0;
    }
}

