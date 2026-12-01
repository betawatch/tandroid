// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
