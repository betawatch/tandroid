// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z69 extends MetricAffectingSpan implements LineHeightSpan {
    public a79 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        a79 a79Var = this.a;
        if (a79Var.b) {
            int i5 = a79Var.f ? 7 : 2;
            if (i <= a79Var.c) {
                fontMetricsInt.ascent -= ol.M((a79Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= ol.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = ol.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = ol.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(ol.M(this.a.a ? 16.0f : lka.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(ol.M(this.a.a ? 16.0f : lka.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
