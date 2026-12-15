// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn8 b;

    public /* synthetic */ zm8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.getClass();
                bn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn8Var.invalidate();
                break;
            default:
                bn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn8Var.invalidate();
                break;
        }
    }
}
