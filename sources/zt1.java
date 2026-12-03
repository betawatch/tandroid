// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zt1 extends ek5 {
    public final /* synthetic */ bw1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(bw1 bw1Var, Activity activity) {
        super(activity, 3);
        this.X0 = bw1Var;
    }

    @Override // ek5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - ol.M(120.0f)) + this.X0.R1);
    }
}
