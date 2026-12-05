// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw0 implements p32, fy4, nd {
    public final /* synthetic */ vx0 a;

    public /* synthetic */ vw0(vx0 vx0Var) {
        this.a = vx0Var;
    }

    @Override // p32
    public final void c(boolean z) {
        vx0 vx0Var = this.a;
        if (vx0Var.f0 && z) {
            return;
        }
        vx0Var.m(true);
    }

    @Override // fy4
    public final Object m(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= pl.M(20.0f));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.m(false);
    }
}
