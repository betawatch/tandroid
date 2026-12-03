// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;

    public /* synthetic */ yr9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                break;
            default:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                break;
        }
    }
}
