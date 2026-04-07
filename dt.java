/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class dt {
    private int b = 10;
    int a;
    n[] a = 0;

    public dt(dw dw2) {
    }

    public final void a(n n2) {
        if (this.a >= this.b) {
            n[] nArray = new n[this.b + 5];
            for (int i2 = 0; i2 < this.b + 5; ++i2) {
                nArray[i2] = i2 < this.a ? this.a[i2] : null;
            }
            this.a = null;
            this.a = nArray;
            this.b += 5;
        }
        this.a[this.a++] = n2;
    }
}

