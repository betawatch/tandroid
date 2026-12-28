// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xd8 extends f87 {
    public final /* synthetic */ bf8 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd8(bf8 bf8Var, Context context, long j, e eVar, x73 x73Var) {
        super(context, j, 0L, eVar, x73Var);
        this.c0 = bf8Var;
    }

    @Override // f87
    public final void f(Canvas canvas, Rect rect, float f) {
        bf8 bf8Var = this.c0;
        qq qqVar = bf8Var.t1;
        qqVar.l(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = nm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
        canvas.drawRoundRect(rectF, f, f, bf8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, bf8Var.f0.c("paintDivider"));
        }
    }
}
