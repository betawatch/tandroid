// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            RectF rectF = pl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            yq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yq8Var.n.P);
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), yq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
