// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class va9 extends MetricAffectingSpan implements LineHeightSpan {
    public wa9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        wa9 wa9Var = this.a;
        if (wa9Var.b) {
            int i5 = wa9Var.f ? 7 : 2;
            if (i <= wa9Var.c) {
                fontMetricsInt.ascent -= bm.M((wa9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= bm.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = bm.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = bm.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : joa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : joa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
