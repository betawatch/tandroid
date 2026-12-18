// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final nt9 a;
    public final uj6 b;

    public y3(nt9 nt9Var, uj6 uj6Var) {
        this.a = nt9Var;
        this.b = uj6Var;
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
