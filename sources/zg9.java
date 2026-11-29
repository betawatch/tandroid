// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zg9 extends qg0 implements ut4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public zg9(int i, fy2 fy2Var) {
        super(fy2Var);
        if (fy2Var == null || fy2Var.getContext() == z34.a) {
            this.a = i;
        } else {
            no5.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // ut4
    public final int getArity() {
        return this.a;
    }

    @Override // fy2
    public final sy2 getContext() {
        return z34.a;
    }

    @Override // qg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        kb9.a.getClass();
        return lb9.a(this);
    }
}
