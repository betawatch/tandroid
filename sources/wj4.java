// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wj4 extends vo {
    public final Paint s;
    public final /* synthetic */ xj4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj4(xj4 xj4Var, Context context) {
        super(context, false, true, true);
        this.w = xj4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xj4 xj4Var = this.w;
        int a = xj4Var.x.a(xj4Var.w, false);
        setTextColor(a);
        int q1 = aje.q1(aje.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = nm.P;
        rectF.set((getWidth() - getDrawable().c()) - nm.O(9.32f), (getHeight() - nm.O(14.66f)) / 2.0f, getWidth(), (nm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
