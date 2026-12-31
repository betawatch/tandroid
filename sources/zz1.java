// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ zz1(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                s12Var.F();
                s12Var.b.invalidate();
                break;
            case 2:
                s12Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12Var.E(s12Var.r3.a);
                break;
            case 3:
                s12Var.w1();
                break;
            default:
                s12Var.w1();
                break;
        }
    }
}
