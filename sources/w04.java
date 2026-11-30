// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w04 extends cv1 {
    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        pr1 pr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (pr1Var = this.a0) == null) {
            return;
        }
        pr1Var.h2();
        this.a0.postDelayed(new uw3(this, (byte) 4), 100L);
    }
}
