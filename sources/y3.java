// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final pm9 a;
    public final qe6 b;

    public y3(pm9 pm9Var, qe6 qe6Var) {
        this.a = pm9Var;
        this.b = qe6Var;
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
