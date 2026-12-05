// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vo8 extends ld2 {
    private final Path Pd;
    public final Paint Qd;
    public final /* synthetic */ byte[] Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ int Td;
    public final /* synthetic */ xo8 Ud;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo8(xo8 xo8Var, Context context, int i, hvb hvbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, hvbVar);
        this.Ud = xo8Var;
        this.Rd = bArr;
        this.Sd = i2;
        this.Td = i3;
        this.Pd = new Path();
        this.Qd = new Paint(1);
    }

    @Override // ld2
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-pl.M(7.0f)) * this.Ud.E;
        super.j1(canvas);
    }

    @Override // ld2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int Y1 = Y1(this.Rd);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = pl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f = rectF.top;
        float M = pl.M(3.0f);
        xo8 xo8Var = this.Ud;
        rectF.top = pl.T1(M, xo8Var.W ? -pl.M(3.0f) : 0.0f, xo8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = xo8Var.W;
        float M2 = pl.M(3.0f);
        if (!z) {
            M2 = pl.T1(M2, 0.0f, xo8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Qd;
        paint.setColor(0);
        paint.setShadowLayer(pl.M(2.0f), 0.0f, pl.M(0.66f), lvb.p1(xo8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), paint);
        canvas.clipPath(this.Pd);
        d1(canvas);
        canvas.restore();
    }

    @Override // ld2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Sd, this.Td);
    }

    @Override // ld2, android.view.View
    public final void setPressed(boolean z) {
    }
}
