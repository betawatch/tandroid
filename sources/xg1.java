// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg1 b;

    public /* synthetic */ xg1(yg1 yg1Var, byte b) {
        this.a = b;
        this.b = yg1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yg1 yg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg1Var.n = floatValue;
                yg1Var.f.setTranslationX(floatValue * cm.M(16.0f));
                yg1Var.d.setAlpha(yg1Var.n);
                break;
            default:
                yg1Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = j6c.t6;
                f6c f6cVar = yg1Var.b;
                int f = lq2.f(yg1Var.I, j6c.u0(i, f6cVar), j6c.u0(j6c.h6, f6cVar));
                yg1Var.e.b(f);
                yg1Var.f.setTextColor(f);
                break;
        }
    }
}
