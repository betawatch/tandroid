// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yp8 extends td2 {
    private final Path Yd;
    public final Paint Zd;
    public final /* synthetic */ byte[] ae;
    public final /* synthetic */ int be;
    public final /* synthetic */ int ce;
    public final /* synthetic */ aq8 de;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp8(aq8 aq8Var, Context context, int i, ewb ewbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, ewbVar);
        this.de = aq8Var;
        this.ae = bArr;
        this.be = i2;
        this.ce = i3;
        this.Yd = new Path();
        this.Zd = new Paint(1);
    }

    @Override // td2
    public final void k1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        this.W4 = (-am.M(7.0f)) * this.de.E;
        super.k1(canvas);
    }

    @Override // td2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int a2 = a2(this.ae);
        float Z1 = Z1(a2);
        float Y1 = Y1(a2);
        RectF rectF = am.P;
        rectF.set(getPollButtonsLeft(), Z1, getPollButtonsRight(), Y1);
        float f = rectF.top;
        float M = am.M(3.0f);
        aq8 aq8Var = this.de;
        rectF.top = am.U1(M, aq8Var.W ? -am.M(3.0f) : 0.0f, aq8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = aq8Var.W;
        float M2 = am.M(3.0f);
        if (!z) {
            M2 = am.U1(M2, 0.0f, aq8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.Yd.rewind();
        this.Yd.addRoundRect(rectF, am.M(8.0f), am.M(8.0f), Path.Direction.CW);
        Paint paint = this.Zd;
        paint.setColor(0);
        paint.setShadowLayer(am.M(2.0f), 0.0f, am.M(0.66f), jwb.r1(aq8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), paint);
        canvas.clipPath(this.Yd);
        e1(canvas);
        canvas.restore();
    }

    @Override // td2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.be, this.ce);
    }

    @Override // td2, android.view.View
    public final void setPressed(boolean z) {
    }
}
