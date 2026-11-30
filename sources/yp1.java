// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yp1 extends fl1 {
    public final /* synthetic */ cv1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp1(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(kqbVar, activity, false);
        this.z2 = cv1Var;
    }

    @Override // fl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cv1 cv1Var = this.z2;
        j0(cv1Var.g1.getY() + y, cv1Var.m1.getBackgroundSizeY());
    }
}
