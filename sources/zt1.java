// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zt1 extends zub {
    public final /* synthetic */ hw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(activity, ewbVar);
        this.L = hw1Var;
    }

    public final void d() {
        int i = -(am.M(16.0f) + getMeasuredHeight());
        hw1 hw1Var = this.L;
        setTranslationY((hw1Var.a0.getTop() - hw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // zub, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // zub, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
