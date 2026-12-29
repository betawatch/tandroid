// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vt1 extends mke {
    public final /* synthetic */ yv1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(yv1 yv1Var, ule uleVar, Activity activity) {
        super(activity, uleVar);
        this.O = yv1Var;
    }

    public final void d() {
        int i = -(nm.M(16.0f) + getMeasuredHeight());
        yv1 yv1Var = this.O;
        setTranslationY((yv1Var.e0.getTop() - yv1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // mke, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // mke, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
