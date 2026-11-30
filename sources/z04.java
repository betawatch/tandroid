// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z04 extends cv1 {
    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        pr1 pr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (pr1Var = this.a0) == null) {
            return;
        }
        pr1Var.h2();
        this.a0.postDelayed(new xw3(this, (byte) 4), 100L);
    }
}
