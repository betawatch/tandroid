// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final cj9 a;
    public final ub6 b;

    public y3(cj9 cj9Var, ub6 ub6Var) {
        this.a = cj9Var;
        this.b = ub6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (b4.f.b(this.a, this, b4.h(this.b))) {
                b4.e(this.a);
            }
        }
    }
}
