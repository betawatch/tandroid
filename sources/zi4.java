// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zi4 extends jo {
    public final Paint s;
    public final /* synthetic */ aj4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi4(aj4 aj4Var, Context context) {
        super(context, false, true, true);
        this.w = aj4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        aj4 aj4Var = this.w;
        int a = aj4Var.x.a(aj4Var.w, false);
        setTextColor(a);
        int p1 = p0c.p1(p0c.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
