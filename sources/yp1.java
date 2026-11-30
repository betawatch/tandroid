// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yp1 extends fl1 {
    public final /* synthetic */ cv1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp1(cv1 cv1Var, trb trbVar, Activity activity) {
        super(trbVar, activity, false);
        this.z2 = cv1Var;
    }

    @Override // fl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cv1 cv1Var = this.z2;
        k0(cv1Var.g1.getY() + y, cv1Var.m1.getBackgroundSizeY());
    }
}
