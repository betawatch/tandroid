// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xf4 extends xo {
    public final Paint s;
    public final /* synthetic */ yf4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf4(yf4 yf4Var, Context context) {
        super(context, false, true, true);
        this.w = yf4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yf4 yf4Var = this.w;
        int a = yf4Var.x.a(yf4Var.w, false);
        setTextColor(a);
        int q1 = eve.q1(eve.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = pm.P;
        rectF.set((getWidth() - getDrawable().c()) - pm.O(9.32f), (getHeight() - pm.O(14.66f)) / 2.0f, getWidth(), (pm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
