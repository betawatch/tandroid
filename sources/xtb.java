// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xtb extends nub {
    public final /* synthetic */ cv1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xtb(Object obj, cv1 cv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = cv1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        av1 av1Var = this.m2.Da;
        av1Var.q(av1Var.f, av1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
