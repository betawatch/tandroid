// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x51 extends ReplacementSpan {
    public final rtb a;
    public final Paint b = new Paint(1);
    public final mqb c;
    public final Runnable d;
    public t51 e;
    public Integer f;

    public x51(String str, Runnable runnable, rtb rtbVar) {
        this.a = rtbVar;
        this.d = runnable;
        this.c = new mqb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, rtb rtbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        x51 x51Var = new x51(str, runnable, rtbVar);
        spannableString.setSpan(x51Var, 0, spannableString.length(), 33);
        x51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + ol.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = ol.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = ol.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        t51 t51Var = this.e;
        float a = t51Var == null ? 1.0f : t51Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : wtb.v0(wtb.Fi, this.a);
        int p1 = wtb.p1(0.15f, intValue);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + ol.M(7.0f), f2, 1.0f, intValue, canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a();
    }
}
