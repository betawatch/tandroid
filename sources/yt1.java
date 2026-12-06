// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yt1 extends hub {
    public final /* synthetic */ gw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(activity, nvbVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(ul.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        setTranslationY((gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // hub, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // hub, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
