// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ycc extends dg2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ int Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ adc Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycc(adc adcVar, Context context, int i, z6c z6cVar, int i2, int i3, int i4) {
        super(context, i, false, null, z6cVar);
        this.Pe = adcVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // dg2
    public final void k1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.k1(canvas);
    }

    @Override // dg2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int i2 = i2(this.Me);
        float a2 = a2(i2);
        float Z1 = Z1(i2);
        RectF rectF = cn.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), d7c.q1(this.Pe.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        e1(canvas);
        canvas.restore();
    }

    @Override // dg2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // dg2, android.view.View
    public final void setPressed(boolean z) {
    }
}
