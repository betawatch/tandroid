// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x99 extends MetricAffectingSpan implements LineHeightSpan {
    public y99 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        y99 y99Var = this.a;
        if (y99Var.b) {
            int i5 = y99Var.f ? 7 : 2;
            if (i <= y99Var.c) {
                fontMetricsInt.ascent -= bm.M((y99Var.n ? 2 : 0) + i5);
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
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : bna.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : bna.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
