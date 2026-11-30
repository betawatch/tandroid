// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv0 implements m22, fw4, fd {
    public final /* synthetic */ xw0 a;

    public /* synthetic */ xv0(xw0 xw0Var) {
        this.a = xw0Var;
    }

    @Override // m22
    public final void d(boolean z) {
        xw0 xw0Var = this.a;
        if (xw0Var.f0 && z) {
            return;
        }
        xw0Var.m(true);
    }

    @Override // fw4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= hl.M(20.0f));
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.m(false);
    }
}
