// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yg4 extends hn {
    public final Paint s;
    public final /* synthetic */ zg4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg4(zg4 zg4Var, Context context) {
        super(context, false, true, true);
        this.w = zg4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zg4 zg4Var = this.w;
        int a = zg4Var.x.a(zg4Var.w, false);
        setTextColor(a);
        int p1 = etb.p1(etb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = gl.P;
        rectF.set((getWidth() - getDrawable().c()) - gl.O(9.32f), (getHeight() - gl.O(14.66f)) / 2.0f, getWidth(), (gl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
