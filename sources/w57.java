// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w57 extends dm1 {
    public final TextPaint A2;
    public final /* synthetic */ y57 B2;
    public final xm0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w57(y57 y57Var, Context context, a67 a67Var) {
        super(a67Var, context, false);
        this.B2 = y57Var;
        this.z2 = new xm0(y57Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint.setColor(-1);
    }

    @Override // dm1
    public final Paint Q(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            cz7 cz7Var = this.B2.h;
            cz7Var.x0 = true;
            boolean z = cz7Var.D0;
            xm0 xm0Var = this.z2;
            if (xm0Var.r != z) {
                xm0Var.r = z;
                if (xm0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    hm.l2(colorMatrix, xm0Var.r ? 0.97f : 0.92f);
                    hm.h(colorMatrix, xm0Var.r ? 0.12f : -0.06f);
                    xm0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    xm0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = xm0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.Q(str);
    }
}
