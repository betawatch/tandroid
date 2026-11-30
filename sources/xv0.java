// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv0 implements m22, kv4, ed {
    public final /* synthetic */ xw0 a;

    public /* synthetic */ xv0(xw0 xw0Var) {
        this.a = xw0Var;
    }

    @Override // m22
    public final void e(boolean z) {
        xw0 xw0Var = this.a;
        if (xw0Var.f0 && z) {
            return;
        }
        xw0Var.m(true);
    }

    @Override // kv4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        this.a.m(false);
    }
}
