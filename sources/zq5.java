// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zq5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br5 b;

    public /* synthetic */ zq5(br5 br5Var, byte b) {
        this.a = b;
        this.b = br5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ey1 ey1Var;
        ew ewVar;
        byte b = this.a;
        br5 br5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                br5Var.x = floatValue;
                br5Var.e.setTranslationY(floatValue * cn.M(48.0f));
                br5Var.e.setPadding(0, 0, 0, (int) (br5Var.x * cn.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                br5Var.I = floatValue2;
                br5Var.n.setScaleX(cn.V1(0.95f, 1.0f, floatValue2));
                br5Var.n.setScaleY(cn.V1(0.95f, 1.0f, br5Var.I));
                fu1 fu1Var = br5Var.f;
                if (fu1Var != null && (ey1Var = fu1Var.a) != null && (ewVar = ey1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, br5Var.I));
                    br5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, br5Var.I));
                }
                br5Var.h.setAlpha(br5Var.I);
                break;
        }
    }
}
