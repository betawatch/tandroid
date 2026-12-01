// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq8 b;

    public /* synthetic */ wp8(aq8 aq8Var, byte b) {
        this.a = b;
        this.b = aq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aq8 aq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq8Var.E2.getLayoutParams().height = gl.V1(floatValue, aq8Var.F2[0].getHeight(), aq8Var.F2[1].getHeight());
                aq8Var.E2.requestLayout();
                break;
            default:
                aq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq8Var.c.invalidate();
                break;
        }
    }
}
