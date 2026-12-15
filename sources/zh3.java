// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji3 b;

    public /* synthetic */ zh3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                break;
            case 1:
                ji3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                break;
            default:
                ji3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                break;
        }
    }
}
