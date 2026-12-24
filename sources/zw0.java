// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by0 b;

    public /* synthetic */ zw0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                by0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0Var.i();
                break;
            default:
                by0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
