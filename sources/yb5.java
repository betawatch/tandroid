// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec5 b;

    public /* synthetic */ yb5(ec5 ec5Var, byte b) {
        this.a = b;
        this.b = ec5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec5Var.a0 = floatValue;
                ec5Var.b0.setAlpha(floatValue);
                ec5Var.a.invalidate();
                break;
            default:
                ac5 ac5Var = ec5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ec5Var.I0) {
                    ec5Var.x0.setAlpha(1.0f);
                    ec5Var.I0 = true;
                    ac5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ec5Var.x0.setRotationY(f);
                ac5Var.d.setRotationY(f);
                break;
        }
    }
}
