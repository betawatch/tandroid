// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xb9 extends MetricAffectingSpan implements LineHeightSpan {
    public yb9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        yb9 yb9Var = this.a;
        if (yb9Var.b) {
            int i5 = yb9Var.f ? 7 : 2;
            if (i <= yb9Var.c) {
                fontMetricsInt.ascent -= nm.M((yb9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= nm.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = nm.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = nm.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(nm.M(this.a.a ? 16.0f : apa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(this.a.a ? 16.0f : apa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
