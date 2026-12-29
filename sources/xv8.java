// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xv8 extends kw8 {
    public final /* synthetic */ n82 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv8(n82 n82Var, Context context) {
        super(context);
        this.R = n82Var;
    }

    @Override // kw8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yv8 yv8Var = (yv8) this.R.e;
        if (this.r.getVisibility() == 0) {
            RectF rectF = nm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            yv8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yv8Var.n.S);
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), yv8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
