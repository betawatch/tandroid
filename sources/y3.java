// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final ol9 a;
    public final qd6 b;

    public y3(ol9 ol9Var, qd6 qd6Var) {
        this.a = ol9Var;
        this.b = qd6Var;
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
