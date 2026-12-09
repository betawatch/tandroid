// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x1c extends vd2 {
    private final Path Nd;
    public final Paint Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ int Rd;
    public final /* synthetic */ z1c Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1c(z1c z1cVar, Context context, int i, iwb iwbVar, int i2, int i3, int i4) {
        super(context, i, false, null, iwbVar);
        this.Sd = z1cVar;
        this.Pd = i2;
        this.Qd = i3;
        this.Rd = i4;
        this.Nd = new Path();
        this.Od = new Paint(1);
    }

    @Override // vd2
    public final void i1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        super.i1(canvas);
    }

    @Override // vd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int d2 = d2(this.Pd);
        float W1 = W1(d2);
        float V1 = V1(d2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), nwb.r1(this.Sd.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.Nd);
        c1(canvas);
        canvas.restore();
    }

    @Override // vd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Qd, this.Rd);
    }

    @Override // vd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
