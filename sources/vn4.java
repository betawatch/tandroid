// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vn4 extends kp {
    public final Paint s;
    public final /* synthetic */ wn4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn4(wn4 wn4Var, Context context) {
        super(context, false, true, true);
        this.w = wn4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wn4 wn4Var = this.w;
        int a = wn4Var.x.a(wn4Var.w, false);
        setTextColor(a);
        int q1 = l8c.q1(l8c.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = cn.P;
        rectF.set((getWidth() - getDrawable().c()) - cn.O(9.32f), (getHeight() - cn.O(14.66f)) / 2.0f, getWidth(), (cn.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
