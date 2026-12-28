// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zt1 extends ym5 {
    public final /* synthetic */ yv1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(yv1 yv1Var, Activity activity) {
        super(activity, 3);
        this.o1 = yv1Var;
    }

    @Override // ym5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - nm.M(120.0f)) + this.o1.V1);
    }
}
