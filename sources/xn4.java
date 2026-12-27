// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xn4 extends ReplacementSpan {
    public final bqd a;
    public final Paint b;
    public final int c;
    public final vmd d;

    public xn4(String str, int i, bqd bqdVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = bqdVar;
        this.c = i;
        this.d = new vmd(str, 9.33f, an.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = fqd.u0(this.c, this.a);
        int q1 = fqd.q1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        float f2 = (i5 + i3) / 2.0f;
        float M = an.M(14.66f);
        RectF rectF = an.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + an.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint2);
        this.d.c(f + an.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + an.M(9.33f));
    }
}
