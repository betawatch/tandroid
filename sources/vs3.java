// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vs3 implements jz2 {
    public final /* synthetic */ jz2 a;
    public final Throwable b;

    public vs3(jz2 jz2Var, Throwable th) {
        this.a = jz2Var;
        this.b = th;
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        return this.a.fold(obj, zu4Var);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return this.a.get(iz2Var);
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return this.a.minusKey(iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return this.a.plus(jz2Var);
    }
}
