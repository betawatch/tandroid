// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z34 extends yv1 {
    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ts1 ts1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ts1Var = this.e0) == null) {
            return;
        }
        ts1Var.n2();
        this.e0.postDelayed(new xy3(this, (byte) 10), 100L);
    }
}
