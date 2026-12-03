// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xvb extends nwb {
    public final /* synthetic */ bw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xvb(Object obj, bw1 bw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = bw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        zv1 zv1Var = this.m2.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
