// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class wm9 extends yg0 implements ow4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public wm9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var == null || qz2Var.getContext() == s54.a) {
            this.a = i;
        } else {
            ei6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // ow4
    public final int getArity() {
        return this.a;
    }

    @Override // qz2
    public final d03 getContext() {
        return s54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        oh9.a.getClass();
        return ph9.a(this);
    }
}
