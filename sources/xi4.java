// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xi4 extends ReplacementSpan {
    public final ewb a;
    public final Paint b;
    public final int c;
    public final ysb d;

    public xi4(String str, int i, ewb ewbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = ewbVar;
        this.c = i;
        this.d = new ysb(str, 9.33f, am.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int w0 = jwb.w0(this.c, this.a);
        int r1 = jwb.r1(0.15f, w0);
        Paint paint2 = this.b;
        paint2.setColor(r1);
        float f2 = (i5 + i3) / 2.0f;
        float M = am.M(14.66f);
        RectF rectF = am.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + am.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint2);
        this.d.c(f + am.M(4.66f), f2, 1.0f, w0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + am.M(9.33f));
    }
}
