// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yva implements wy2, tz2 {
    public final wy2 a;
    public final jz2 b;

    public yva(wy2 wy2Var, jz2 jz2Var) {
        this.a = wy2Var;
        this.b = jz2Var;
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.a;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.b;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
