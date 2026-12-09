// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z24 extends kw1 {
    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ys1 ys1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ys1Var = this.a0) == null) {
            return;
        }
        ys1Var.g2();
        this.a0.postDelayed(new ux3(this, (byte) 8), 100L);
    }
}
