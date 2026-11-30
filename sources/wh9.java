// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wh9 extends qf0 implements ut4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public wh9(int i, kx2 kx2Var) {
        super(kx2Var);
        if (kx2Var == null || kx2Var.getContext() == g34.a) {
            this.a = i;
        } else {
            wd6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // ut4
    public final int getArity() {
        return this.a;
    }

    @Override // kx2
    public final xx2 getContext() {
        return g34.a;
    }

    @Override // qf0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        hc9.a.getClass();
        return ic9.a(this);
    }
}
