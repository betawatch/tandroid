// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class y98 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ y98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob8Var.n3 = floatValue;
                ob8Var.l3.setTransitionProgress(floatValue);
                break;
            default:
                ob8Var.F0(valueAnimator);
                break;
        }
    }
}
