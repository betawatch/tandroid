// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z28 implements iw2 {
    public final /* synthetic */ co1 a;

    public z28(co1 co1Var) {
        this.a = co1Var;
    }

    @Override // iw2
    public final uw2 getContext() {
        return j24.a;
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof te9;
        co1 co1Var = this.a;
        if (z) {
            co1Var.a(null, ((te9) obj).a);
        } else {
            co1Var.a(obj, null);
        }
    }
}
