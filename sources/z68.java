// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z68 implements dz2 {
    public final /* synthetic */ ap1 a;

    public z68(ap1 ap1Var) {
        this.a = ap1Var;
    }

    @Override // dz2
    public final qz2 getContext() {
        return e54.a;
    }

    @Override // dz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ul9;
        ap1 ap1Var = this.a;
        if (z) {
            ap1Var.a(null, ((ul9) obj).a);
        } else {
            ap1Var.a(obj, null);
        }
    }
}
