// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class wk9 extends og0 implements tv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public wk9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var == null || wy2Var.getContext() == y44.a) {
            this.a = i;
        } else {
            zf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // tv4
    public final int getArity() {
        return this.a;
    }

    @Override // wy2
    public final jz2 getContext() {
        return y44.a;
    }

    @Override // og0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        hf9.a.getClass();
        return if9.a(this);
    }
}
