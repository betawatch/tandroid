// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zt1 extends mwb {
    public final /* synthetic */ gw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(gw1 gw1Var, rxb rxbVar, Activity activity) {
        super(activity, rxbVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        setTranslationY((gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // mwb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // mwb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
