// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xn8 extends io8 {
    public final /* synthetic */ st R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn8(st stVar, Context context) {
        super(context);
        this.R = stVar;
    }

    @Override // io8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yn8 yn8Var = (yn8) this.R.e;
        if (this.r.getVisibility() == 0) {
            RectF rectF = pm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            yn8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yn8Var.n.S);
            canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), yn8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
