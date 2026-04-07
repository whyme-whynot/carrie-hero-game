/*
 * Decompiled with CFR 0.152.
 */
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ap {
    private static final String[] a = new String[]{"IHDR", "cHRM", "gAMA", "iCCP", "sBIT", "sRGB", "tEXt", "zTXt", "iTXt", "pHYs", "sPLT", "tIME", "PLTE", "tRNS", "hIST", "bKGD", "IDAT", "IEND"};
    private static final byte[] a = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] b = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private String a;
    private boolean a;
    private boolean b;
    private int a;
    private int[] a;
    private byte[] c;
    private Object[] a;
    private char[] a;
    private int b;
    private int c;
    private boolean c = true;
    private static final int[] b = new int[256];
    private int d = -1;
    private int e = 1;

    public ap(String string) {
        this.a(string);
    }

    private void a(String object) {
        int n2;
        this.a = null;
        this.c = null;
        this.a = null;
        this.a = null;
        this.a = object;
        object = rpg.e.a(this.a.concat(".mpm"));
        this.c = ap.a((byte[])object, 0);
        int n3 = 0 + (2 + this.c.length);
        ap ap2 = this;
        int n4 = ap.a(ap2.c, 0);
        ap2.a = (n4 >> 27) % 2 == 1;
        ap2.b = (n4 >> 26) % 2 == 1;
        n4 = ap2.a();
        ap2.a = 0;
        for (n2 = 0; n2 < n4; ++n2) {
            if (ap2.a >= ap.a(ap2.c, 8 + n2 * 8) + '\u0001') continue;
            ap2.a = ap.a(ap2.c, 8 + n2 * 8) + '\u0001';
        }
        ap2.a = new int[ap2.a];
        for (n2 = 0; n2 < n4; ++n2) {
            char c2 = ap.a(ap2.c, 8 + n2 * 8);
            ap2.a[c2] = ap2.a[c2] + 1;
        }
        ap2.a = new Object[ap2.a];
        ap2.a = new char[n4];
        for (n2 = 0; n2 < n4; ++n2) {
            ap2.a[n2] = ap.a(ap2.c, 8 + n2 * 8 + 6);
        }
        ap2.b = ap.b(ap2.c, 12);
        ap2.c = ap.b(ap2.c, 13);
        for (int i2 = 0; i2 < this.a; ++i2) {
            byte[] byArray = ap.a((byte[])object, n3);
            this.a[i2] = byArray;
            n3 += 2 + byArray.length;
        }
    }

    private static byte[] a(byte[] byArray, int n2) {
        short s2 = (short)((byArray[n2] & 0xFF) << 8 | byArray[n2 + 1] & 0xFF);
        byte[] byArray2 = new byte[s2];
        System.arraycopy(byArray, n2 + 2, byArray2, 0, s2);
        return byArray2;
    }

    public final int a() {
        return ap.a(this.c, 4);
    }

    public final cw a(int n2) {
        byte[] byArray = this.b(n2);
        return cw.a(byArray, 0, byArray.length);
    }

    public final cw[] a() {
        boolean bl2 = true;
        ap ap2 = this;
        this.c = true;
        int n2 = this.a();
        cw[] cwArray = new cw[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            cwArray[i2] = this.a(i2);
        }
        return cwArray;
    }

    public final void a(cw[] cwArray, int n2) {
        n2 = 1;
        ap ap2 = this;
        this.c = true;
        int n3 = this.a();
        for (int i2 = 0; i2 < n3; ++i2) {
            cwArray[i2 + 0] = this.a(i2);
        }
    }

    public final cw b(int n2) {
        byte[] byArray;
        block7: {
            int n3;
            int n4;
            if (!this.b) {
                return this.a(n2);
            }
            byArray = this.b(n2);
            int n5 = ap.a(byArray, 16, 8, byArray.length);
            int n6 = ap.a(byArray, 0, 8, byArray.length);
            int n7 = ap.a(byArray, n6 + 8);
            int n8 = ap.a(byArray, n6 + 12);
            n6 = byArray[n6 + 16];
            int n9 = n5;
            int n10 = n6;
            int n11 = n8;
            n5 = n7;
            n6 = n9;
            byte[] byArray2 = byArray;
            ap ap2 = this;
            int n12 = 8 / n10;
            int n13 = (n5 - 1) / n12 + 1;
            int n14 = 255 >> 8 - n10;
            int n15 = n6 + 15;
            int n16 = (n13 + 1) * n11;
            int n17 = n5 / 2;
            int n18 = n15 + n16;
            int n19 = n18 + 4;
            n6 += 4;
            for (n4 = 0; n4 < n11; ++n4) {
                if (byArray2[n15 + (n13 + 1) * n4] == 0) {
                    continue;
                }
                break block7;
            }
            for (int i2 = 0; i2 < n11; ++i2) {
                n4 = n15 + (n13 + 1) * i2 + 1;
                for (int i3 = 0; i3 < n17; ++i3) {
                    n3 = n5 - 1 - i3;
                    int n20 = n4 + i3 / n12;
                    int n21 = n4 + n3 / n12;
                    int n22 = i3 % n12;
                    n3 %= n12;
                    n22 = (byte)((n12 - n22 - 1) * n10);
                    n3 = (byte)((n12 - n3 - 1) * n10);
                    byte by2 = (byte)(byArray2[n20] >> n22 & n14);
                    byte by3 = (byte)(byArray2[n21] >> n3 & n14);
                    byArray2[n20] = (byte)(byArray2[n20] & ~(n14 << n22) | by3 << n22);
                    byArray2[n21] = (byte)(byArray2[n21] & ~(n14 << n3) | by2 << n3);
                }
            }
            ap ap3 = ap2;
            ap2.e = 1;
            n12 = n16;
            n10 = n15;
            byte[] byArray3 = byArray2;
            ap3 = ap2;
            n13 = ap3.e & 0xFFFF;
            n14 = ap3.e >> 16 & 0xFFFF;
            while (n12 > 0) {
                n15 = n12 < 5552 ? n12 : 5552;
                n12 -= n15;
                while (n15-- > 0) {
                    n14 += (n13 += byArray3[n10++] & 0xFF);
                }
                n13 %= 65521;
                n14 %= 65521;
            }
            ap3.e = n14 << 16 | n13;
            ap3 = ap2;
            long l2 = ap3.e;
            System.arraycopy(ap.c((int)l2), 0, byArray2, n18, 4);
            ap3 = ap2;
            ap2.d = -1;
            ap2.a(byArray2, n6, n16 + 15);
            ap3 = ap2;
            n3 = ~ap3.d;
            System.arraycopy(ap.c(n3), 0, byArray2, n19, 4);
        }
        return cw.a(byArray, 0, byArray.length);
    }

    public final void a(int n2, int n3) {
        if (!this.a) {
            return;
        }
        int n4 = n3;
        int n5 = n2;
        n2 = 4;
        int n6 = this.b;
        byte[] byArray = this.c;
        ap ap2 = this;
        int n7 = ap.a(byArray, n6);
        int n8 = n6 + 8;
        int n9 = n8 + n7;
        int n10 = n5 >> 16;
        byte by2 = (byte)(n5 >> 8);
        n5 = (byte)n5;
        byte by3 = (byte)(n4 >> 16);
        byte by4 = (byte)(n4 >> 8);
        n4 = (byte)n4;
        for (int i2 = 0; i2 < n7 / 3; ++i2) {
            if (byArray[n8 + i2 * 3] != n10 || byArray[n8 + i2 * 3 + 1] != by2 || byArray[n8 + i2 * 3 + 2] != n5) continue;
            byArray[n8 + i2 * 3] = by3;
            byArray[n8 + i2 * 3 + 1] = by4;
            byArray[n8 + i2 * 3 + 2] = n4;
        }
        ap ap3 = ap2;
        ap2.d = -1;
        ap2.a(byArray, n6 + 4, n7 + 4);
        ap3 = ap2;
        n10 = ~ap3.d;
        System.arraycopy(ap.c(n10), 0, byArray, n9, 4);
    }

    private byte[] a(int n2) {
        n2 = ap.a(this.c, 8 + n2 * 8);
        if (this.c && this.a[n2] == null) {
            ap ap2 = this;
            for (int i2 = 0; i2 < ap2.a; ++i2) {
                ap2.a[i2] = null;
            }
            this.a[n2] = rpg.e.a(this.a.concat("_").concat(String.valueOf(n2)).concat(".mpd"));
        }
        return (byte[])this.a[n2];
    }

    private byte[] b(int n2) {
        if (this.a) {
            byte[] byArray = this.a(n2);
            int n3 = ap.a(this.c, 8 + (n2 << 3) + 2);
            int n4 = this.a(n2);
            int n5 = 8 + (this.c.length - ((ap.a(this.c, 4) << 3) + 8));
            n5 += n4;
            byte[] byArray2 = new byte[n5 += 12];
            System.arraycopy(a, 0, byArray2, 0, 8);
            int n6 = ap.a(byArray, 0, n3, n4);
            if (n6 == -1) {
                return null;
            }
            int n7 = ap.a(byArray, n6) + 12;
            System.arraycopy(byArray, n6, byArray2, 8, n7);
            int n8 = n7 + 8;
            block3: for (int i2 = 0; i2 < 18; ++i2) {
                if (!this.a(n2, i2)) continue;
                switch (i2) {
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 9: 
                    case 10: {
                        n6 = ap.a(byArray, i2, n3, n4);
                        if (n6 == -1) continue block3;
                        n7 = ap.a(byArray, n6) + 12;
                        System.arraycopy(byArray, n6, byArray2, n8, n7);
                        n8 += n7;
                    }
                }
            }
            n6 = this.b;
            n7 = ap.a(this.c, n6) + 12;
            System.arraycopy(this.c, n6, byArray2, n8, n7);
            n8 += n7;
            n6 = this.c;
            if (n6 != -1) {
                n7 = ap.a(this.c, n6) + 12;
                System.arraycopy(this.c, n6, byArray2, n8, n7);
                n8 += n7;
            }
            if (this.a(n2, 14) && (n6 = ap.a(byArray, 14, n3, n4)) != -1) {
                n7 = ap.a(byArray, n6) + 12;
                System.arraycopy(byArray, n6, byArray2, n8, n7);
                n8 += n7;
            }
            if (this.a(n2, 15) && (n6 = ap.a(byArray, 15, n3, n4)) != -1) {
                n7 = ap.a(byArray, n6) + 12;
                System.arraycopy(byArray, n6, byArray2, n8, n7);
                n8 += n7;
            }
            n6 = ap.a(byArray, 16, n3, n4);
            n7 = ap.a(byArray, n6) + 12;
            System.arraycopy(byArray, n6, byArray2, n8, n7);
            System.arraycopy(b, 0, byArray2, n8 += n7, 12);
            return byArray2;
        }
        byte[] byArray = this.a(n2);
        int n9 = ap.a(this.c, 8 + (n2 << 3) + 2);
        int n10 = this.a(n2);
        int n11 = n10 + 8;
        byte[] byArray3 = new byte[n11 += 12];
        System.arraycopy(a, 0, byArray3, 0, 8);
        System.arraycopy(byArray, n9, byArray3, 8, n10);
        int n12 = n10 + 8;
        System.arraycopy(b, 0, byArray3, n12, 12);
        return byArray3;
    }

    private int a(int n2) {
        byte[] byArray = this.a(n2);
        int n3 = ap.a(this.c, 8 + (n2 << 3) + 2);
        n2 = n2 == this.a() - 1 || ap.a(this.c, 8 + (n2 << 3)) != ap.a(this.c, 8 + (n2 + 1 << 3)) ? byArray.length : ap.a(this.c, 8 + (n2 + 1 << 3) + 2);
        return n2 - n3;
    }

    private static int a(byte[] byArray, int n2, int n3, int n4) {
        String string = a[n2];
        n4 = n4 == -1 ? byArray.length : n3 + n4;
        while (n3 < n4) {
            if (byArray[n3 + 4] == string.charAt(0) && byArray[n3 + 5] == string.charAt(1) && byArray[n3 + 6] == string.charAt(2) && byArray[n3 + 7] == string.charAt(3)) {
                return n3;
            }
            n3 += ap.a(byArray, n3) + 12;
        }
        return -1;
    }

    private static int a(byte[] byArray, int n2) {
        if (byArray.length - 4 < n2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int n3 = 0 + ((byArray[n2] & 0xFF) << 24);
        n3 += (byArray[n2 + 1] & 0xFF) << 16;
        n3 += (byArray[n2 + 2] & 0xFF) << 8;
        return n3 += byArray[n2 + 3] & 0xFF;
    }

    private static char a(byte[] byArray, int n2) {
        if (byArray.length - 2 < n2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        char c2 = (char)(0 + ((byArray[n2] & 0xFF) << 8));
        c2 = (char)(c2 + (byArray[n2 + 1] & 0xFF));
        return c2;
    }

    private boolean a(int n2, int n3) {
        n2 = this.a[n2];
        if (n3 <= 0 || n3 > 16) {
            return false;
        }
        return (n2 >> n3 - 1 & 1) == 1;
    }

    private static int b(byte[] byArray, int n2) {
        String string = a[n2];
        int n3 = byArray.length;
        for (int i2 = 0; i2 < n3 - 3; ++i2) {
            if (byArray[i2] != string.charAt(0) || byArray[i2 + 1] != string.charAt(1) || byArray[i2 + 2] != string.charAt(2) || byArray[i2 + 3] != string.charAt(3)) continue;
            return i2 - 4;
        }
        return -1;
    }

    private static byte[] c(int n2) {
        byte[] byArray = new byte[4];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(n2 >>> 24);
        byArray2[1] = (byte)(n2 >> 16);
        byArray2[2] = (byte)(n2 >> 8);
        byArray2[3] = (byte)n2;
        return byArray2;
    }

    private void a(byte[] byArray, int n2, int n3) {
        for (int i2 = n2; i2 < n3 + n2; ++i2) {
            this.d = this.d >>> 8 & 0xFFFFFF ^ b[(this.d ^ byArray[i2]) & 0xFF];
        }
    }

    static {
        for (int n2 = 0; n2 < 256; n2 = (int)((short)(n2 + 1))) {
            int n3 = n2;
            for (int n4 = 1; n4 < 9; n4 = (int)((byte)(n4 + 1))) {
                n3 = (n3 & 1) == 1 ? n3 >>> 1 ^ 0xEDB88320 : n3 >>> 1;
            }
            ap.b[n2] = n3;
        }
    }
}

