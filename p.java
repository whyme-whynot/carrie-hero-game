/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import rpg.d;
import rpg.e;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class p
implements d {
    private static final byte[] b = new byte[]{6, 0, 0, 0, 21, 0, 21, 0, 23, 0};
    private byte[] c;
    private byte[] d;
    private boolean[] a;
    public byte[] a;
    private byte a;
    private byte b = 0;
    private byte c;
    private byte[] ab;
    private byte[] ac;
    private ek a;
    private boolean a = false;
    private final byte[] ad = new byte[]{12, 12, 4, 2};
    private byte d;
    private byte e;

    public p(ek ek2) {
        this.a = ek2;
    }

    final void a() {
        this.c = new byte[10];
        this.d = new byte[10];
        for (int i2 = 4; i2 < 10; ++i2) {
            this.d[i2] = -1;
            this.c[i2] = -1;
        }
        this.g();
        this.a(false);
        this.a = false;
    }

    private void g() {
        this.a = new byte[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            this.a[i2] = -1;
        }
    }

    public final void a(boolean bl2) {
        this.h();
        if (bl2) {
            p p2 = this;
            if (p2.a) {
                int n2 = ed.b[2];
                byte by2 = ed.b[3];
                for (int i2 = 0; i2 < 10; ++i2) {
                    if (i2 == n2 || i2 == by2 || rpg.e.a[i2] == null) continue;
                    rpg.e.a[i2] = null;
                }
                p2.a = false;
            }
        }
    }

    final void b() {
        if (this.b == 0) {
            return;
        }
        byte by2 = this.c = (byte)(this.c + 1);
        p p2 = this;
        switch (p2.a) {
            case 0: {
                byte by3 = by2;
                p p3 = p2;
                switch (by3) {
                    case 0: {
                        g.a(1);
                        break;
                    }
                    case 1: {
                        int n2;
                        p3.a.f();
                        cq cq2 = p3.a.a();
                        if (cq2 != null) {
                            n2 = p3.e((byte)0);
                            cq2.a(n2, ((ar)p3.a).c);
                            cq2.a(new dj(30, 0, 1));
                        }
                    }
                    case 3: 
                    case 5: {
                        int n2 = 2 - by3 / 2 + 1;
                        ed.a.c(n2, 1);
                    }
                }
                break;
            }
            case 1: {
                if (by2 != 0) break;
                p.a((byte)31, (byte)1, 1);
                break;
            }
            case 2: {
                if (by2 != 0) break;
                p.a((byte)33, (byte)2, 1);
                break;
            }
            case 3: {
                if (by2 != 0) break;
                int n3 = p2.b((byte)3, p2.a.f((byte)0)) + p2.c((byte)3);
                p2.a.c(n3);
                p2.a.a(new dj(35, 3, 1));
                break;
            }
            case 4: {
                byte by4 = by2;
                p p4 = p2;
                switch (by4) {
                    case 3: 
                    case 7: 
                    case 11: 
                    case 15: {
                        g.a(1);
                        break;
                    }
                    default: {
                        g.b(0);
                    }
                }
                int n4 = 0;
                switch (by4) {
                    case 1: {
                        n4 = -5;
                        break;
                    }
                    case 5: 
                    case 8: 
                    case 10: 
                    case 13: {
                        n4 = 4;
                        break;
                    }
                    case 9: 
                    case 12: 
                    case 14: 
                    case 17: 
                    case 19: {
                        n4 = 6;
                        break;
                    }
                    case 20: {
                        n4 = 3;
                    }
                }
                if (n4 != 0) {
                    ed.a.c(n4, n4 < 0 ? 2 : 1);
                }
                switch (by4) {
                    case 0: {
                        p4.a((byte)36, (byte)4, 1, false);
                        break;
                    }
                    case 1: 
                    case 4: 
                    case 6: 
                    case 8: 
                    case 10: 
                    case 12: 
                    case 14: 
                    case 16: {
                        int n5 = p4.e((byte)4);
                        p4.d(n5);
                    }
                }
                break;
            }
            case 5: {
                if (by2 != 0) break;
                p2.a.f = p2.c((byte)5);
                p.a((byte)38, (byte)5, -1);
                p.a((byte)37, (byte)5, -1);
                break;
            }
            case 6: {
                byte by5;
                byte by6 = by2;
                p p5 = p2;
                switch (by6) {
                    case 0: {
                        p5.a((byte)40, (byte)6, 1, true);
                        break;
                    }
                    case 5: 
                    case 9: {
                        ed.a.c(2, 2);
                        break;
                    }
                    case 12: {
                        ed.a.a(new en(true, 0xFFFF57, p5.ad, p5.d << 4, p5.e << 4));
                        break;
                    }
                    case 14: {
                        g.a(1);
                        break;
                    }
                    case 15: 
                    case 16: {
                        g.b(0);
                    }
                    case 17: 
                    case 18: {
                        ed.a.c(3 * (19 - by6), 2);
                    }
                }
                if (by6 != 5 && by6 != 9 && by6 != 15) break;
                byte by7 = by5 = p5.e((byte)6);
                p p6 = p5;
                for (by5 = 1; by5 <= 8; by5 = (byte)(by5 + 1)) {
                    cq cq3 = p6.a(by5);
                    if (cq3 == null) continue;
                    cq3.a((int)by7, by5);
                    cq3.c(60);
                }
                break;
            }
            case 7: {
                if (by2 != 0) break;
                byte by8 = 7;
                p p7 = p2;
                p2.a.c = p7.b(by8, 1) + p2.c((byte)7);
                p.a((byte)41, (byte)7, -1);
                p.a((byte)42, (byte)7, -1);
                break;
            }
            case 8: {
                byte by9 = by2;
                p p8 = p2;
                switch (by9) {
                    case 0: {
                        p8.a((byte)43, (byte)8, 1, true);
                        break;
                    }
                    case 3: {
                        p8.a.k(30);
                        g.a(1);
                        break;
                    }
                    case 23: {
                        ed.a.c(1, 2);
                        break;
                    }
                    default: {
                        if (by9 <= 4 || by9 >= 22 || by9 % 2 != 1) break;
                        ed.a.c(3, 2);
                    }
                }
                if (by9 < 5 || by9 > 21) break;
                int n6 = p8.e((byte)8);
                p8.d(n6);
                break;
            }
            case 9: {
                if (by2 != 0) break;
                int n7 = p2.c((byte)9);
                p2.a.a = true;
                p.a((byte)44, (byte)9, n7);
            }
        }
        if (by2 >= b[p2.a]) {
            p2.h();
        }
    }

    private void h() {
        this.b = 0;
        this.c = (byte)-1;
        this.a = (byte)-1;
    }

    public final byte a(byte by2) {
        return this.c[by2];
    }

    public final byte b(byte by2) {
        return this.d[by2];
    }

    public final boolean a(byte by2) {
        byte by3 = by2;
        this.c[by3] = (byte)(this.c[by3] + 1);
        return p.a(this.c);
    }

    public final boolean b(byte by2) {
        byte by3 = by2;
        this.d[by3] = (byte)(this.d[by3] + 1);
        return p.a(this.d);
    }

    public final boolean c(byte by2) {
        return this.a[by2];
    }

    public final void a(int n2, byte by2) {
        for (int i2 = 0; i2 < 2; ++i2) {
            if (this.a[i2] != by2) continue;
            this.a[i2] = -1;
        }
        this.a(n2);
        this.a[n2] = by2;
        this.a[by2] = true;
    }

    public final void a(int n2) {
        byte by2 = this.a[n2];
        if (by2 >= 0) {
            this.a[by2] = false;
        }
        this.a[n2] = -1;
    }

    public final void c() {
        int n2;
        this.a = new boolean[10];
        for (n2 = 0; n2 < 10; ++n2) {
            this.a[n2] = false;
        }
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.a[n2] < 0) continue;
            this.a[this.a[n2]] = true;
        }
    }

    private static boolean a(byte[] byArray) {
        int n2;
        if (byArray[4] >= 0) {
            return false;
        }
        int n3 = 0;
        for (n2 = 0; n2 < 4; ++n2) {
            n3 += byArray[n2];
        }
        if (n3 >= 6) {
            for (n2 = 4; n2 < 10; ++n2) {
                if (byArray[n2] >= 0) continue;
                byArray[n2] = 0;
            }
            return true;
        }
        return false;
    }

    public final void b(int n2) {
        if ((n2 = ed.b[n2]) < 0) {
            return;
        }
        if (rpg.e.a[n2] != null) {
            return;
        }
        p.a((byte)n2);
        this.a = true;
    }

    public final void d() {
        p.a((byte)10);
    }

    private int e(byte by2) {
        byte by3 = by2;
        p p2 = this;
        by2 = (byte)(p2.b(by3, 1) + this.c(by2));
        return this.a.c((int)by2);
    }

    public final boolean a(cq cq2) {
        byte by2 = 5;
        p p2 = this;
        int n2 = p2.b(by2, 1);
        if (rpg.g.a(1, 100) > n2) {
            if (cq2 instanceof ak) {
                cq2.a(new ae(-3));
                return false;
            }
            cq2.a(new dj(39, 5, 1));
            return true;
        }
        return false;
    }

    public static void c(int n2) {
        switch (n2) {
            case 7: {
                g.a(1);
                return;
            }
            case 8: {
                g.b(0);
                return;
            }
            case 9: {
                ed.a.c(2, 2);
            }
        }
    }

    public final int a(int n2) {
        return this.b((byte)9, n2);
    }

    public final boolean a() {
        byte by2 = 9;
        p p2 = this;
        return rpg.g.a(1, 100) < p2.a(by2, 1);
    }

    private static void a(byte by2, byte by3, int n2) {
        ed.a.a(by2, by3, n2);
    }

    public final int a(byte by2) {
        return this.a(by2, 1);
    }

    public final int a(byte by2, int n2) {
        byte by3 = by2;
        p p2 = this;
        if (!p2.a[by3]) {
            return 0;
        }
        int n3 = by2 * 3;
        by3 = by2;
        p2 = this;
        int n4 = this.ac[n3] + this.ac[n3 + 1] * p2.d[by3];
        by2 = (byte)n4;
        return n4 * n2 / this.ac[n3 + 2];
    }

    private int b(byte by2, int n2) {
        int n3 = by2 * 8;
        return n2 * (this.ab[n3] + this.ab[n3 + 1] * this.c[by2]) / this.ab[n3 + 2];
    }

    public final int b(byte by2) {
        return this.b(by2, 1);
    }

    public final int c(byte by2) {
        by2 = (byte)(by2 << 3);
        byte by3 = this.ab[by2 + 3];
        by2 = this.ab[by2 + 7];
        return ed.a.a((byte)3) / by3 + by2;
    }

    public final int d(byte by2) {
        short s2 = rpg.g.b(this.ab, (by2 << 3) + 5);
        by2 = (byte)s2;
        return s2;
    }

    public final boolean d(byte n2) {
        if (n2 < 0) {
            return false;
        }
        if (this.b != 0) {
            return false;
        }
        if (this.a != -1) {
            return false;
        }
        int n3 = n2;
        p p2 = this;
        n3 = p2.ab[(n3 << 3) + 4];
        n3 -= p2.a((byte)8, n3);
        int n4 = n3;
        if (n3 > ed.a.c()) {
            this.a.k((byte)1);
            return false;
        }
        this.a = (byte)n2;
        ed.a.i(-n4);
        ed.b((byte)n2, false);
        n3 = n2;
        p p3 = this;
        switch (n3) {
            case 1: {
                n2 = 7;
                break;
            }
            case 2: {
                n2 = 6;
                break;
            }
            case 5: {
                n2 = 1;
                break;
            }
            case 9: {
                n2 = 8;
                break;
            }
            default: {
                p3.a.a((byte)10);
                ((ar)p3.a).d = 0;
                return true;
            }
        }
        n3 = p3.c((byte)n3) * n2;
        p3.a.o(n3);
        p3.a.n();
        return false;
    }

    public final void e() {
        this.c = (byte)-1;
        this.b = 1;
    }

    private void d(int n2) {
        this.b((byte)1, (byte)12, n2);
        this.b((byte)17, (byte)24, n2);
    }

    private void b(byte by2, byte by3, int n2) {
        for (byte by4 = by2; by4 <= by3; by4 = (byte)(by4 + 1)) {
            cq cq2 = this.a(by4);
            if (cq2 == null) continue;
            cq2.b(n2);
        }
    }

    private cq a(byte by2) {
        er er2 = er.a(this.d, this.e, by2, (byte)0, (byte)0);
        if (er2 != null && er2 instanceof cq && !(er2 instanceof h)) {
            return (cq)er2;
        }
        return null;
    }

    private void a(byte by2, byte by3, int n2, boolean bl2) {
        p p2 = this;
        this.d = p2.a.s;
        p2.e = p2.a.t;
        ed.a.a(new ei(by2, by3, 1, ((er)this.a).h, ((er)this.a).i, bl2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final byte[] a() {
        byte[] byArray;
        ByteArrayOutputStream byteArrayOutputStream = null;
        FilterOutputStream filterOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            filterOutputStream = new DataOutputStream(byteArrayOutputStream);
            ((OutputStream)filterOutputStream).write(this.c);
            ((OutputStream)filterOutputStream).write(this.d);
            ((OutputStream)filterOutputStream).write(this.a);
            byArray = byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            try {
                if (filterOutputStream != null) {
                    filterOutputStream.close();
                }
                if (byteArrayOutputStream == null) return null;
                byteArrayOutputStream.close();
                return null;
            }
            catch (IOException iOException2) {
                return null;
            }
        }
        catch (Throwable throwable) {
            try {
                if (filterOutputStream != null) {
                    filterOutputStream.close();
                }
                if (byteArrayOutputStream == null) throw throwable;
                byteArrayOutputStream.close();
                throw throwable;
            }
            catch (IOException iOException) {}
            throw throwable;
        }
        try {
            filterOutputStream.close();
            byteArrayOutputStream.close();
            return byArray;
        }
        catch (IOException iOException) {}
        return byArray;
    }

    private void i() {
        byte by2;
        int n2 = 0;
        for (by2 = 0; by2 < this.c.length; ++by2) {
            if (this.c[by2] <= 0) continue;
            n2 += this.c[by2];
            this.c[by2] = 0;
        }
        for (by2 = 0; by2 < this.d.length; ++by2) {
            if (this.d[by2] <= 0) continue;
            n2 += this.d[by2];
            this.d[by2] = 0;
        }
        ed.a.b = (short)(ed.a.b + n2);
        this.g();
        for (by2 = 0; by2 < 2; by2 = (byte)(by2 + 1)) {
            ed.a(by2, false);
        }
    }

    /*
     * Loose catch block
     */
    public final void a(byte[] object) {
        FilterInputStream filterInputStream;
        ByteArrayInputStream byteArrayInputStream;
        block14: {
            byteArrayInputStream = null;
            filterInputStream = null;
            byteArrayInputStream = new ByteArrayInputStream((byte[])object);
            filterInputStream = new DataInputStream(byteArrayInputStream);
            ((DataInputStream)filterInputStream).read(this.c);
            ((DataInputStream)filterInputStream).read(this.d);
            ((DataInputStream)filterInputStream).read(this.a);
            if (!ed.a((byte)4)) break block14;
            this.i();
        }
        try {
            filterInputStream.close();
            byteArrayInputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
        catch (IOException iOException) {
            try {
                object = iOException;
                iOException.printStackTrace();
            }
            catch (Throwable throwable) {
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    }
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                }
                catch (IOException iOException2) {}
                throw throwable;
            }
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                return;
            }
            catch (IOException iOException3) {
                return;
            }
        }
    }

    public final void f() {
        this.ab = rpg.e.a("/s/d/a");
        this.ac = new byte[30];
        this.ac = rpg.e.a("/s/d/p");
    }

    private static void a(byte by2) {
        rpg.e.a[by2] = t.a("/s/cif/" + by2, "/s/" + by2);
    }

    public final boolean b() {
        int n2 = 5 + this.a.a((byte)3);
        byte by2 = 6;
        p p2 = this;
        int n3 = n2 + p2.a(by2, 1);
        return rpg.g.a(0, 99) < n3;
    }
}

