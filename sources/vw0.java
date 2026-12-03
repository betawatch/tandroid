// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw0 implements q32, xx4, nd {
    public final /* synthetic */ vx0 a;

    public /* synthetic */ vw0(vx0 vx0Var) {
        this.a = vx0Var;
    }

    @Override // q32
    public final void c(boolean z) {
        vx0 vx0Var = this.a;
        if (vx0Var.f0 && z) {
            return;
        }
        vx0Var.m(true);
    }

    @Override // xx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= pl.M(20.0f));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.m(false);
    }
}
