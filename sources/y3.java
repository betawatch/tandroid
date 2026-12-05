// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final jk9 a;
    public final gc6 b;

    public y3(jk9 jk9Var, gc6 gc6Var) {
        this.a = jk9Var;
        this.b = gc6Var;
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
