// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vza implements qz2, n03 {
    public final qz2 a;
    public final d03 b;

    public vza(qz2 qz2Var, d03 d03Var) {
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
