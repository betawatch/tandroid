// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yf4 extends hn {
    public final Paint s;
    public final /* synthetic */ zf4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf4(zf4 zf4Var, Context context) {
        super(context, false, true, true);
        this.w = zf4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zf4 zf4Var = this.w;
        int a = zf4Var.x.a(zf4Var.w, false);
        setTextColor(a);
        int p1 = pqb.p1(pqb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = gl.P;
        rectF.set((getWidth() - getDrawable().c()) - gl.O(9.32f), (getHeight() - gl.O(14.66f)) / 2.0f, getWidth(), (gl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
