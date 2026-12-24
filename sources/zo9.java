// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class zo9 extends yg0 implements yw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public zo9(int i, nz2 nz2Var) {
        super(nz2Var);
        if (nz2Var == null || nz2Var.getContext() == t54.a) {
            this.a = i;
        } else {
            vi6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // yw4
    public final int getArity() {
        return this.a;
    }

    @Override // nz2
    public final a03 getContext() {
        return t54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        pj9.a.getClass();
        return qj9.a(this);
    }
}
