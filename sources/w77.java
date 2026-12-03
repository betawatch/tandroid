// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w77 extends em1 {
    public final TextPaint A2;
    public final /* synthetic */ y77 B2;
    public final um0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w77(y77 y77Var, Context context, a87 a87Var) {
        super(a87Var, context, false);
        this.B2 = y77Var;
        this.z2 = new um0(y77Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // em1
    public final Paint R(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            s18 s18Var = this.B2.h;
            s18Var.x0 = true;
            boolean z = s18Var.D0;
            um0 um0Var = this.z2;
            if (um0Var.r != z) {
                um0Var.r = z;
                if (um0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    ol.m2(colorMatrix, um0Var.r ? 0.97f : 0.92f);
                    ol.h(colorMatrix, um0Var.r ? 0.12f : -0.06f);
                    um0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    um0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = um0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.R(str);
    }
}
