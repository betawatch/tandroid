// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk4 b;

    public /* synthetic */ wj4(dk4 dk4Var, byte b) {
        this.a = b;
        this.b = dk4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dk4 dk4Var = this.b;
        switch (b) {
            case 0:
                dk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dk4Var.invalidate();
                break;
            default:
                dk4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dk4Var.invalidate();
                break;
        }
    }
}
