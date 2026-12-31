// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xs1 extends ote {
    public final /* synthetic */ wu1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(wu1 wu1Var, wue wueVar, Activity activity) {
        super(activity, wueVar);
        this.O = wu1Var;
    }

    public final void d() {
        int i = -(pm.M(16.0f) + getMeasuredHeight());
        wu1 wu1Var = this.O;
        setTranslationY((wu1Var.e0.getTop() - wu1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // ote, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // ote, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
