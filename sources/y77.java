// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y77 extends fm1 {
    public final TextPaint A2;
    public final /* synthetic */ a87 B2;
    public final vm0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y77(a87 a87Var, Context context, c87 c87Var) {
        super(c87Var, context, false);
        this.B2 = a87Var;
        this.z2 = new vm0(a87Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // fm1
    public final Paint R(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            t18 t18Var = this.B2.h;
            t18Var.x0 = true;
            boolean z = t18Var.D0;
            vm0 vm0Var = this.z2;
            if (vm0Var.r != z) {
                vm0Var.r = z;
                if (vm0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    pl.n2(colorMatrix, vm0Var.r ? 0.97f : 0.92f);
                    pl.h(colorMatrix, vm0Var.r ? 0.12f : -0.06f);
                    vm0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    vm0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = vm0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.R(str);
    }
}
