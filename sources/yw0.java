// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ yw0(by0 by0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = by0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = by0Var.R;
                paint.setColor(fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                by0Var.F();
                by0Var.f.invalidate();
                zw zwVar = by0Var.Z0;
                if (zwVar != null) {
                    zwVar.b(bm.B(paint.getColor()) <= 0.721f, false);
                    by0Var.Z0.setBackgroundColor(paint.getColor());
                }
                by0Var.K();
                break;
            default:
                by0Var.T = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                by0Var.i();
                break;
        }
    }
}
