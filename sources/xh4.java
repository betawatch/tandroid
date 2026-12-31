// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xh4 extends ReplacementSpan {
    public final wue a;
    public final Paint b;
    public final int c;
    public final ore d;

    public xh4(String str, int i, wue wueVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = wueVar;
        this.c = i;
        this.d = new ore(str, 9.33f, pm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = ave.u0(this.c, this.a);
        int q1 = ave.q1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        float f2 = (i5 + i3) / 2.0f;
        float M = pm.M(14.66f);
        RectF rectF = pm.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + pm.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint2);
        this.d.c(f + pm.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + pm.M(9.33f));
    }
}
