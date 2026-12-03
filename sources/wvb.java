// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wvb extends mwb {
    public final /* synthetic */ cw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvb(Object obj, cw1 cw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = cw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        aw1 aw1Var = this.m2.Da;
        aw1Var.q(aw1Var.f, aw1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
