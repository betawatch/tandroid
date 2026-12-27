// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yn4 extends ReplacementSpan {
    public final krd a;
    public final Paint b;
    public final int c;
    public final eod d;

    public yn4(String str, int i, krd krdVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = krdVar;
        this.c = i;
        this.d = new eod(str, 9.33f, an.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = ord.u0(this.c, this.a);
        int q1 = ord.q1(0.15f, u0);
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
