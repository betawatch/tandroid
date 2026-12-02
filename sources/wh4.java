// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di4 b;

    public /* synthetic */ wh4(di4 di4Var, byte b) {
        this.a = b;
        this.b = di4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        di4 di4Var = this.b;
        switch (b) {
            case 0:
                di4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                break;
            default:
                di4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                break;
        }
    }
}
