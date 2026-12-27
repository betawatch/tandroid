// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w71 extends ReplacementSpan {
    public final krd a;
    public final eod c;
    public final Runnable d;
    public p71 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public w71(String str, Runnable runnable, krd krdVar) {
        this.a = krdVar;
        this.d = runnable;
        this.c = new eod(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, krd krdVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        w71 w71Var = new w71(str, runnable, krdVar);
        spannableString.setSpan(w71Var, 0, spannableString.length(), 33);
        w71Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + an.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = an.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = an.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        p71 p71Var = this.e;
        float a = p71Var == null ? 1.0f : p71Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : ord.u0(ord.xi, this.a);
        int q1 = ord.q1(this.h, intValue);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + an.M(7.0f), f2, 1.0f, intValue, canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a() + this.n;
    }
}
