// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zg4 extends hn {
    public final Paint s;
    public final /* synthetic */ ah4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg4(ah4 ah4Var, Context context) {
        super(context, false, true, true);
        this.w = ah4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ah4 ah4Var = this.w;
        int a = ah4Var.x.a(ah4Var.w, false);
        setTextColor(a);
        int p1 = ctb.p1(ctb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = gl.P;
        rectF.set((getWidth() - getDrawable().c()) - gl.O(9.32f), (getHeight() - gl.O(14.66f)) / 2.0f, getWidth(), (gl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
