// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vx8 extends bf2 {
    private final Path qe;
    public final Paint re;
    public final /* synthetic */ byte[] se;
    public final /* synthetic */ int te;
    public final /* synthetic */ int ue;
    public final /* synthetic */ xx8 ve;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx8(xx8 xx8Var, Context context, int i, f6c f6cVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, f6cVar);
        this.ve = xx8Var;
        this.se = bArr;
        this.te = i2;
        this.ue = i3;
        this.qe = new Path();
        this.re = new Paint(1);
    }

    @Override // bf2
    public final void i1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-cm.M(7.0f)) * this.ve.H;
        super.i1(canvas);
    }

    @Override // bf2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int Y1 = Y1(this.se);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = cm.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f = rectF.top;
        float M = cm.M(3.0f);
        xx8 xx8Var = this.ve;
        rectF.top = cm.U1(M, xx8Var.Z ? -cm.M(3.0f) : 0.0f, xx8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = xx8Var.Z;
        float M2 = cm.M(3.0f);
        if (!z) {
            M2 = cm.U1(M2, 0.0f, xx8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.qe.rewind();
        this.qe.addRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
        Paint paint = this.re;
        paint.setColor(0);
        paint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(0.66f), j6c.p1(xx8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint);
        canvas.clipPath(this.qe);
        c1(canvas);
        canvas.restore();
    }

    @Override // bf2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.te, this.ue);
    }

    @Override // bf2, android.view.View
    public final void setPressed(boolean z) {
    }
}
