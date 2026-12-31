// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yq8 extends lr8 {
    public final /* synthetic */ st R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq8(st stVar, Context context) {
        super(context);
        this.R = stVar;
    }

    @Override // lr8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zq8 zq8Var = (zq8) this.R.e;
        if (this.r.getVisibility() == 0) {
            RectF rectF = pm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            zq8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, zq8Var.n.S);
            canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), zq8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
