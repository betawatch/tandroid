// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v71 extends ReplacementSpan {
    public final bqd a;
    public final vmd c;
    public final Runnable d;
    public o71 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public v71(String str, Runnable runnable, bqd bqdVar) {
        this.a = bqdVar;
        this.d = runnable;
        this.c = new vmd(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, bqd bqdVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        v71 v71Var = new v71(str, runnable, bqdVar);
        spannableString.setSpan(v71Var, 0, spannableString.length(), 33);
        v71Var.f = num;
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
        o71 o71Var = this.e;
        float a = o71Var == null ? 1.0f : o71Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : fqd.u0(fqd.xi, this.a);
        int q1 = fqd.q1(this.h, intValue);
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
