// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zt1 extends xwb {
    public final /* synthetic */ gw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(gw1 gw1Var, cyb cybVar, Activity activity) {
        super(activity, cybVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        setTranslationY((gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // xwb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // xwb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
