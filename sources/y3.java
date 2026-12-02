// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final ni9 a;
    public final bb6 b;

    public y3(ni9 ni9Var, bb6 bb6Var) {
        this.a = ni9Var;
        this.b = bb6Var;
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
