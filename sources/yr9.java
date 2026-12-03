// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
