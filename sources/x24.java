// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x24 extends hw1 {
    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ws1 ws1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ws1Var = this.a0) == null) {
            return;
        }
        ws1Var.g2();
        this.a0.postDelayed(new fy3(this, (byte) 6), 100L);
    }
}
