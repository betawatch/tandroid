// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zva implements xy2, uz2 {
    public final xy2 a;
    public final kz2 b;

    public zva(xy2 xy2Var, kz2 kz2Var) {
        this.a = xy2Var;
        this.b = kz2Var;
    }

    @Override // uz2
    public final uz2 getCallerFrame() {
        xy2 xy2Var = this.a;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }

    @Override // xy2
    public final kz2 getContext() {
        return this.b;
    }

    @Override // xy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
