// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yza implements qz2, n03 {
    public final qz2 a;
    public final d03 b;

    public yza(qz2 qz2Var, d03 d03Var) {
        this.a = qz2Var;
        this.b = d03Var;
    }

    @Override // n03
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.a;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.b;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
