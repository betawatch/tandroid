// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zt1 extends twb {
    public final /* synthetic */ gw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(gw1 gw1Var, yxb yxbVar, Activity activity) {
        super(activity, yxbVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        setTranslationY((gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // twb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // twb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
