// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc1 b;

    public /* synthetic */ vb1(cc1 cc1Var, byte b) {
        this.a = b;
        this.b = cc1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cc1 cc1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cc1Var.d0 = floatValue;
                cc1Var.b.setAlpha(1.0f - floatValue);
                if (cc1Var.b0 == 3) {
                    cc1Var.c.setAlpha(1.0f - cc1Var.d0);
                }
                cc1Var.w.setAlpha(1.0f - cc1Var.d0);
                cc1Var.y = (cc1Var.d0 * 0.25f) + 0.5f;
                cc1Var.fragmentView.invalidate();
                break;
            default:
                cc1Var.w.invalidate();
                break;
        }
    }
}
