/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class al
extends ab {
    private boolean b;
    private long a;
    private int c = -1;
    private StringBuffer a = new StringBuffer();

    public void a() {
        ((ab)this).b = 0;
        "Networking".getBytes();
        this.a(null, null);
        this.b = bw.a == -1L;
        al al2 = this;
        this.a = System.currentTimeMillis();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int a(long l2) {
        int n2 = 0;
        if (((ab)this).b == 0) {
            switch (bd.a()) {
                case 0: {
                    this.a(2);
                    return n2;
                }
                case 1: {
                    int n3;
                    long l3 = l2;
                    al al2 = this;
                    al2.a.delete(0, al2.a.length());
                    al2.a.append("Connecting");
                    int n4 = (int)(l3 / 1000L % 6L);
                    for (int i2 = 0; i2 < n4; ++i2) {
                        al2.a.append('.');
                    }
                    al2.a.toString();
                    long l4 = l2;
                    al2 = this;
                    if (l4 - al2.a > (long)k.a) {
                        bd.a();
                        al2.a(1);
                    }
                    if (al2.c == (n3 = bd.b())) return n2;
                    al al3 = al2;
                    al2.a = System.currentTimeMillis();
                    al2.c = n3;
                    return n2;
                }
                case 2: {
                    au au2 = au.a;
                    if (au2.a(bd.a())) {
                        this.a(2);
                        if (!this.b) return n2;
                        au.a.a();
                        return n2;
                    }
                    this.a(1);
                    return n2;
                }
                case 3: {
                    this.a(1);
                }
                default: {
                    return n2;
                }
            }
        } else {
            if (((ab)this).b != 2) return n2;
            return -1;
        }
    }

    public final void a(int n2) {
        super.a(n2);
        if (n2 == 1) {
            System.out.println(new String(bd.a()));
            this.a("Yes".getBytes(), "No".getBytes());
        }
    }

    public void b(int n2, int n3) {
        if (((ab)this).b == 0) {
            return;
        }
        super.b(n2, n3);
    }
}

