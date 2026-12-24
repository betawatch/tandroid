// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii3 b;

    public /* synthetic */ xh3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                ii3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                break;
            case 1:
                ii3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                break;
            default:
                ii3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                break;
        }
    }
}
