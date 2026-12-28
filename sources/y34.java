// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y34 extends yv1 {
    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        rs1 rs1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (rs1Var = this.e0) == null) {
            return;
        }
        rs1Var.n2();
        this.e0.postDelayed(new wy3(this, (byte) 10), 100L);
    }
}
