// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh3 b;

    public /* synthetic */ yg3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hh3 hh3Var = this.b;
        switch (b) {
            case 0:
                hh3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                break;
            case 1:
                hh3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                break;
            default:
                hh3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                break;
        }
    }
}
