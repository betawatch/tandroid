// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww0 implements i32, fw4, fe {
    public final /* synthetic */ wx0 a;

    public /* synthetic */ ww0(wx0 wx0Var) {
        this.a = wx0Var;
    }

    @Override // i32
    public final void d(boolean z) {
        wx0 wx0Var = this.a;
        if (wx0Var.f0 && z) {
            return;
        }
        wx0Var.m(true);
    }

    @Override // fw4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= hm.L(20.0f));
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.a.m(false);
    }
}
