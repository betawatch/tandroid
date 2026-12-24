// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class x1b implements nz2, k03 {
    public final nz2 a;
    public final a03 b;

    public x1b(nz2 nz2Var, a03 a03Var) {
        this.a = nz2Var;
        this.b = a03Var;
    }

    @Override // k03
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.a;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    @Override // nz2
    public final a03 getContext() {
        return this.b;
    }

    @Override // nz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
