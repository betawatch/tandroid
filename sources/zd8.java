// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zd8 extends g87 {
    public final /* synthetic */ ef8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd8(ef8 ef8Var, Context context, long j, e eVar, s83 s83Var) {
        super(context, j, 0L, eVar, s83Var);
        this.W = ef8Var;
    }

    @Override // g87
    public final void f(Canvas canvas, Rect rect, float f) {
        ef8 ef8Var = this.W;
        eq eqVar = ef8Var.q1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, ef8Var.O1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ef8Var.c0.c("paintDivider"));
        }
    }
}
