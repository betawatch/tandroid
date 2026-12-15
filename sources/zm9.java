// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zm9 extends yg0 implements qw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public zm9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var == null || qz2Var.getContext() == u54.a) {
            this.a = i;
        } else {
            gi6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // qw4
    public final int getArity() {
        return this.a;
    }

    @Override // qz2
    public final d03 getContext() {
        return u54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        rh9.a.getClass();
        return sh9.a(this);
    }
}
