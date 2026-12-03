// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ye9 extends ss5 {
    public static final ye9 n;
    public final transient tv7 e;
    public final transient int f;
    public transient rs5 h;

    static {
        tv7 tv7Var = new tv7();
        tv7Var.d(3);
        n = new ye9(tv7Var);
    }

    public ye9(tv7 tv7Var) {
        this.e = tv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = tv7Var.c;
            if (i >= i2) {
                this.f = twe.d(j);
                return;
            } else {
                v2f.j(i, i2);
                j += tv7Var.b[i];
                i++;
            }
        }
    }

    @Override // cs5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
