// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z51 extends ReplacementSpan {
    public final wqb a;
    public final Paint b = new Paint(1);
    public final qnb c;
    public final Runnable d;
    public v51 e;
    public Integer f;

    public z51(String str, Runnable runnable, wqb wqbVar) {
        this.a = wqbVar;
        this.d = runnable;
        this.c = new qnb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, wqb wqbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        z51 z51Var = new z51(str, runnable, wqbVar);
        spannableString.setSpan(z51Var, 0, spannableString.length(), 33);
        z51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + hm.L(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float N = hm.N(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = hm.P;
        float f3 = N / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        v51 v51Var = this.e;
        float a = v51Var == null ? 1.0f : v51Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : brb.v0(brb.Fi, this.a);
        int p1 = brb.p1(0.15f, intValue);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + hm.L(7.0f), f2, 1.0f, intValue, canvas);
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
