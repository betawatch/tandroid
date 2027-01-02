// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ vw0(xx0 xx0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = xx0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = xx0Var.U;
                paint.setColor(im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                xx0Var.F();
                xx0Var.f.invalidate();
                hx hxVar = xx0Var.c1;
                if (hxVar != null) {
                    hxVar.b(pm.B(paint.getColor()) <= 0.721f, false);
                    xx0Var.c1.setBackgroundColor(paint.getColor());
                }
                xx0Var.K();
                break;
            default:
                xx0Var.W = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                xx0Var.i();
                break;
        }
    }
}
