// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei4 b;

    public /* synthetic */ xh4(ei4 ei4Var, byte b) {
        this.a = b;
        this.b = ei4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ei4 ei4Var = this.b;
        switch (b) {
            case 0:
                ei4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var.invalidate();
                break;
            default:
                ei4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var.invalidate();
                break;
        }
    }
}
