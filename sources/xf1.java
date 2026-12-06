// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf1 b;

    public /* synthetic */ xf1(yf1 yf1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf1Var.n = floatValue;
                yf1Var.f.setTranslationX(floatValue * ul.M(16.0f));
                yf1Var.d.setAlpha(yf1Var.n);
                break;
            default:
                yf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = svb.z6;
                nvb nvbVar = yf1Var.b;
                int f = qo2.f(yf1Var.F, svb.w0(i, nvbVar), svb.w0(svb.n6, nvbVar));
                yf1Var.e.b(f);
                yf1Var.f.setTextColor(f);
                break;
        }
    }
}
