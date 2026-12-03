// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x77 extends em1 {
    public final TextPaint A2;
    public final /* synthetic */ z77 B2;
    public final um0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x77(z77 z77Var, Context context, b87 b87Var) {
        super(b87Var, context, false);
        this.B2 = z77Var;
        this.z2 = new um0(z77Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // em1
    public final Paint R(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            t18 t18Var = this.B2.h;
            t18Var.x0 = true;
            boolean z = t18Var.D0;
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
