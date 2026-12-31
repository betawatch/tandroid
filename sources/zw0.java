// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ zw0(cy0 cy0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = cy0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = cy0Var.U;
                paint.setColor(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                cy0Var.F();
                cy0Var.f.invalidate();
                hx hxVar = cy0Var.c1;
                if (hxVar != null) {
                    hxVar.b(pm.B(paint.getColor()) <= 0.721f, false);
                    cy0Var.c1.setBackgroundColor(paint.getColor());
                }
                cy0Var.K();
                break;
            default:
                cy0Var.W = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                cy0Var.h();
                break;
        }
    }
}
