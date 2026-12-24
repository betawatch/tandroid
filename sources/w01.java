// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w01 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d11 b;

    public /* synthetic */ w01(d11 d11Var, byte b) {
        this.a = b;
        this.b = d11Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d11 d11Var = this.b;
        switch (b) {
            case 0:
                d11Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d11Var.invalidate();
                break;
            case 1:
                d11Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                d11Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d11Var.invalidate();
                break;
        }
    }
}
