// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wd8 extends d87 {
    public final /* synthetic */ bf8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd8(bf8 bf8Var, Context context, long j, e eVar, s83 s83Var) {
        super(context, j, 0L, eVar, s83Var);
        this.W = bf8Var;
    }

    @Override // d87
    public final void f(Canvas canvas, Rect rect, float f) {
        bf8 bf8Var = this.W;
        eq eqVar = bf8Var.q1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, bf8Var.O1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, bf8Var.c0.c("paintDivider"));
        }
    }
}
