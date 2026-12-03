// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vq8 extends kr8 {
    public final /* synthetic */ wq8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq8(wq8 wq8Var, Context context) {
        super(context);
        this.O = wq8Var;
    }

    @Override // kr8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xq8 xq8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = ol.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            xq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, xq8Var.n.P);
            canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), xq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
