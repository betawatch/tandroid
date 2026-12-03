// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wq8 extends lr8 {
    public final /* synthetic */ xq8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq8(xq8 xq8Var, Context context) {
        super(context);
        this.O = xq8Var;
    }

    @Override // lr8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yq8 yq8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = ol.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            yq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yq8Var.n.P);
            canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), yq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
