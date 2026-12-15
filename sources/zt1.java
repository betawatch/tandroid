// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zt1 extends vwb {
    public final /* synthetic */ gw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(gw1 gw1Var, ayb aybVar, Activity activity) {
        super(activity, aybVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        setTranslationY((gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // vwb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // vwb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
