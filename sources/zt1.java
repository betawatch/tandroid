// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zt1 extends ok5 {
    public final /* synthetic */ bw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(bw1 bw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = bw1Var;
    }

    @Override // ok5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pl.M(120.0f)) + this.l1.R1);
    }
}
