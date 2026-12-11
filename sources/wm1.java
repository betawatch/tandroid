// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ mm1 c;

    public /* synthetic */ wm1(hw1 hw1Var, mm1 mm1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = mm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mm1 mm1Var = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.da = am.M(30.0f) * floatValue;
                hw1Var.O7();
                mm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.da = am.M(30.0f) * floatValue2;
                hw1Var.O7();
                hw1Var.Q7();
                mm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
