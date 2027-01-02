// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw0 implements x12, wv4, te {
    public final /* synthetic */ xx0 a;

    public /* synthetic */ yw0(xx0 xx0Var) {
        this.a = xx0Var;
    }

    @Override // x12
    public final void d(boolean z) {
        xx0 xx0Var = this.a;
        if (xx0Var.i0 && z) {
            return;
        }
        xx0Var.m(true);
    }

    @Override // wv4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= pm.M(20.0f));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.m(false);
    }
}
