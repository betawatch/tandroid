// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w14 extends ov1 {
    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        as1 as1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (as1Var = this.a0) == null) {
            return;
        }
        as1Var.h2();
        this.a0.postDelayed(new px3(this, (byte) 5), 100L);
    }
}
