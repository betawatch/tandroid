// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w98 implements nz2 {
    public final /* synthetic */ vo1 a;

    public w98(vo1 vo1Var) {
        this.a = vo1Var;
    }

    @Override // nz2
    public final a03 getContext() {
        return t54.a;
    }

    @Override // nz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ap9;
        vo1 vo1Var = this.a;
        if (z) {
            vo1Var.a(null, ((ap9) obj).a);
        } else {
            vo1Var.a(obj, null);
        }
    }
}
