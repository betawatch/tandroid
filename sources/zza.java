// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zza implements qz2, n03 {
    public final qz2 a;
    public final d03 b;

    public zza(qz2 qz2Var, d03 d03Var) {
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
