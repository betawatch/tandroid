// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final dj9 a;
    public final wb6 b;

    public y3(dj9 dj9Var, wb6 wb6Var) {
        this.a = dj9Var;
        this.b = wb6Var;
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
